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
    void startsWithNoHistory() {
        // A fresh repository contract fixture holds no measurements.
        assertTrue(repository.getAllMeasurements().isEmpty());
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
    void doesNotShareHistoryBetweenRepositories() {
        // Ensure the test implementation keeps its records scoped to its instance.
        repository.save(QuantityMeasurementEntity.comparisonResult(FOOT, INCHES, true));
        assertTrue(new IQuantityMeasurementRepositoryTest().repository.getAllMeasurements().isEmpty());
    }

    @Test
    void keepsTheHistoryOrder() {
        // Check that reading history distinguishes consecutive operations.
        repository.save(QuantityMeasurementEntity.comparisonResult(FOOT, INCHES, true));
        repository.save(QuantityMeasurementEntity.divisionResult(FOOT, INCHES, 1));
        assertEquals(java.util.List.of("COMPARE", "DIVIDE"), repository.getAllMeasurements().stream().map(QuantityMeasurementEntity::getOperation).toList());
    }
}
