/*
 * Checks supported operations and input validation for weights.
 */
package com.bridgelabz.quantitymeasurement;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.*;

class QuantityWeightTest {

    @Nested

    class ExistingQuantityWeightTest {

        @Test
        void testSameUnitEquality() {
            // Exercise same unit equality and check the expected outcome.
            assertEquals(
                    new QuantityWeight(1.0, WeightUnit.KILOGRAM),
                    new QuantityWeight(1.0, WeightUnit.KILOGRAM));
        }

        @Test
        void testDifferentValues() {
            // Exercise different values and check the expected outcome.
            assertNotEquals(
                    new QuantityWeight(1.0, WeightUnit.KILOGRAM),
                    new QuantityWeight(2.0, WeightUnit.KILOGRAM));
        }

        @Test
        void testKilogramGramEquality() {
            // Exercise kilogram gram equality and check the expected outcome.
            assertEquals(
                    new QuantityWeight(1.0, WeightUnit.KILOGRAM),
                    new QuantityWeight(1000.0, WeightUnit.GRAM));
        }

        @Test
        void testKilogramPoundEquality() {
            // Exercise kilogram pound equality and check the expected outcome.
            assertEquals(
                    new QuantityWeight(1.0, WeightUnit.KILOGRAM),
                    new QuantityWeight(2.20462, WeightUnit.POUND));
        }

        @Test
        void testGramPoundEquality() {
            // Exercise gram pound equality and check the expected outcome.
            assertEquals(
                    new QuantityWeight(453.592, WeightUnit.GRAM),
                    new QuantityWeight(1.0, WeightUnit.POUND));
        }

        @Test
        void testNullComparison() {
            // Exercise null comparison and check the expected outcome.
            assertNotEquals(
                    new QuantityWeight(1.0, WeightUnit.KILOGRAM),
                    null);
        }

        @Test
        void testDifferentClassComparison() {
            // Exercise different class comparison and check the expected outcome.
            assertNotEquals(
                    new QuantityWeight(1.0, WeightUnit.KILOGRAM),
                    "1.0");
        }

        @Test
        void testSameReference() {
            // Exercise same reference and check the expected outcome.
            QuantityWeight weight =
                    new QuantityWeight(1.0, WeightUnit.KILOGRAM);

            assertEquals(weight, weight);
        }

        @ParameterizedTest
        @CsvSource({
                "1.0, KILOGRAM, GRAM, 1000.0",
                "1000.0, GRAM, KILOGRAM, 1.0",
                "1.0, POUND, KILOGRAM, 0.453592",
                "1.0, KILOGRAM, POUND, 2.2046244202",
                "500.0, GRAM, POUND, 1.1023122101"
        })
        void testWeightConversion(
                double value,
                WeightUnit source,
                WeightUnit target,
                double expected) {

            // Exercise weight conversion and check the expected outcome.
            QuantityWeight result =
                    new QuantityWeight(value, source)
                            .convertTo(target);

            assertEquals(expected, result.getValue(), 1e-6);
            assertEquals(target, result.getUnit());
        }

        @Test
        void testSameUnitAddition() {
            // Exercise same unit addition and check the expected outcome.
            QuantityWeight result = QuantityWeight.add(
                    new QuantityWeight(1.0, WeightUnit.KILOGRAM),
                    new QuantityWeight(2.0, WeightUnit.KILOGRAM));

            assertEquals(3.0, result.getValue(), 1e-6);
            assertEquals(WeightUnit.KILOGRAM, result.getUnit());
        }

        @Test
        void testCrossUnitAddition() {
            // Exercise cross unit addition and check the expected outcome.
            QuantityWeight result = QuantityWeight.add(
                    new QuantityWeight(1.0, WeightUnit.KILOGRAM),
                    new QuantityWeight(500.0, WeightUnit.GRAM));

            assertEquals(1.5, result.getValue(), 1e-6);
            assertEquals(WeightUnit.KILOGRAM, result.getUnit());
        }

        @Test
        void testAdditionWithTargetUnit() {
            // Exercise addition with target unit and check the expected outcome.
            QuantityWeight result = QuantityWeight.add(
                    new QuantityWeight(1.0, WeightUnit.KILOGRAM),
                    new QuantityWeight(500.0, WeightUnit.GRAM),
                    WeightUnit.GRAM);

            assertEquals(1500.0, result.getValue(), 1e-6);
            assertEquals(WeightUnit.GRAM, result.getUnit());
        }

        @Test
        void testAdditionIsCommutative() {
            // Exercise addition is commutative and check the expected outcome.
            QuantityWeight first =
                    new QuantityWeight(1.0, WeightUnit.KILOGRAM);

            QuantityWeight second =
                    new QuantityWeight(500.0, WeightUnit.GRAM);

            assertEquals(
                    QuantityWeight.add(first, second, WeightUnit.GRAM),
                    QuantityWeight.add(second, first, WeightUnit.GRAM));
        }

        @Test
        void testLengthWeightIncompatibility() {
            // Exercise length weight incompatibility and check the expected outcome.
            QuantityWeight weight =
                    new QuantityWeight(1.0, WeightUnit.KILOGRAM);

            QuantityLength length =
                    new QuantityLength(1.0, LengthUnit.FEET);

            assertNotEquals(weight, length);
        }

        @Test
        void testNullUnitRejected() {
            // Exercise null unit rejected and check the expected outcome.
            assertThrows(IllegalArgumentException.class,
                    () -> new QuantityWeight(1.0, null));
        }

        @Test
        void testNaNRejected() {
            // Exercise na n rejected and check the expected outcome.
            assertThrows(IllegalArgumentException.class,
                    () -> new QuantityWeight(
                            Double.NaN, WeightUnit.KILOGRAM));
        }

        @Test
        void testInfinityRejected() {
            // Exercise infinity rejected and check the expected outcome.
            assertThrows(IllegalArgumentException.class,
                    () -> new QuantityWeight(
                            Double.POSITIVE_INFINITY,
                            WeightUnit.KILOGRAM));
        }

        @Test
        void testNullTargetRejected() {
            // Exercise null target rejected and check the expected outcome.
            QuantityWeight weight =
                    new QuantityWeight(1.0, WeightUnit.KILOGRAM);

            assertThrows(IllegalArgumentException.class,
                    () -> weight.convertTo(null));
        }

        @Test
        void testZeroAndNegativeAddition() {
            // Exercise zero and negative addition and check the expected outcome.
            QuantityWeight result = QuantityWeight.add(
                    new QuantityWeight(0.0, WeightUnit.KILOGRAM),
                    new QuantityWeight(-500.0, WeightUnit.GRAM));

            assertEquals(-0.5, result.getValue(), 1e-6);
        }

        @Test
        void testOriginalObjectsRemainUnchanged() {
            // Exercise original objects remain unchanged and check the expected outcome.
            QuantityWeight original =
                    new QuantityWeight(1.0, WeightUnit.KILOGRAM);

            QuantityWeight converted =
                    original.convertTo(WeightUnit.GRAM);

            assertNotSame(original, converted);
            assertEquals(1.0, original.getValue(), 0.0);
            assertEquals(WeightUnit.KILOGRAM, original.getUnit());
        }

        @Test
        void testEquivalentWeightsHaveSameHashCode() {
            // Exercise equivalent weights have same hash code and check the expected outcome.
            assertEquals(
                    new QuantityWeight(1.0, WeightUnit.KILOGRAM).hashCode(),
                    new QuantityWeight(1000.0, WeightUnit.GRAM).hashCode());
        }
    }
}
