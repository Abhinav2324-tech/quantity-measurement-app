/*
 * Checks equality for the nested measurement types supplied by this use case.
 */
package com.bridgelabz.quantitymeasurement;

import com.bridgelabz.quantitymeasurement.QuantityMeasurementApp.Feet;
import com.bridgelabz.quantitymeasurement.QuantityMeasurementApp.Inches;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class QuantityMeasurementAppTest {

    @Nested

    class ExistingQuantityMeasurementAppTest {

        @Test
        void testFeetEquality_SameValue() {
            // Exercise feet equality same value and check the expected outcome.
            assertTrue(new Feet(1.0).equals(new Feet(1.0)));
        }

        @Test
        void testFeetEquality_DifferentValue() {
            // Exercise feet equality different value and check the expected outcome.
            assertFalse(new Feet(1.0).equals(new Feet(2.0)));
        }

        @Test
        void testFeetEquality_NullComparison() {
            // Exercise feet equality null comparison and check the expected outcome.
            assertFalse(new Feet(1.0).equals(null));
        }

        @Test
        void testFeetEquality_DifferentClass() {
            // Exercise feet equality different class and check the expected outcome.
            assertFalse(new Feet(1.0).equals("1.0"));
        }

        @Test
        void testFeetEquality_SameReference() {
            // Exercise feet equality same reference and check the expected outcome.
            Feet measurement = new Feet(1.0);
            assertTrue(measurement.equals(measurement));
        }

        @Test
        void testInchesEquality_SameValue() {
            // Exercise inches equality same value and check the expected outcome.
            assertTrue(new Inches(1.0).equals(new Inches(1.0)));
        }

        @Test
        void testInchesEquality_DifferentValue() {
            // Exercise inches equality different value and check the expected outcome.
            assertFalse(new Inches(1.0).equals(new Inches(2.0)));
        }

        @Test
        void testInchesEquality_NullComparison() {
            // Exercise inches equality null comparison and check the expected outcome.
            assertFalse(new Inches(1.0).equals(null));
        }

        @Test
        void testInchesEquality_DifferentClass() {
            // Exercise inches equality different class and check the expected outcome.
            assertFalse(new Inches(1.0).equals("1.0"));
        }

        @Test
        void testInchesEquality_SameReference() {
            // Exercise inches equality same reference and check the expected outcome.
            Inches measurement = new Inches(1.0);
            assertTrue(measurement.equals(measurement));
        }
    }
}
