/*
 * Checks the unit conversion factors and round trips.
 */
package com.bridgelabz.quantitymeasurement;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

class LengthUnitTest {

    @Nested

    class ExistingLengthUnitTest {

        @ParameterizedTest
        @CsvSource({
                "FEET, 1.0",
                "INCHES, 0.08333333333333333",
                "YARDS, 3.0",
                "CENTIMETERS, 0.03280839895013123"
        })
        void testConversionFactorIsRelativeToFeet(LengthUnit unit, double expected) {
            // Exercise conversion factor is relative to feet and check the expected outcome.
            assertEquals(expected, unit.getConversionFactor(), 1e-9);
        }

        @ParameterizedTest
        @CsvSource({
                "FEET, 5.0, 5.0",
                "INCHES, 12.0, 1.0",
                "YARDS, 1.0, 3.0",
                "CENTIMETERS, 30.48, 1.0"
        })
        void testConvertToBaseUnit(LengthUnit unit, double value, double expectedFeet) {
            // Exercise convert to base unit and check the expected outcome.
            assertEquals(expectedFeet, unit.convertToBaseUnit(value), 1e-9);
        }

        @ParameterizedTest
        @CsvSource({
                "FEET, 2.0, 2.0",
                "INCHES, 1.0, 12.0",
                "YARDS, 3.0, 1.0",
                "CENTIMETERS, 1.0, 30.48"
        })
        void testConvertFromBaseUnit(LengthUnit unit, double feet, double expected) {
            // Exercise convert from base unit and check the expected outcome.
            assertEquals(expected, unit.convertFromBaseUnit(feet), 1e-9);
        }
    }

    @Test
    void usesFeetAsTheBase() {
        // One base foot requires no scaling.
        assertEquals(1.0, LengthUnit.FEET.getConversionFactor());
    }

    @Test
    void expressesOneInchInFeet() {
        // A single inch has one twelfth of a foot.
        assertEquals(1.0 / 12, LengthUnit.INCHES.getConversionFactor(), 1e-9);
    }

    @Test
    void convertsAWholeFoot() {
        // Combine twelve inches into the base unit.
        assertEquals(1.0, LengthUnit.INCHES.convertToBaseUnit(12.0), 1e-9);
    }

    @Test
    void convertsYardsIntoFeet() {
        // Compare a yard to its three-foot equivalent.
        assertEquals(3.0, LengthUnit.YARDS.convertToBaseUnit(1.0), 1e-9);
    }

    @Test
    void convertsCentimetersIntoFeet() {
        // Convert 30.48 centimetres into a foot.
        assertEquals(1.0, LengthUnit.CENTIMETERS.convertToBaseUnit(30.48), 1e-9);
    }

    @Test
    void returnsToInchesFromBase() {
        // Convert a fractional foot back to inches.
        assertEquals(6.0, LengthUnit.INCHES.convertFromBaseUnit(.5), 1e-9);
    }

    @Test
    void returnsToYardsFromBase() {
        // Convert six feet back to two yards.
        assertEquals(2.0, LengthUnit.YARDS.convertFromBaseUnit(6.0), 1e-9);
    }

    @Test
    void returnsToCentimetersFromBase() {
        // Recover the centimetre value from two feet.
        assertEquals(60.96, LengthUnit.CENTIMETERS.convertFromBaseUnit(2.0), 1e-9);
    }
}
