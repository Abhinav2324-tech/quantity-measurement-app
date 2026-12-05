/*
 * Checks HTTP result mapping for successful and failed operations.
 */
package com.bridgelabz.quantitymeasurement.dto;

import com.bridgelabz.quantitymeasurement.controller.*;
import com.bridgelabz.quantitymeasurement.dto.*;
import com.bridgelabz.quantitymeasurement.entity.*;
import com.bridgelabz.quantitymeasurement.exception.*;
import com.bridgelabz.quantitymeasurement.model.*;
import com.bridgelabz.quantitymeasurement.repository.*;
import com.bridgelabz.quantitymeasurement.service.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class QuantityMeasurementDTOTest {

    private static final QuantityDTO FOOT = new QuantityDTO(1, "LENGTH", "FEET");
    private static final QuantityDTO INCHES = new QuantityDTO(12, "LENGTH", "INCHES");

    @Test
    void preservesOperationAndOperand() {
        // Carry the history operation into the HTTP response.
        var result = QuantityMeasurementDTO.fromEntity(QuantityMeasurementEntity.comparisonResult(FOOT, INCHES, true));
        assertEquals("COMPARE", result.operation());
        assertEquals(FOOT, result.firstOperand());
    }

    @Test
    void mapsFalseComparison() {
        // Preserve a false result independently of the error flag.
        var value = QuantityMeasurementDTO.fromEntity(QuantityMeasurementEntity.comparisonResult(FOOT, INCHES, false));
        assertFalse(value.comparisonResult());
        assertFalse(value.error());
    }

    @Test
    void mapsRatioSeparately() {
        // Division exposes a ratio and no measured result.
        var value = QuantityMeasurementDTO.fromEntity(QuantityMeasurementEntity.divisionResult(FOOT, INCHES, 1));
        assertEquals(1.0, value.divisionResult());
        assertNull(value.result());
    }

    @Test
    void mapsTargetQuantity() {
        // Return the target measurement for a conversion.
        assertEquals(INCHES, QuantityMeasurementDTO.fromEntity(QuantityMeasurementEntity.quantityResult("CONVERT", FOOT, null, INCHES)).result());
    }

    @Test
    void reportsFailedOperation() {
        // Translate history error fields into the public error fields.
        var value = QuantityMeasurementDTO.fromEntity(QuantityMeasurementEntity.error("CONVERT", FOOT, null, "Unknown unit"));
        assertTrue(value.error());
        assertEquals("Unknown unit", value.errorMessage());
    }
}
