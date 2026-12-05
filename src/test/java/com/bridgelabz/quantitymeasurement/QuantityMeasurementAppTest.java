/*
 * Checks the public sample entry points for length equality.
 */
package com.bridgelabz.quantitymeasurement;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class QuantityMeasurementAppTest {

    private static String output(Runnable example) {
        // Capture the demonstration's output and restore stdout in all cases.
        var original = System.out;
        var bytes = new java.io.ByteArrayOutputStream();
        try (var stream = new java.io.PrintStream(bytes, true, java.nio.charset.StandardCharsets.UTF_8)) {
            System.setOut(stream);
            example.run();
            return bytes.toString(java.nio.charset.StandardCharsets.UTF_8);
        } finally {
            System.setOut(original);
        }
    }

    @Test
    void demonstratesEqualFeet() {
        // Run the feet example and check the documented positive result.
        assertTrue(output(QuantityMeasurementApp::demonstrateFeetEquality).contains("Feet to feet equal: true"));
    }

    @Test
    void demonstratesEqualInches() {
        // Verify that the inches example uses the same equality behavior.
        assertTrue(output(QuantityMeasurementApp::demonstrateInchesEquality).contains("Inches to inches equal: true"));
    }

    @Test
    void demonstratesCrossUnitEquality() {
        // Check the sample compares one foot with twelve inches.
        assertTrue(output(QuantityMeasurementApp::demonstrateFeetInchesComparison).contains("1 foot equals 12 inches: true"));
    }

    @Test
    void returnsFalseForDifferentLengths() {
        // Use a different number of inches to check the demonstration returns false.
        assertFalse(QuantityMeasurementApp.demonstrateLengthEquality(new QuantityLength(1, LengthUnit.FEET), new QuantityLength(11, LengthUnit.INCHES)));
    }

    @Test
    void returnsTrueForEqualCrossUnitLengths() {
        // Use a second equivalent pair to check the public demonstration method.
        assertTrue(QuantityMeasurementApp.demonstrateLengthEquality(new QuantityLength(2, LengthUnit.FEET), new QuantityLength(24, LengthUnit.INCHES)));
    }
}
