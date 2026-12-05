/*
 * Checks the base-inch conversion factors for length.
 */
package com.bridgelabz.quantitymeasurement;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class LengthUnitTest {

    @Test
    void usesInchesAsTheBase() {
        // Verify that the base unit has no conversion scaling.
        assertEquals(1.0, LengthUnit.INCHES.getConversionFactor());
    }

    @Test
    void convertsFeetToTwelveInches() {
        // Verify the base-inch factor for one foot.
        assertEquals(12.0, LengthUnit.FEET.getConversionFactor());
    }

    @Test
    void canConvertFractionalFeet() {
        // Apply the factor to a half-foot input.
        assertEquals(6.0, .5 * LengthUnit.FEET.getConversionFactor());
    }

    @Test
    void canConvertBackToFeet() {
        // Divide the base-inch amount by the unit factor.
        assertEquals(2.0, 24 / LengthUnit.FEET.getConversionFactor());
    }

    @Test
    void distinguishesFeetFromInches() {
        // Compare two unit names to ensure lookup keeps them distinct.
        assertSame(LengthUnit.FEET, LengthUnit.valueOf("FEET"));
        assertNotSame(LengthUnit.INCHES, LengthUnit.valueOf("FEET"));
    }
}
