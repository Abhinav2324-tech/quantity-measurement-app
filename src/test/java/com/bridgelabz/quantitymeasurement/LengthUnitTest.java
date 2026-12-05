/*
 * Checks that develop normalizes length measurements to feet.
 */
package com.bridgelabz.quantitymeasurement;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class LengthUnitTest {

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
