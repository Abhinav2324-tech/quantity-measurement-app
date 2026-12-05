/*
 * Checks length equality, normalization, conversions, and addition by use case.
 */
package com.bridgelabz.quantitymeasurement;

import java.util.Map;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.EnumSource;
import org.junit.jupiter.params.provider.ValueSource;
import static com.bridgelabz.quantitymeasurement.LengthUnit.*;
import static org.junit.jupiter.api.Assertions.*;

class QuantityLengthTest {

    @Nested

    class ExistingQuantityLengthAdditionTest {

        @ParameterizedTest
        @CsvSource({
                "1.0, FEET, 2.0, FEET, 3.0",
                "6.0, INCHES, 6.0, INCHES, 12.0",
                "1.0, FEET, 12.0, INCHES, 2.0",
                "12.0, INCHES, 1.0, FEET, 24.0",
                "1.0, YARDS, 3.0, FEET, 2.0",
                "36.0, INCHES, 1.0, YARDS, 72.0",
                "2.54, CENTIMETERS, 1.0, INCHES, 5.08",
                "5.0, FEET, 0.0, INCHES, 5.0",
                "5.0, FEET, -2.0, FEET, 3.0",
                "1000000.0, FEET, 1000000.0, FEET, 2000000.0",
                "0.001, FEET, 0.002, FEET, 0.003"
        })
        void testAdditionUsesFirstUnit(
                double firstValue, LengthUnit firstUnit,
                double secondValue, LengthUnit secondUnit,
                double expectedValue) {

            // Exercise addition uses first unit and check the expected outcome.
            QuantityLength first = new QuantityLength(firstValue, firstUnit);
            QuantityLength second = new QuantityLength(secondValue, secondUnit);
            QuantityLength result = first.add(second);

            assertEquals(expectedValue, result.getValue(), 1e-9);
            assertEquals(firstUnit, result.getUnit());
        }

        @Test
        void testChangingOrderPreservesPhysicalLength() {
            // Exercise changing order preserves physical length and check the expected outcome.
            QuantityLength foot = new QuantityLength(1.0, FEET);
            QuantityLength inches = new QuantityLength(12.0, INCHES);

            assertEquals(QuantityLength.add(foot, inches),
                    QuantityLength.add(inches, foot));
        }

        @Test
        void testAdditionDoesNotChangeTheOriginalOperands() {
            // Exercise addition does not change the original operands and check the expected outcome.
            QuantityLength first = new QuantityLength(1.0, FEET);
            QuantityLength second = new QuantityLength(12.0, INCHES);

            QuantityLength result = first.add(second);

            assertNotSame(first, result);
            assertEquals(1.0, first.getValue(), 0.0);
            assertEquals(FEET, first.getUnit());
            assertEquals(12.0, second.getValue(), 0.0);
            assertEquals(INCHES, second.getUnit());
        }

        @Test
        void testNullFirstOperandIsRejected() {
            // Exercise null first operand is rejected and check the expected outcome.
            assertThrows(IllegalArgumentException.class,
                    () -> QuantityLength.add(null, new QuantityLength(1.0, FEET)));
        }

        @Test
        void testNullSecondOperandIsRejected() {
            // Exercise null second operand is rejected and check the expected outcome.
            QuantityLength first = new QuantityLength(1.0, FEET);

            assertThrows(IllegalArgumentException.class, () -> first.add(null));
        }

        @Test
        void testAdditionOverflowIsRejected() {
            // Exercise addition overflow is rejected and check the expected outcome.
            QuantityLength large = new QuantityLength(Double.MAX_VALUE, FEET);

            assertThrows(IllegalArgumentException.class, () -> large.add(large));
        }
    }

    @Nested

    class ExistingQuantityLengthConversionTest {

