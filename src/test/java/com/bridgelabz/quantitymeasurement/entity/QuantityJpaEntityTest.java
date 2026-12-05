/*
 * Checks JPA history records round-trip back into domain results.
 */
package com.bridgelabz.quantitymeasurement.entity;

import com.bridgelabz.quantitymeasurement.controller.*;
import com.bridgelabz.quantitymeasurement.dto.*;
import com.bridgelabz.quantitymeasurement.entity.*;
import com.bridgelabz.quantitymeasurement.exception.*;
import com.bridgelabz.quantitymeasurement.model.*;
import com.bridgelabz.quantitymeasurement.repository.*;
import com.bridgelabz.quantitymeasurement.service.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class QuantityJpaEntityTest {

    private static final QuantityDTO FOOT = new QuantityDTO(1, "LENGTH", "FEET");
    private static final QuantityDTO INCHES = new QuantityDTO(12, "LENGTH", "INCHES");

    @Test
    void roundTripsComparison() {
        // Check both the result type and second operand survive mapping.
        var entity = QuantityJpaEntity.from(QuantityMeasurementEntity.comparisonResult(FOOT, INCHES, false));
        assertFalse(entity.toDomainEntity().getComparisonResult());
        assertEquals(INCHES, entity.toDomainEntity().getSecondOperand());
    }

    @Test
    void roundTripsDivision() {
        // Check the ratio survives persistence mapping.
        assertEquals(1.0, QuantityJpaEntity.from(QuantityMeasurementEntity.divisionResult(FOOT, INCHES, 1)).toDomainEntity().getDivisionResult());
    }

    @Test
    void roundTripsConversion() {
        // A conversion preserves its resulting unit and absent second operand.
        var restored = QuantityJpaEntity.from(QuantityMeasurementEntity.quantityResult("CONVERT", FOOT, null, INCHES)).toDomainEntity();
        assertEquals(INCHES, restored.getResult());
        assertNull(restored.getSecondOperand());
    }

    @Test
    void roundTripsError() {
        // A failed operation keeps the flag and original detail.
        var entity = QuantityJpaEntity.from(QuantityMeasurementEntity.error("CONVERT", FOOT, null, "unknown unit"));
        assertTrue(entity.isError());
        assertEquals("unknown unit", entity.toDomainEntity().getErrorMessage());
    }

    @Test
    void setsCreationTimeOnPersist() {
        // Apply the JPA lifecycle method and inspect the new timestamp.
        var entity = new QuantityJpaEntity();
        entity.onCreate();
        assertNotNull(entity.getCreatedAt());
    }
}
