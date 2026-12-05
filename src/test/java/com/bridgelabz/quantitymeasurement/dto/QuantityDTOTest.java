/*
 * Checks normalization and validation of quantity inputs.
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

class QuantityDTOTest {

    private static final QuantityDTO FOOT = new QuantityDTO(1, "LENGTH", "FEET");
    private static final QuantityDTO INCHES = new QuantityDTO(12, "LENGTH", "INCHES");

    @Test
    void normalizesCategory() {
        // Trim and uppercase the measurement category.
        assertEquals("LENGTH", new QuantityDTO(1, " length ", "feet").getMeasurementType());
    }

    @Test
    void normalizesUnit() {
        // Trim and uppercase the unit name.
        assertEquals("FEET", new QuantityDTO(1, "length", " feet ").getUnitName());
    }

    @Test
    void rejectsNonFiniteValues() {
        // Reject values which cannot participate in unit conversion.
        assertThrows(IllegalArgumentException.class, () -> new QuantityDTO(Double.NaN, "LENGTH", "FEET"));
    }

    @Test
    void rejectsBlankUnit() {
        // Require a unit even when the category and value are known.
        assertThrows(IllegalArgumentException.class, () -> new QuantityDTO(1, "LENGTH", " "));
    }

    @Test
    void usesNormalizedFieldsInEquality() {
        // Equivalent normalized inputs share an equality result and hash.
        var lower = new QuantityDTO(1, "length", "feet");
        assertEquals(FOOT, lower);
        assertEquals(FOOT.hashCode(), lower.hashCode());
    }
}
