/*
 * Checks generic quantity equality, conversion, validation, and arithmetic.
 */
package com.bridgelabz.quantitymeasurement;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static com.bridgelabz.quantitymeasurement.VolumeUnit.*;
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

    @Nested

    class ExistingQuantityVolumeTest {

        @Test
        void testSameUnitEquality() {
            // Exercise same unit equality and check the expected outcome.
            assertEquals(
                    new Quantity<>(1.0, LITRE),
                    new Quantity<>(1.0, LITRE));
        }

        @Test
        void testDifferentValues() {
            // Exercise different values and check the expected outcome.
            assertNotEquals(
                    new Quantity<>(1.0, LITRE),
                    new Quantity<>(2.0, LITRE));
        }

        @Test
        void testLitreMillilitreEquality() {
            // Exercise litre millilitre equality and check the expected outcome.
            assertEquals(
                    new Quantity<>(1.0, LITRE),
                    new Quantity<>(1000.0, MILLILITRE));
        }

        @Test
        void testLitreGallonEquality() {
            // Exercise litre gallon equality and check the expected outcome.
            assertEquals(
                    new Quantity<>(3.78541, LITRE),
                    new Quantity<>(1.0, GALLON));
        }

        @Test
        void testApproximateGallonEquality() {
            // Exercise approximate gallon equality and check the expected outcome.
            assertEquals(
                    new Quantity<>(1.0, LITRE),
                    new Quantity<>(0.264172, GALLON));
        }

        @Test
        void testSymmetricEquality() {
            // Exercise symmetric equality and check the expected outcome.
            Quantity<VolumeUnit> first =
                    new Quantity<>(1.0, LITRE);

            Quantity<VolumeUnit> second =
                    new Quantity<>(1000.0, MILLILITRE);

            assertEquals(first, second);
            assertEquals(second, first);
        }

        @Test
        void testDifferentCategoriesNotEqual() {
            // Exercise different categories not equal and check the expected outcome.
            Quantity<VolumeUnit> volume =
                    new Quantity<>(1.0, LITRE);

            assertNotEquals(volume,
                    new Quantity<>(1.0, LengthUnit.FEET));

            assertNotEquals(volume,
                    new Quantity<>(1.0, WeightUnit.KILOGRAM));
        }

        @ParameterizedTest
        @CsvSource({
                "1.0, LITRE, MILLILITRE, 1000.0",
                "1000.0, MILLILITRE, LITRE, 1.0",
                "1.0, GALLON, LITRE, 3.79",
                "3.78541, LITRE, GALLON, 1.0",
                "0.0, LITRE, MILLILITRE, 0.0",
                "-1.0, LITRE, MILLILITRE, -1000.0"
        })
        void testVolumeConversion(
                double value,
                VolumeUnit source,
                VolumeUnit target,
                double expected) {

            // Exercise volume conversion and check the expected outcome.
            Quantity<VolumeUnit> result =
                    new Quantity<>(value, source).convertTo(target);

            assertEquals(expected, result.getValue(), 1e-9);
            assertEquals(target, result.getUnit());
        }

        @Test
        void testSameUnitAddition() {
            // Exercise same unit addition and check the expected outcome.
            Quantity<VolumeUnit> result =
                    new Quantity<>(1.0, LITRE)
                            .add(new Quantity<>(2.0, LITRE));

            assertEquals(3.0, result.getValue(), 1e-9);
            assertEquals(LITRE, result.getUnit());
        }

        @Test
        void testCrossUnitAddition() {
            // Exercise cross unit addition and check the expected outcome.
            Quantity<VolumeUnit> result =
                    new Quantity<>(1.0, LITRE)
                            .add(new Quantity<>(1000.0, MILLILITRE));

            assertEquals(2.0, result.getValue(), 1e-9);
            assertEquals(LITRE, result.getUnit());
        }

        @Test
        void testAdditionWithExplicitTargetUnit() {
            // Exercise addition with explicit target unit and check the expected outcome.
            Quantity<VolumeUnit> result =
                    new Quantity<>(1.0, LITRE)
                            .add(new Quantity<>(1000.0, MILLILITRE),
                                    MILLILITRE);

            assertEquals(2000.0, result.getValue(), 1e-9);
            assertEquals(MILLILITRE, result.getUnit());
        }

        @Test
        void testGallonLitreAddition() {
            // Exercise gallon litre addition and check the expected outcome.
            Quantity<VolumeUnit> result =
                    new Quantity<>(1.0, GALLON)
                            .add(new Quantity<>(3.78541, LITRE));

            assertEquals(2.0, result.getValue(), 1e-9);
            assertEquals(GALLON, result.getUnit());
        }

        @Test
        void testNegativeAddition() {
            // Exercise negative addition and check the expected outcome.
            Quantity<VolumeUnit> result =
                    new Quantity<>(5.0, LITRE)
                            .add(new Quantity<>(-2000.0, MILLILITRE));

            assertEquals(3.0, result.getValue(), 1e-9);
        }

        @Test
        void testNullUnitRejected() {
            // Exercise null unit rejected and check the expected outcome.
            assertThrows(IllegalArgumentException.class,
                    () -> new Quantity<VolumeUnit>(1.0, null));
        }

        @Test
        void testNullTargetRejected() {
            // Exercise null target rejected and check the expected outcome.
            Quantity<VolumeUnit> volume =
                    new Quantity<>(1.0, LITRE);

            assertThrows(IllegalArgumentException.class,
                    () -> volume.convertTo(null));
        }

        @Test
        void testNaNRejected() {
            // Exercise na n rejected and check the expected outcome.
            assertThrows(IllegalArgumentException.class,
                    () -> new Quantity<>(
                            Double.NaN, LITRE));
        }

        @Test
        void testOriginalObjectUnchanged() {
            // Exercise original object unchanged and check the expected outcome.
            Quantity<VolumeUnit> original =
                    new Quantity<>(1.0, LITRE);

            Quantity<VolumeUnit> converted =
                    original.convertTo(MILLILITRE);

            assertNotSame(original, converted);
            assertEquals(1.0, original.getValue(), 0.0);
            assertEquals(LITRE, original.getUnit());
        }

        @Test
        void testEquivalentVolumesHaveSameHashCode() {
            // Exercise equivalent volumes have same hash code and check the expected outcome.
            assertEquals(
                    new Quantity<>(1.0, LITRE).hashCode(),
                    new Quantity<>(1000.0, MILLILITRE).hashCode());
        }
    }
}
