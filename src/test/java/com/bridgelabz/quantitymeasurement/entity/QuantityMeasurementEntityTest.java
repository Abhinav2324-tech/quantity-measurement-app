/*
 * Checks result variants and error records in measurement history.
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

class QuantityMeasurementEntityTest {

    private static final QuantityDTO FOOT = new QuantityDTO(1, "LENGTH", "FEET");
    private static final QuantityDTO INCHES = new QuantityDTO(12, "LENGTH", "INCHES");

    @Test
    void keepsTheOperands() {
        // Compare the two supplied operands with the recorded operands.
        var value = QuantityMeasurementEntity.comparisonResult(FOOT, INCHES, true);
        assertEquals(FOOT, value.getFirstOperand());
        assertEquals(INCHES, value.getSecondOperand());
    }

    @Test
    void supportsFalseComparison() {
        // A false comparison still represents a successful operation.
        var value = QuantityMeasurementEntity.comparisonResult(FOOT, INCHES, false);
        assertFalse(value.getComparisonResult());
        assertFalse(value.hasError());
    }

    @Test
    void preservesAFractionalRatio() {
        // Division keeps the numeric ratio in its dedicated field.
        assertEquals(.5, QuantityMeasurementEntity.divisionResult(FOOT, INCHES, .5).getDivisionResult());
    }

    @Test
    void storesAConvertedAmount() {
        // Check that a conversion can have only one operand.
        var value = QuantityMeasurementEntity.quantityResult("CONVERT", FOOT, null, INCHES);
        assertEquals(INCHES, value.getResult());
        assertNull(value.getSecondOperand());
    }

    @Test
    void recordsFailureDetails() {
        // A failed operation records its error and leaves its result empty.
        var value = QuantityMeasurementEntity.error("DIVIDE", FOOT, INCHES, "Invalid divisor");
        assertTrue(value.hasError());
        assertEquals("Invalid divisor", value.getErrorMessage());
        assertNull(value.getResult());
    }
}
