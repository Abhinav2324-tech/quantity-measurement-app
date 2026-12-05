/*
 * Checks generic quantity equality, conversion, validation, and arithmetic.
 */
package com.bridgelabz.quantitymeasurement;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class QuantityTest {

    @Nested

    class ExistingQuantityTest {

        @Test
        void testLengthEquality() {
            // Exercise length equality and check the expected outcome.
            Quantity<LengthUnit> first =
                    new Quantity<>(1.0, LengthUnit.FEET);

            Quantity<LengthUnit> second =
                    new Quantity<>(12.0, LengthUnit.INCHES);

            assertEquals(first, second);
        }

        @Test
        void testWeightEquality() {
            // Exercise weight equality and check the expected outcome.
            Quantity<WeightUnit> first =
                    new Quantity<>(1.0, WeightUnit.KILOGRAM);

            Quantity<WeightUnit> second =
                    new Quantity<>(1000.0, WeightUnit.GRAM);

            assertEquals(first, second);
        }

        @Test
        void testPoundKilogramEquality() {
            // Exercise pound kilogram equality and check the expected outcome.
            assertEquals(
                    new Quantity<>(1.0, WeightUnit.KILOGRAM),
                    new Quantity<>(2.20462, WeightUnit.POUND));
        }

        @Test
        void testDifferentCategoriesNotEqual() {
            // Exercise different categories not equal and check the expected outcome.
            Quantity<LengthUnit> length =
                    new Quantity<>(1.0, LengthUnit.FEET);

            Quantity<WeightUnit> weight =
                    new Quantity<>(1.0, WeightUnit.KILOGRAM);

            assertNotEquals(length, weight);
        }

        @Test
        void testLengthConversion() {
            // Exercise length conversion and check the expected outcome.
            Quantity<LengthUnit> length =
                    new Quantity<>(1.0, LengthUnit.FEET);

            Quantity<LengthUnit> result =
                    length.convertTo(LengthUnit.INCHES);

            assertEquals(12.0, result.getValue());
            assertEquals(LengthUnit.INCHES, result.getUnit());
        }

        @Test
        void testWeightConversion() {
            // Exercise weight conversion and check the expected outcome.
            Quantity<WeightUnit> weight =
                    new Quantity<>(1.0, WeightUnit.KILOGRAM);

            Quantity<WeightUnit> result =
                    weight.convertTo(WeightUnit.GRAM);

            assertEquals(1000.0, result.getValue());
            assertEquals(WeightUnit.GRAM, result.getUnit());
        }

        @Test
        void testConversionRounding() {
            // Exercise conversion rounding and check the expected outcome.
            Quantity<LengthUnit> length =
                    new Quantity<>(1.0, LengthUnit.FEET);

            Quantity<LengthUnit> result =
                    length.convertTo(LengthUnit.YARDS);

            assertEquals(0.33, result.getValue());
        }

        @Test
        void testLengthAddition() {
            // Exercise length addition and check the expected outcome.
            Quantity<LengthUnit> first =
                    new Quantity<>(1.0, LengthUnit.FEET);

            Quantity<LengthUnit> second =
                    new Quantity<>(12.0, LengthUnit.INCHES);

            Quantity<LengthUnit> result = first.add(second);

            assertEquals(2.0, result.getValue());
            assertEquals(LengthUnit.FEET, result.getUnit());
        }

        @Test
        void testWeightAddition() {
            // Exercise weight addition and check the expected outcome.
            Quantity<WeightUnit> first =
                    new Quantity<>(1.0, WeightUnit.KILOGRAM);

            Quantity<WeightUnit> second =
                    new Quantity<>(500.0, WeightUnit.GRAM);

            Quantity<WeightUnit> result =
                    first.add(second, WeightUnit.GRAM);

            assertEquals(1500.0, result.getValue());
            assertEquals(WeightUnit.GRAM, result.getUnit());
        }

        @Test
        void testNullUnitRejected() {
            // Exercise null unit rejected and check the expected outcome.
            assertThrows(IllegalArgumentException.class,
                    () -> new Quantity<>(1.0, null));
        }

        @Test
        void testNaNRejected() {
            // Exercise na n rejected and check the expected outcome.
            assertThrows(IllegalArgumentException.class,
                    () -> new Quantity<>(
                            Double.NaN, LengthUnit.FEET));
        }

        @Test
        void testNullTargetRejected() {
            // Exercise null target rejected and check the expected outcome.
            Quantity<LengthUnit> length =
                    new Quantity<>(1.0, LengthUnit.FEET);

            assertThrows(IllegalArgumentException.class,
                    () -> length.convertTo(null));
        }

        @Test
        void testOriginalObjectUnchanged() {
            // Exercise original object unchanged and check the expected outcome.
            Quantity<WeightUnit> original =
                    new Quantity<>(1.0, WeightUnit.KILOGRAM);

            Quantity<WeightUnit> converted =
                    original.convertTo(WeightUnit.GRAM);

            assertNotSame(original, converted);
            assertEquals(1.0, original.getValue());
            assertEquals(WeightUnit.KILOGRAM, original.getUnit());
        }

        @Test
        void testEquivalentQuantitiesHaveSameHashCode() {
            // Exercise equivalent quantities have same hash code and check the expected outcome.
            assertEquals(
                    new Quantity<>(1.0, LengthUnit.FEET).hashCode(),
                    new Quantity<>(12.0, LengthUnit.INCHES).hashCode());
        }
    }
}
