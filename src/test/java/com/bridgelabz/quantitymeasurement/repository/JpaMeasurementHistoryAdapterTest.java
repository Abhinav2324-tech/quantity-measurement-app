/*
 * Checks how the history adapter translates and queries JPA records.
 */
package com.bridgelabz.quantitymeasurement.repository;

import com.bridgelabz.quantitymeasurement.controller.*;
import com.bridgelabz.quantitymeasurement.dto.*;
import com.bridgelabz.quantitymeasurement.entity.*;
import com.bridgelabz.quantitymeasurement.exception.*;
import com.bridgelabz.quantitymeasurement.model.*;
import com.bridgelabz.quantitymeasurement.repository.*;
import com.bridgelabz.quantitymeasurement.service.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class JpaMeasurementHistoryAdapterTest {

    private static final QuantityDTO FOOT = new QuantityDTO(1, "LENGTH", "FEET");
    private static final QuantityDTO INCHES = new QuantityDTO(12, "LENGTH", "INCHES");

    private final QuantityMeasurementRepository store = mock(QuantityMeasurementRepository.class);

    private final JpaMeasurementHistoryAdapter adapter = new JpaMeasurementHistoryAdapter(store);

    @Test
    void writesAnEntityToJpa() {
        // Capture the stored entity and inspect the mapped operation.
        var capture = org.mockito.ArgumentCaptor.forClass(QuantityJpaEntity.class);
        adapter.save(QuantityMeasurementEntity.comparisonResult(FOOT, INCHES, true));
        verify(store).save(capture.capture());
        assertEquals("COMPARE", capture.getValue().getOperation());
    }

    @Test
    void restoresStoredMeasurements() {
        // Convert saved entities back into service results.
        when(store.findAll()).thenReturn(java.util.List.of(QuantityJpaEntity.from(QuantityMeasurementEntity.comparisonResult(FOOT, INCHES, true))));
        assertTrue(adapter.getAllMeasurements().get(0).getComparisonResult());
    }

    @Test
    void normalizesOperationQuery() {
        // Pass uppercase operation keys to the JPA lookup.
        when(store.findByOperation("COMPARE")).thenReturn(java.util.List.of(QuantityJpaEntity.from(QuantityMeasurementEntity.comparisonResult(FOOT, INCHES, true))));
        assertEquals(1, adapter.getMeasurementsByOperation("compare").size());
        verify(store).findByOperation("COMPARE");
    }

    @Test
    void normalizesCategoryQuery() {
        // Use canonical uppercase category keys for the query.
        when(store.findByFirstMeasurementType("LENGTH")).thenReturn(java.util.List.of(QuantityJpaEntity.from(QuantityMeasurementEntity.comparisonResult(FOOT, INCHES, true))));
        assertEquals(1, adapter.getMeasurementsByType("length").size());
    }

    @Test
    void delegatesCountAndDelete() {
        // History administration calls the underlying data store.
        when(store.count()).thenReturn(4L);
        assertEquals(4, adapter.getTotalCount());
        adapter.deleteAll();
        verify(store).deleteAll();
    }
}
