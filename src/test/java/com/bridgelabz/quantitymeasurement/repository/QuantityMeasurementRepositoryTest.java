/*
 * Checks history queries against a transactional embedded database.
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

@org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest(properties = "spring.jpa.hibernate.ddl-auto=create-drop")
class QuantityMeasurementRepositoryTest {

    private static final QuantityDTO FOOT = new QuantityDTO(1, "LENGTH", "FEET");
    private static final QuantityDTO INCHES = new QuantityDTO(12, "LENGTH", "INCHES");

    @org.springframework.beans.factory.annotation.Autowired
    private QuantityMeasurementRepository store;

    @Test
    void findsRecordsByOperation() {
        // Store a comparison and query using the persisted operation name.
        store.saveAndFlush(QuantityJpaEntity.from(QuantityMeasurementEntity.comparisonResult(FOOT, INCHES, true)));
        assertEquals(1, store.findByOperation("COMPARE").size());
    }

    @Test
    void findsRecordsByCategory() {
        // Query using the category of the first operand.
        store.saveAndFlush(QuantityJpaEntity.from(QuantityMeasurementEntity.comparisonResult(FOOT, INCHES, true)));
        assertEquals(1, store.findByFirstMeasurementType("LENGTH").size());
    }

    @Test
    void findsRecentHistory() {
        // Use a cutoff older than the stored record to find it.
        store.saveAndFlush(QuantityJpaEntity.from(QuantityMeasurementEntity.comparisonResult(FOOT, INCHES, true)));
        assertEquals(1, store.findByCreatedAtAfter(java.time.LocalDateTime.now().minusMinutes(1)).size());
    }

    @Test
    void findsFailedOperationsOnly() {
        // Store both outcomes and verify only the error query result remains.
        store.saveAndFlush(QuantityJpaEntity.from(QuantityMeasurementEntity.comparisonResult(FOOT, INCHES, true)));
        store.saveAndFlush(QuantityJpaEntity.from(QuantityMeasurementEntity.error("COMPARE", FOOT, INCHES, "bad units")));
        assertEquals(1, store.findByErrorTrue().size());
    }

    @Test
    void excludesErrorsFromSuccessfulCount() {
        // Check the operation-specific count ignores failed comparisons.
        store.saveAndFlush(QuantityJpaEntity.from(QuantityMeasurementEntity.comparisonResult(FOOT, INCHES, true)));
        store.saveAndFlush(QuantityJpaEntity.from(QuantityMeasurementEntity.error("COMPARE", FOOT, INCHES, "bad units")));
        assertEquals(1, store.countByOperationAndErrorFalse("COMPARE"));
    }
}