        @ParameterizedTest
        @CsvSource({
                "1.0, FEET, INCHES, 12.0",
                "24.0, INCHES, FEET, 2.0",
                "1.0, YARDS, INCHES, 36.0",
                "72.0, INCHES, YARDS, 2.0",
                "2.54, CENTIMETERS, INCHES, 1.0",
                "6.0, FEET, YARDS, 2.0",
                "3.0, YARDS, FEET, 9.0",
                "1.0, CENTIMETERS, INCHES, 0.3937007874",
                "5.0, FEET, FEET, 5.0",
                "0.0, FEET, INCHES, 0.0",
                "-1.0, FEET, INCHES, -12.0"
        })
        void testConvert(double value, LengthUnit source, LengthUnit target, double expected) {
            // Exercise convert and check the expected outcome.
            assertEquals(expected, QuantityLength.convert(value, source, target), 1e-9);
        }

        @Test
        void testRoundTripPreservesValue() {
            // Exercise round trip preserves value and check the expected outcome.
            double centimeters = QuantityLength.convert(2.75, YARDS, CENTIMETERS);
            assertEquals(2.75, QuantityLength.convert(centimeters, CENTIMETERS, YARDS), 1e-9);
        }

        @Test
        void testConvertToReturnsNewObjectWithoutChangingOriginal() {
            // Exercise convert to returns new object without changing original and check the expected outcome.
            QuantityLength original = new QuantityLength(1.0, FEET);
            QuantityLength converted = original.convertTo(INCHES);

            assertNotSame(original, converted);
            assertEquals(FEET, original.getUnit());
            assertEquals(1.0, original.getValue(), 0.0);
            assertEquals(INCHES, converted.getUnit());
            assertEquals(12.0, converted.getValue(), 0.0);
        }

        @Test
        void testNullSourceIsRejected() {
            // Exercise null source is rejected and check the expected outcome.
            assertThrows(IllegalArgumentException.class,
                    () -> QuantityLength.convert(1.0, null, INCHES));
        }

        @Test
        void testNullTargetIsRejected() {
            // Exercise null target is rejected and check the expected outcome.
            assertThrows(IllegalArgumentException.class,
                    () -> QuantityLength.convert(1.0, FEET, null));
        }

        @ParameterizedTest
        @ValueSource(doubles = {Double.NaN, Double.POSITIVE_INFINITY, Double.NEGATIVE_INFINITY})
        void testNonFiniteValuesAreRejected(double value) {
            // Exercise non finite values are rejected and check the expected outcome.
            assertThrows(IllegalArgumentException.class,
                    () -> QuantityLength.convert(value, FEET, INCHES));
        }

        @Test
        void testLargeValueWithRepresentableResult() {
            // Exercise large value with representable result and check the expected outcome.
            assertEquals(3e307, QuantityLength.convert(1e307, YARDS, FEET), 3e295);
        }

        @Test
        void testSmallValueIsNotRoundedToZero() {
            // Exercise small value is not rounded to zero and check the expected outcome.
            assertEquals(1.2e-8, QuantityLength.convert(1e-9, FEET, INCHES), 1e-18);
        }

        @Test
        void testOverflowIsRejected() {
            // Exercise overflow is rejected and check the expected outcome.
            assertThrows(IllegalArgumentException.class,
                    () -> QuantityLength.convert(Double.MAX_VALUE, YARDS, INCHES));
        }

        @Test
        void testUnderflowIsRejected() {
            // Exercise underflow is rejected and check the expected outcome.
            assertThrows(IllegalArgumentException.class,
                    () -> QuantityLength.convert(Double.MIN_VALUE, INCHES, YARDS));
        }
    }

    @Nested

    class ExistingQuantityLengthTargetAdditionTest {

