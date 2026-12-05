/*
 * Checks the supported volume factors and their inverse conversions.
 */
package com.bridgelabz.quantitymeasurement;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class VolumeUnitTest {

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
