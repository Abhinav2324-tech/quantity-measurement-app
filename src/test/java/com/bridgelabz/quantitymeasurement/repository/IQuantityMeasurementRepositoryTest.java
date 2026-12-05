/*
 * Checks the measurement history contract and its stored results.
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

class IQuantityMeasurementRepositoryTest {

    private static final QuantityDTO FOOT = new QuantityDTO(1, "LENGTH", "FEET");
    private static final QuantityDTO INCHES = new QuantityDTO(12, "LENGTH", "INCHES");

    private final java.util.List<QuantityMeasurementEntity> records = new java.util.ArrayList<>();

    private final IQuantityMeasurementRepository repository = new IQuantityMeasurementRepository() {
        @Override
        public void save(QuantityMeasurementEntity entity) {
            // Keep saved history isolated to this test instance.
            records.add(entity);
        }

        @Override
        public java.util.List<QuantityMeasurementEntity> getAllMeasurements() {
            // Return a snapshot so callers cannot change the stored history.
            return java.util.List.copyOf(records);
        }
    };

    @Test
    void countsRecords() {
        // The default count reads the current history.
        repository.save(QuantityMeasurementEntity.comparisonResult(FOOT, INCHES, true));
        assertEquals(1, repository.getTotalCount());
    }

    @Test
    void savesComparisonHistory() {
        // Read the same operation back after saving it.
        var value = QuantityMeasurementEntity.comparisonResult(FOOT, INCHES, true);
        repository.save(value);
        assertEquals(java.util.List.of(value), repository.getAllMeasurements());
    }

    @Test
    void storesBothSuccessfulAndFailedOperations() {
        // Persist both outcomes so callers can audit unsuccessful operations.
        repository.save(QuantityMeasurementEntity.comparisonResult(FOOT, INCHES, true));
        repository.save(QuantityMeasurementEntity.error("CONVERT", FOOT, null, "Unknown unit"));
        assertTrue(repository.getAllMeasurements().get(1).hasError());
    }

    @Test
    void rejectsUnsupportedDeletion() {
        // Implementations must opt in to clearing history.
        assertThrows(UnsupportedOperationException.class, repository::deleteAll);
    }

    @Test
    void filtersOperationWithoutCaseSensitivity() {
        // Match lower-case searches against stored operation names.
        repository.save(QuantityMeasurementEntity.comparisonResult(FOOT, INCHES, true));
        repository.save(QuantityMeasurementEntity.divisionResult(FOOT, INCHES, 1));
        assertEquals(1, repository.getMeasurementsByOperation("compare").size());
    }
}