        @ParameterizedTest
        @CsvSource({
                "1.0, FEET, 12.0, INCHES, FEET, 2.0",
                "1.0, FEET, 12.0, INCHES, INCHES, 24.0",
                "1.0, FEET, 12.0, INCHES, YARDS, 0.6666666666666666",
                "1.0, INCHES, 1.0, INCHES, CENTIMETERS, 5.08",
                "2.0, YARDS, 3.0, FEET, YARDS, 3.0",
                "2.0, YARDS, 3.0, FEET, FEET, 9.0",
                "5.0, FEET, 0.0, INCHES, YARDS, 1.6666666666666667",
                "5.0, FEET, -2.0, FEET, INCHES, 36.0",
                "1000.0, FEET, 500.0, FEET, INCHES, 18000.0",
                "12.0, INCHES, 12.0, INCHES, YARDS, 0.6666666666666666"
        })
        void testAdditionInRequestedUnit(
                double firstValue, LengthUnit firstUnit,
                double secondValue, LengthUnit secondUnit,
                LengthUnit target, double expected) {

            // Exercise addition in requested unit and check the expected outcome.
            QuantityLength first = new QuantityLength(firstValue, firstUnit);
            QuantityLength second = new QuantityLength(secondValue, secondUnit);

            QuantityLength result = QuantityLength.add(first, second, target);

            assertEquals(expected, result.getValue(), 1e-9);
            assertEquals(target, result.getUnit());
        }

        @Test
        void testChangingOrderWithSameTargetGivesSameResult() {
            // Exercise changing order with same target gives same result and check the expected outcome.
            QuantityLength foot = new QuantityLength(1.0, FEET);
            QuantityLength inches = new QuantityLength(12.0, INCHES);

            assertEquals(QuantityLength.add(foot, inches, YARDS),
                    QuantityLength.add(inches, foot, YARDS));
        }

        @Test
        void testNullTargetIsRejected() {
            // Exercise null target is rejected and check the expected outcome.
            QuantityLength foot = new QuantityLength(1.0, FEET);
            QuantityLength inches = new QuantityLength(12.0, INCHES);

            assertThrows(IllegalArgumentException.class,
                    () -> QuantityLength.add(foot, inches, null));
        }

        @Test
        void testNullOperandsAreRejectedWithAnExplicitTarget() {
            // Exercise null operands are rejected with an explicit target and check the expected outcome.
            QuantityLength foot = new QuantityLength(1.0, FEET);

            assertThrows(IllegalArgumentException.class,
                    () -> QuantityLength.add(null, foot, INCHES));
            assertThrows(IllegalArgumentException.class,
                    () -> QuantityLength.add(foot, null, INCHES));
        }

        @Test
        void testAllSourceAndTargetUnitCombinations() {
            // Exercise all source and target unit combinations and check the expected outcome.
            Map<LengthUnit, Double> oneFoot = Map.of(
                    FEET, 1.0,
                    INCHES, 12.0,
                    YARDS, 1.0 / 3.0,
                    CENTIMETERS, 30.48);

            for (LengthUnit firstUnit : LengthUnit.values()) {
                for (LengthUnit secondUnit : LengthUnit.values()) {
                    for (LengthUnit target : LengthUnit.values()) {
                        QuantityLength first =
                                new QuantityLength(oneFoot.get(firstUnit), firstUnit);
                        QuantityLength second =
                                new QuantityLength(oneFoot.get(secondUnit), secondUnit);

                        QuantityLength result = QuantityLength.add(first, second, target);

                        assertEquals(2 * oneFoot.get(target), result.getValue(), 1e-9);
                        assertEquals(target, result.getUnit());
                    }
                }
            }
        }
    }

    @Nested

    class ExistingQuantityMeasurementAppTest {

        @ParameterizedTest
        @EnumSource(LengthUnit.class)
        void testSameUnit_SameValue(LengthUnit unit) {
            // Exercise same unit same value and check the expected outcome.
            assertTrue(new QuantityLength(1.0, unit).equals(new QuantityLength(1.0, unit)));
        }

        @ParameterizedTest
        @EnumSource(LengthUnit.class)
        void testSameUnit_DifferentValue(LengthUnit unit) {
            // Exercise same unit different value and check the expected outcome.
            assertFalse(new QuantityLength(1.0, unit).equals(new QuantityLength(2.0, unit)));
        }

        @ParameterizedTest
        @EnumSource(LengthUnit.class)
        void testNullComparison(LengthUnit unit) {
            // Exercise null comparison and check the expected outcome.
            assertFalse(new QuantityLength(1.0, unit).equals(null));
        }

