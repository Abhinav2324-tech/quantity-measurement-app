/*
 * Checks weight conversions through kilograms.
 */
package com.bridgelabz.quantitymeasurement;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class WeightUnitTest {

    @Test
    void keepsKilogramsUnchanged() {
        // Verify that kilograms are the base unit.
        assertEquals(2.5, WeightUnit.KILOGRAM.convertToBaseUnit(2.5));
    }

    @Test
    void convertsGramsToKilograms() {
        // Scale 1500 grams down to the base unit.
        assertEquals(1.5, WeightUnit.GRAM.convertToBaseUnit(1500));
    }

    @Test
    void convertsKilogramsToGrams() {
        // Verify the inverse scale used for grams.
        assertEquals(1500.0, WeightUnit.GRAM.convertFromBaseUnit(1.5));
    }

    @Test
    void usesTheWeightOfOnePound() {
        // Compare a pound with its known metric conversion.
        assertEquals(.453592, WeightUnit.POUND.convertToBaseUnit(1.0), 1e-9);
    }

    @Test
    void roundTripsFractionalPounds() {
        // Convert through kilograms and verify the original fractional value.
        assertEquals(2.25, WeightUnit.POUND.convertFromBaseUnit(WeightUnit.POUND.convertToBaseUnit(2.25)), 1e-9);
    }
}
