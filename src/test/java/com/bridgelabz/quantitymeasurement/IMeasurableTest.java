/*
 * Exercises the unit interface through distinct concrete implementations.
 */
package com.bridgelabz.quantitymeasurement;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class IMeasurableTest {

    @Test
    void exposesTheLengthUnitFactor() {
        // Refer to feet through the interface and read its base factor.
        IMeasurable unit = LengthUnit.FEET;
        assertEquals(1.0, unit.getConversionFactor());
    }

    @Test
    void normalizesInchesToFeet() {
        // Use the interface to convert eighteen inches to one and a half feet.
        IMeasurable unit = LengthUnit.INCHES;
        assertEquals(1.5, unit.convertToBaseUnit(18.0), 1e-9);
    }

    @Test
    void convertsBaseWeightBackToGrams() {
        // Use a weight unit through the same interface.
        IMeasurable unit = WeightUnit.GRAM;
        assertEquals(1250.0, unit.convertFromBaseUnit(1.25));
    }

    @Test
    void suppliesAStableUnitName() {
        // Verify the name used when displaying a unit through the contract.
        IMeasurable unit = WeightUnit.GRAM;
        assertEquals("GRAM", unit.getUnitName());
    }

    @Test
    void roundTripsIndependentCategories() {
        // Verify the forward and inverse methods agree for both categories.
        for (IMeasurable unit : java.util.List.of(LengthUnit.YARDS, WeightUnit.POUND)) {
            assertEquals(2.25, unit.convertFromBaseUnit(unit.convertToBaseUnit(2.25)), 1e-9);
        }
    }
}