        @ParameterizedTest
        @EnumSource(LengthUnit.class)
        void testDifferentClass(LengthUnit unit) {
            // Exercise different class and check the expected outcome.
            assertFalse(new QuantityLength(1.0, unit).equals("1.0"));
        }

        @ParameterizedTest
        @EnumSource(LengthUnit.class)
        void testSameReference(LengthUnit unit) {
            // Exercise same reference and check the expected outcome.
            QuantityLength length = new QuantityLength(1.0, unit);
            assertTrue(length.equals(length));
        }

        @Test
        void testFeetToInches_EquivalentValue() {
            // Exercise feet to inches equivalent value and check the expected outcome.
            assertEquals(new QuantityLength(1.0, LengthUnit.FEET),
                    new QuantityLength(12.0, LengthUnit.INCHES));
        }

        @Test
        void testInchesToFeet_EquivalentValue() {
            // Exercise inches to feet equivalent value and check the expected outcome.
            assertEquals(new QuantityLength(12.0, LengthUnit.INCHES),
                    new QuantityLength(1.0, LengthUnit.FEET));
        }

        @Test
        void testCrossUnit_DifferentValue() {
            // Exercise cross unit different value and check the expected outcome.
            assertNotEquals(new QuantityLength(1.0, LengthUnit.FEET),
                    new QuantityLength(10.0, LengthUnit.INCHES));
        }

        @Test
        void testNullUnit_IsRejected() {
            // Exercise null unit is rejected and check the expected outcome.
            assertThrows(IllegalArgumentException.class,
                    () -> new QuantityLength(1.0, null));
        }

        @Test
        void testNaN_IsRejected() {
            // Exercise na n is rejected and check the expected outcome.
            assertThrows(IllegalArgumentException.class,
                    () -> new QuantityLength(Double.NaN, LengthUnit.FEET));
        }

        @Test
        void testEquivalentLengths_HaveSameHashCode() {
            // Exercise equivalent lengths have same hash code and check the expected outcome.
            assertEquals(new QuantityLength(1.0, LengthUnit.FEET).hashCode(),
                    new QuantityLength(12.0, LengthUnit.INCHES).hashCode());
        }
        @ParameterizedTest
        @CsvSource({
                "1.0, YARDS, 3.0, FEET",
                "3.0, FEET, 1.0, YARDS",
                "1.0, YARDS, 36.0, INCHES",
                "36.0, INCHES, 1.0, YARDS",
                "1.0, CENTIMETERS, 0.393701, INCHES",
                "2.54, CENTIMETERS, 1.0, INCHES",
                "1.0, YARDS, 91.44, CENTIMETERS"
        })
        void testExtendedUnits_EquivalentValues(
                double firstValue, LengthUnit firstUnit,
                double secondValue, LengthUnit secondUnit) {
            // Exercise extended units equivalent values and check the expected outcome.
            assertEquals(new QuantityLength(firstValue, firstUnit),
                    new QuantityLength(secondValue, secondUnit));
        }

        @Test
        void testYardsToFeet_NonEquivalentValues() {
            // Exercise yards to feet non equivalent values and check the expected outcome.
            assertNotEquals(new QuantityLength(1.0, LengthUnit.YARDS),
                    new QuantityLength(2.0, LengthUnit.FEET));
        }

        @Test
        void testCentimetersToFeet_NonEquivalentValues() {
            // Exercise centimeters to feet non equivalent values and check the expected outcome.
            assertNotEquals(new QuantityLength(1.0, LengthUnit.CENTIMETERS),
                    new QuantityLength(1.0, LengthUnit.FEET));
        }

        @Test
        void testRoundedEquivalentLengths_HaveSameHashCode() {
            // Exercise rounded equivalent lengths have same hash code and check the expected outcome.
            assertEquals(new QuantityLength(1.0, LengthUnit.CENTIMETERS).hashCode(),
                    new QuantityLength(0.393701, LengthUnit.INCHES).hashCode());
        }
    }
}
