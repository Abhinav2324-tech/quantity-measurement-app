/*
 * Checks the unit conversion factors and round trips.
 */
package com.bridgelabz.quantitymeasurement;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.*;

class VolumeUnitTest {

    @Nested

    class ExistingVolumeUnitTest {

        @ParameterizedTest
        @CsvSource({
                "LITRE, 1.0",
                "MILLILITRE, 0.001",
                "GALLON, 3.78541"
        })
        void testConversionFactors(
                VolumeUnit unit, double expected) {

            // Exercise conversion factors and check the expected outcome.
            assertEquals(expected, unit.getConversionFactor(), 1e-9);
        }

        @Test
        void testConvertMillilitresToBaseUnit() {
            // Exercise convert millilitres to base unit and check the expected outcome.
            assertEquals(1.0,
                    VolumeUnit.MILLILITRE.convertToBaseUnit(1000.0),
                    1e-9);
        }

        @Test
        void testConvertGallonToBaseUnit() {
            // Exercise convert gallon to base unit and check the expected outcome.
            assertEquals(3.78541,
                    VolumeUnit.GALLON.convertToBaseUnit(1.0),
                    1e-9);
        }

        @Test
        void testConvertLitresToMillilitres() {
            // Exercise convert litres to millilitres and check the expected outcome.
            assertEquals(1000.0,
                    VolumeUnit.MILLILITRE.convertFromBaseUnit(1.0),
                    1e-9);
        }

        @Test
        void testConvertLitresToGallons() {
            // Exercise convert litres to gallons and check the expected outcome.
            assertEquals(1.0 / 3.78541,
                    VolumeUnit.GALLON.convertFromBaseUnit(1.0),
                    1e-9);
        }

        @Test
        void testVolumeUnitNames() {
            // Exercise volume unit names and check the expected outcome.
            assertEquals("LITRE", VolumeUnit.LITRE.getUnitName());
            assertEquals("MILLILITRE",
                    VolumeUnit.MILLILITRE.getUnitName());
            assertEquals("GALLON", VolumeUnit.GALLON.getUnitName());
        }
    }

    @Test
    void keepsLitresAsTheBase() {
        // Verify litres are already in the common unit.
        assertEquals(1.5, VolumeUnit.LITRE.convertToBaseUnit(1.5));
    }

    @Test
    void convertsMillilitresToLitres() {
        // Verify the thousand-to-one scale.
        assertEquals(1.25, VolumeUnit.MILLILITRE.convertToBaseUnit(1250));
    }

    @Test
    void convertsLitresToMillilitres() {
        // Check the inverse direction on a fractional volume.
        assertEquals(250.0, VolumeUnit.MILLILITRE.convertFromBaseUnit(.25));
    }

    @Test
    void usesTheUSGallonFactor() {
        // Check the factor specified for one gallon.
        assertEquals(3.78541, VolumeUnit.GALLON.convertToBaseUnit(1), 1e-5);
    }

    @Test
    void roundTripsFractionalGallons() {
        // Check that converting through litres preserves the initial quantity.
        assertEquals(2.25, VolumeUnit.GALLON.convertFromBaseUnit(VolumeUnit.GALLON.convertToBaseUnit(2.25)), 1e-9);
    }
}
