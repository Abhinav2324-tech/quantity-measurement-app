/*
 * Checks how the typed model stores and validates a domain measurement.
 */
package com.bridgelabz.quantitymeasurement.model;

import com.bridgelabz.quantitymeasurement.*;
import com.bridgelabz.quantitymeasurement.controller.*;
import com.bridgelabz.quantitymeasurement.dto.*;
import com.bridgelabz.quantitymeasurement.entity.*;
import com.bridgelabz.quantitymeasurement.exception.*;
import com.bridgelabz.quantitymeasurement.model.*;
import com.bridgelabz.quantitymeasurement.repository.*;
import com.bridgelabz.quantitymeasurement.service.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class QuantityModelTest {

    @Test
    void preservesFractionalValue() {
        // Make sure no rounding happens when callers construct a model.
        assertEquals(1.25, new QuantityModel<>(1.25, LengthUnit.FEET).getValue());
    }

    @Test
    void retainsUnit() {
        // Check the unit retains its enum identity.
        assertSame(LengthUnit.INCHES, new QuantityModel<>(12, LengthUnit.INCHES).getUnit());
    }

    @Test
    void buildsComparableDomainValue() {
        // A model feeds the same normalized quantity as direct construction.
        assertEquals(new Quantity<>(1, LengthUnit.FEET), new QuantityModel<>(12, LengthUnit.INCHES).toQuantity());
    }

    @Test
    void rejectsNonFiniteValues() {
        // The model applies the validation of the underlying quantity.
        assertThrows(IllegalArgumentException.class, () -> new QuantityModel<>(Double.POSITIVE_INFINITY, LengthUnit.FEET));
    }

    @Test
    void rejectsMissingUnit() {
        // A value cannot form a measurement without a unit.
        assertThrows(IllegalArgumentException.class, () -> new QuantityModel<LengthUnit>(3, null));
    }
}
