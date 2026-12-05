/*
 * Checks generic quantity equality, conversion, validation, and arithmetic.
 */
package com.bridgelabz.quantitymeasurement;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static com.bridgelabz.quantitymeasurement.LengthUnit.*;
import static com.bridgelabz.quantitymeasurement.TemperatureUnit.*;
import static com.bridgelabz.quantitymeasurement.VolumeUnit.*;
import static org.junit.jupiter.api.Assertions.*;

class QuantityTest {

    @Nested

    class ExistingQuantityArithmeticRefactoringTest {

        @Test
        void testAdditionBehaviorPreserved() {
            // Exercise addition behavior preserved and check the expected outcome.
            Quantity<LengthUnit> first = new Quantity<>(1.0, FEET);
            Quantity<LengthUnit> second = new Quantity<>(12.0, INCHES);

            Quantity<LengthUnit> result = first.add(second);

            assertEquals(2.0, result.getValue());
            assertEquals(FEET, result.getUnit());
        }

        @Test
        void testAdditionWithExplicitTarget() {
            // Exercise addition with explicit target and check the expected outcome.
            Quantity<LengthUnit> first = new Quantity<>(1.0, FEET);
            Quantity<LengthUnit> second = new Quantity<>(12.0, INCHES);

            Quantity<LengthUnit> result = first.add(second, INCHES);

            assertEquals(24.0, result.getValue());
            assertEquals(INCHES, result.getUnit());
        }

        @Test
        void testSubtractionBehaviorPreserved() {
            // Exercise subtraction behavior preserved and check the expected outcome.
            Quantity<LengthUnit> first = new Quantity<>(10.0, FEET);
            Quantity<LengthUnit> second = new Quantity<>(6.0, INCHES);

            Quantity<LengthUnit> result = first.subtract(second);

            assertEquals(9.5, result.getValue());
            assertEquals(FEET, result.getUnit());
        }

        @Test
        void testSubtractionWithExplicitTarget() {
            // Exercise subtraction with explicit target and check the expected outcome.
            Quantity<LengthUnit> first = new Quantity<>(10.0, FEET);
            Quantity<LengthUnit> second = new Quantity<>(6.0, INCHES);

            Quantity<LengthUnit> result = first.subtract(second, INCHES);

            assertEquals(114.0, result.getValue());
            assertEquals(INCHES, result.getUnit());
        }

        @Test
        void testDivisionBehaviorPreserved() {
            // Exercise division behavior preserved and check the expected outcome.
            Quantity<LengthUnit> first = new Quantity<>(24.0, INCHES);
            Quantity<LengthUnit> second = new Quantity<>(2.0, FEET);

            assertEquals(1.0, first.divide(second), 1e-9);
        }

        @Test
        void testNullValidationConsistency() {
            // Exercise null validation consistency and check the expected outcome.
            Quantity<LengthUnit> quantity = new Quantity<>(10.0, FEET);

            IllegalArgumentException addException =
                    assertThrows(IllegalArgumentException.class,
                            () -> quantity.add(null));

            IllegalArgumentException subtractException =
                    assertThrows(IllegalArgumentException.class,
                            () -> quantity.subtract(null));

            IllegalArgumentException divideException =
                    assertThrows(IllegalArgumentException.class,
                            () -> quantity.divide(null));

            assertEquals(addException.getMessage(),
                    subtractException.getMessage());

            assertEquals(subtractException.getMessage(),
                    divideException.getMessage());
        }

        @Test
        void testNullTargetValidation() {
            // Exercise null target validation and check the expected outcome.
            Quantity<LengthUnit> first = new Quantity<>(10.0, FEET);
            Quantity<LengthUnit> second = new Quantity<>(5.0, FEET);

            assertThrows(IllegalArgumentException.class,
                    () -> first.add(second, null));

            assertThrows(IllegalArgumentException.class,
                    () -> first.subtract(second, null));
        }

        @Test
        void testDivisionByZero() {
            // Exercise division by zero and check the expected outcome.
            Quantity<LengthUnit> first = new Quantity<>(10.0, FEET);
            Quantity<LengthUnit> zero = new Quantity<>(0.0, FEET);

            assertThrows(ArithmeticException.class,
                    () -> first.divide(zero));
        }

        @Test
        void testWeightArithmetic() {
            // Exercise weight arithmetic and check the expected outcome.
            Quantity<WeightUnit> first =
                    new Quantity<>(10.0, WeightUnit.KILOGRAM);

            Quantity<WeightUnit> second =
                    new Quantity<>(5000.0, WeightUnit.GRAM);

            assertEquals(15.0, first.add(second).getValue());
            assertEquals(5.0, first.subtract(second).getValue());
            assertEquals(2.0, first.divide(second), 1e-9);
        }

        @Test
        void testVolumeArithmetic() {
            // Exercise volume arithmetic and check the expected outcome.
            Quantity<VolumeUnit> first =
                    new Quantity<>(5.0, VolumeUnit.LITRE);

            Quantity<VolumeUnit> second =
                    new Quantity<>(1000.0, VolumeUnit.MILLILITRE);

            assertEquals(6.0, first.add(second).getValue());
            assertEquals(4.0, first.subtract(second).getValue());
            assertEquals(5.0, first.divide(second), 1e-9);
        }

        @Test
        void testAdditionAndSubtractionRounding() {
            // Exercise addition and subtraction rounding and check the expected outcome.
            Quantity<LengthUnit> first = new Quantity<>(1.0, FEET);
            Quantity<LengthUnit> second = new Quantity<>(1.0, INCHES);

            assertEquals(1.08, first.add(second).getValue());
            assertEquals(0.92, first.subtract(second).getValue());
        }

        @Test
        void testDivisionDoesNotRoundToTwoDecimals() {
            // Exercise division does not round to two decimals and check the expected outcome.
            Quantity<LengthUnit> first = new Quantity<>(1.0, FEET);
            Quantity<LengthUnit> second = new Quantity<>(3.0, FEET);

            assertEquals(1.0 / 3.0, first.divide(second), 1e-12);
        }

        @Test
        void testOriginalObjectsRemainUnchanged() {
            // Exercise original objects remain unchanged and check the expected outcome.
            Quantity<LengthUnit> first = new Quantity<>(10.0, FEET);
            Quantity<LengthUnit> second = new Quantity<>(2.0, FEET);

            first.add(second);
            first.subtract(second);
            first.divide(second);

            assertEquals(10.0, first.getValue());
            assertEquals(2.0, second.getValue());
        }
    }

    @Nested

    class ExistingQuantitySubtractionDivisionTest {

        // SUBTRACTION TESTS

        @Test
        void testSameUnitSubtraction() {
            // Exercise same unit subtraction and check the expected outcome.
            Quantity<LengthUnit> result =
                    new Quantity<>(10.0, FEET)
                            .subtract(new Quantity<>(5.0, FEET));

            assertEquals(5.0, result.getValue());
            assertEquals(FEET, result.getUnit());
        }

        @Test
        void testCrossUnitSubtraction() {
            // Exercise cross unit subtraction and check the expected outcome.
            Quantity<LengthUnit> result =
                    new Quantity<>(10.0, FEET)
                            .subtract(new Quantity<>(6.0, INCHES));

            assertEquals(9.5, result.getValue());
            assertEquals(FEET, result.getUnit());
        }

        @Test
        void testSubtractionWithTargetUnit() {
            // Exercise subtraction with target unit and check the expected outcome.
            Quantity<LengthUnit> result =
                    new Quantity<>(10.0, FEET)
                            .subtract(
                                    new Quantity<>(6.0, INCHES),
                                    INCHES);

            assertEquals(114.0, result.getValue());
            assertEquals(INCHES, result.getUnit());
        }

        @Test
        void testWeightSubtraction() {
            // Exercise weight subtraction and check the expected outcome.
            Quantity<WeightUnit> result =
                    new Quantity<>(10.0, WeightUnit.KILOGRAM)
                            .subtract(
                                    new Quantity<>(5000.0, WeightUnit.GRAM));

            assertEquals(5.0, result.getValue());
        }

        @Test
        void testVolumeSubtraction() {
            // Exercise volume subtraction and check the expected outcome.
            Quantity<VolumeUnit> result =
                    new Quantity<>(5.0, VolumeUnit.LITRE)
                            .subtract(
                                    new Quantity<>(500.0, VolumeUnit.MILLILITRE));

            assertEquals(4.5, result.getValue());
        }

        @Test
        void testNegativeSubtraction() {
            // Exercise negative subtraction and check the expected outcome.
            Quantity<LengthUnit> result =
                    new Quantity<>(5.0, FEET)
                            .subtract(new Quantity<>(10.0, FEET));

            assertEquals(-5.0, result.getValue());
        }

        @Test
        void testSubtractionResultingInZero() {
            // Exercise subtraction resulting in zero and check the expected outcome.
            Quantity<LengthUnit> result =
                    new Quantity<>(10.0, FEET)
                            .subtract(new Quantity<>(120.0, INCHES));

            assertEquals(0.0, result.getValue());
        }

        @Test
        void testSubtractionWithNegativeOperand() {
            // Exercise subtraction with negative operand and check the expected outcome.
            Quantity<LengthUnit> result =
                    new Quantity<>(5.0, FEET)
                            .subtract(new Quantity<>(-2.0, FEET));

            assertEquals(7.0, result.getValue());
        }

        @Test
        void testSubtractionNonCommutative() {
            // Exercise subtraction non commutative and check the expected outcome.
            Quantity<LengthUnit> first =
                    new Quantity<>(10.0, FEET);

            Quantity<LengthUnit> second =
                    new Quantity<>(5.0, FEET);

            assertNotEquals(
                    first.subtract(second),
                    second.subtract(first));
        }

        @Test
        void testNullSubtractionOperand() {
            // Exercise null subtraction operand and check the expected outcome.
            Quantity<LengthUnit> quantity =
                    new Quantity<>(10.0, FEET);

            assertThrows(IllegalArgumentException.class,
                    () -> quantity.subtract(null));
        }

        @Test
        void testNullSubtractionTarget() {
            // Exercise null subtraction target and check the expected outcome.
            Quantity<LengthUnit> quantity =
                    new Quantity<>(10.0, FEET);

            assertThrows(IllegalArgumentException.class,
                    () -> quantity.subtract(
                            new Quantity<>(5.0, FEET), null));
        }

        @Test
        void testChainedSubtraction() {
            // Exercise chained subtraction and check the expected outcome.
            Quantity<LengthUnit> result =
                    new Quantity<>(10.0, FEET)
                            .subtract(new Quantity<>(2.0, FEET))
                            .subtract(new Quantity<>(1.0, FEET));

            assertEquals(7.0, result.getValue());
        }

        // DIVISION TESTS

        @ParameterizedTest
        @CsvSource({
                "10.0, FEET, 2.0, FEET, 5.0",
                "10.0, FEET, 5.0, FEET, 2.0",
                "24.0, INCHES, 2.0, FEET, 1.0",
                "12.0, INCHES, 1.0, FEET, 1.0",
                "5.0, FEET, 10.0, FEET, 0.5",
                "10.0, FEET, 10.0, FEET, 1.0",
                "0.0, FEET, 10.0, FEET, 0.0",
                "-10.0, FEET, 2.0, FEET, -5.0"
        })
        void testLengthDivision(
                double firstValue,
                LengthUnit firstUnit,
                double secondValue,
                LengthUnit secondUnit,
                double expected) {

            // Exercise length division and check the expected outcome.
            Quantity<LengthUnit> first =
                    new Quantity<>(firstValue, firstUnit);

            Quantity<LengthUnit> second =
                    new Quantity<>(secondValue, secondUnit);

            assertEquals(expected, first.divide(second), 1e-9);
        }

        @Test
        void testWeightDivision() {
            // Exercise weight division and check the expected outcome.
            Quantity<WeightUnit> first =
                    new Quantity<>(2000.0, WeightUnit.GRAM);

            Quantity<WeightUnit> second =
                    new Quantity<>(1.0, WeightUnit.KILOGRAM);

            assertEquals(2.0, first.divide(second), 1e-9);
        }

        @Test
        void testVolumeDivision() {
            // Exercise volume division and check the expected outcome.
            Quantity<VolumeUnit> first =
                    new Quantity<>(1000.0, VolumeUnit.MILLILITRE);

            Quantity<VolumeUnit> second =
                    new Quantity<>(1.0, VolumeUnit.LITRE);

            assertEquals(1.0, first.divide(second), 1e-9);
        }

        @Test
        void testDivisionByZero() {
            // Exercise division by zero and check the expected outcome.
            Quantity<LengthUnit> first =
                    new Quantity<>(10.0, FEET);

            Quantity<LengthUnit> zero =
                    new Quantity<>(0.0, FEET);

            assertThrows(ArithmeticException.class,
                    () -> first.divide(zero));
        }

        @Test
        void testNullDivisionOperand() {
            // Exercise null division operand and check the expected outcome.
            Quantity<LengthUnit> first =
                    new Quantity<>(10.0, FEET);

            assertThrows(IllegalArgumentException.class,
                    () -> first.divide(null));
        }

        @Test
        void testDivisionNonCommutative() {
            // Exercise division non commutative and check the expected outcome.
            Quantity<LengthUnit> first =
                    new Quantity<>(10.0, FEET);

            Quantity<LengthUnit> second =
                    new Quantity<>(5.0, FEET);

            assertNotEquals(
                    first.divide(second),
                    second.divide(first));
        }

        @Test
        void testDivisionLargeRatio() {
            // Exercise division large ratio and check the expected outcome.
            Quantity<WeightUnit> first =
                    new Quantity<>(1000000.0, WeightUnit.KILOGRAM);

            Quantity<WeightUnit> second =
                    new Quantity<>(1.0, WeightUnit.KILOGRAM);

            assertEquals(1000000.0, first.divide(second), 1e-9);
        }

        @Test
        void testDivisionSmallRatio() {
            // Exercise division small ratio and check the expected outcome.
            Quantity<WeightUnit> first =
                    new Quantity<>(1.0, WeightUnit.KILOGRAM);

            Quantity<WeightUnit> second =
                    new Quantity<>(1000000.0, WeightUnit.KILOGRAM);

            assertEquals(0.000001, first.divide(second), 1e-12);
        }

        // INTEGRATION AND IMMUTABILITY TESTS

        @Test
        void testSubtractionAdditionInverse() {
            // Exercise subtraction addition inverse and check the expected outcome.
            Quantity<LengthUnit> first =
                    new Quantity<>(10.0, FEET);

            Quantity<LengthUnit> second =
                    new Quantity<>(2.0, FEET);

            assertEquals(first, first.add(second).subtract(second));
        }

        @Test
        void testSubtractionImmutability() {
            // Exercise subtraction immutability and check the expected outcome.
            Quantity<LengthUnit> original =
                    new Quantity<>(10.0, FEET);

            Quantity<LengthUnit> second =
                    new Quantity<>(5.0, FEET);

            Quantity<LengthUnit> result = original.subtract(second);

            assertNotSame(original, result);
            assertEquals(10.0, original.getValue());
            assertEquals(5.0, second.getValue());
        }

        @Test
        void testDivisionImmutability() {
            // Exercise division immutability and check the expected outcome.
            Quantity<LengthUnit> original =
                    new Quantity<>(10.0, FEET);

            Quantity<LengthUnit> second =
                    new Quantity<>(2.0, FEET);

            double result = original.divide(second);

            assertEquals(5.0, result);
            assertEquals(10.0, original.getValue());
            assertEquals(2.0, second.getValue());
        }

        @Test
        void testSubtractThenDivide() {
            // Exercise subtract then divide and check the expected outcome.
            Quantity<LengthUnit> result =
                    new Quantity<>(10.0, FEET)
                            .subtract(new Quantity<>(2.0, FEET));

            assertEquals(4.0,
                    result.divide(new Quantity<>(2.0, FEET)));
        }
    }

    @Nested

    class ExistingQuantityTemperatureTest {

        // EQUALITY TESTS

        @Test
        void testSameUnitEquality() {
            // Exercise same unit equality and check the expected outcome.
            assertEquals(
                    new Quantity<>(25.0, CELSIUS),
                    new Quantity<>(25.0, CELSIUS));
        }

        @Test
        void testCelsiusFahrenheitEquality() {
            // Exercise celsius fahrenheit equality and check the expected outcome.
            assertEquals(
                    new Quantity<>(0.0, CELSIUS),
                    new Quantity<>(32.0, FAHRENHEIT));
        }

        @Test
        void testCelsiusKelvinEquality() {
            // Exercise celsius kelvin equality and check the expected outcome.
            assertEquals(
                    new Quantity<>(0.0, CELSIUS),
                    new Quantity<>(273.15, KELVIN));
        }

        @Test
        void testBoilingPointEquality() {
            // Exercise boiling point equality and check the expected outcome.
            assertEquals(
                    new Quantity<>(100.0, CELSIUS),
                    new Quantity<>(212.0, FAHRENHEIT));

            assertEquals(
                    new Quantity<>(100.0, CELSIUS),
                    new Quantity<>(373.15, KELVIN));
        }

        @Test
        void testNegativeFortyEquality() {
            // Exercise negative forty equality and check the expected outcome.
            assertEquals(
                    new Quantity<>(-40.0, CELSIUS),
                    new Quantity<>(-40.0, FAHRENHEIT));
        }

        @Test
        void testDifferentTemperaturesNotEqual() {
            // Exercise different temperatures not equal and check the expected outcome.
            assertNotEquals(
                    new Quantity<>(0.0, CELSIUS),
                    new Quantity<>(100.0, CELSIUS));
        }

        // CONVERSION TESTS

        @ParameterizedTest
        @CsvSource({
                "0.0, CELSIUS, FAHRENHEIT, 32.0",
                "100.0, CELSIUS, FAHRENHEIT, 212.0",
                "-40.0, CELSIUS, FAHRENHEIT, -40.0",
                "32.0, FAHRENHEIT, CELSIUS, 0.0",
                "212.0, FAHRENHEIT, CELSIUS, 100.0",
                "0.0, CELSIUS, KELVIN, 273.15",
                "273.15, KELVIN, CELSIUS, 0.0",
                "373.15, KELVIN, CELSIUS, 100.0",
                "0.0, KELVIN, CELSIUS, -273.15",
                "100.0, CELSIUS, CELSIUS, 100.0"
        })
        void testTemperatureConversions(
                double input,
                TemperatureUnit source,
                TemperatureUnit target,
                double expected) {

            // Exercise temperature conversions and check the expected outcome.
            Quantity<TemperatureUnit> result =
                    new Quantity<>(input, source).convertTo(target);

            assertEquals(expected, result.getValue(), 1e-9);
            assertEquals(target, result.getUnit());
        }

        @Test
        void testRoundTripConversion() {
            // Exercise round trip conversion and check the expected outcome.
            Quantity<TemperatureUnit> original =
                    new Quantity<>(100.0, CELSIUS);

            Quantity<TemperatureUnit> result =
                    original.convertTo(FAHRENHEIT).convertTo(CELSIUS);

            assertEquals(original, result);
        }

        // UNSUPPORTED ARITHMETIC

        @Test
        void testAdditionNotSupported() {
            // Exercise addition not supported and check the expected outcome.
            Quantity<TemperatureUnit> first =
                    new Quantity<>(100.0, CELSIUS);

            Quantity<TemperatureUnit> second =
                    new Quantity<>(50.0, CELSIUS);

            assertThrows(UnsupportedOperationException.class,
                    () -> first.add(second));
        }

        @Test
        void testSubtractionNotSupported() {
            // Exercise subtraction not supported and check the expected outcome.
            Quantity<TemperatureUnit> first =
                    new Quantity<>(100.0, CELSIUS);

            Quantity<TemperatureUnit> second =
                    new Quantity<>(50.0, CELSIUS);

            assertThrows(UnsupportedOperationException.class,
                    () -> first.subtract(second));
        }

        @Test
        void testDivisionNotSupported() {
            // Exercise division not supported and check the expected outcome.
            Quantity<TemperatureUnit> first =
                    new Quantity<>(100.0, CELSIUS);

            Quantity<TemperatureUnit> second =
                    new Quantity<>(50.0, CELSIUS);

            assertThrows(UnsupportedOperationException.class,
                    () -> first.divide(second));
        }

        @Test
        void testUnsupportedOperationMessage() {
            // Exercise unsupported operation message and check the expected outcome.
            Quantity<TemperatureUnit> first =
                    new Quantity<>(100.0, CELSIUS);

            UnsupportedOperationException exception =
                    assertThrows(
                            UnsupportedOperationException.class,
                            () -> first.add(
                                    new Quantity<>(50.0, CELSIUS)));

            assertTrue(exception.getMessage().contains("Temperature"));
        }

        // OPERATION CAPABILITIES

        @Test
        void testTemperatureDoesNotSupportArithmetic() {
            // Exercise temperature does not support arithmetic and check the expected outcome.
            assertFalse(CELSIUS.supportsArithmetic());
            assertFalse(FAHRENHEIT.supportsAddition());
            assertFalse(KELVIN.supportsSubtraction());
            assertFalse(KELVIN.supportsDivision());
        }

        @Test
        void testOtherCategoriesSupportArithmetic() {
            // Exercise other categories support arithmetic and check the expected outcome.
            assertTrue(LengthUnit.FEET.supportsAddition());
            assertTrue(WeightUnit.KILOGRAM.supportsDivision());
            assertTrue(VolumeUnit.LITRE.supportsSubtraction());
        }

        // CROSS-CATEGORY TYPE SAFETY

        @Test
        void testTemperatureVsOtherCategories() {
            // Exercise temperature vs other categories and check the expected outcome.
            Quantity<TemperatureUnit> temperature =
                    new Quantity<>(100.0, CELSIUS);

            assertNotEquals(
                    temperature,
                    new Quantity<>(100.0, LengthUnit.FEET));

            assertNotEquals(
                    temperature,
                    new Quantity<>(100.0, WeightUnit.KILOGRAM));

            assertNotEquals(
                    temperature,
                    new Quantity<>(100.0, VolumeUnit.LITRE));
        }

        // VALIDATION AND IMMUTABILITY

        @Test
        void testNullUnitRejected() {
            // Exercise null unit rejected and check the expected outcome.
            assertThrows(IllegalArgumentException.class,
                    () -> new Quantity<TemperatureUnit>(100.0, null));
        }

        @Test
        void testInvalidValueRejected() {
            // Exercise invalid value rejected and check the expected outcome.
            assertThrows(IllegalArgumentException.class,
                    () -> new Quantity<>(Double.NaN, CELSIUS));
        }

        @Test
        void testNullConversionTargetRejected() {
            // Exercise null conversion target rejected and check the expected outcome.
            Quantity<TemperatureUnit> temperature =
                    new Quantity<>(100.0, CELSIUS);

            assertThrows(IllegalArgumentException.class,
                    () -> temperature.convertTo(null));
        }

        @Test
        void testConversionDoesNotModifyOriginal() {
            // Exercise conversion does not modify original and check the expected outcome.
            Quantity<TemperatureUnit> original =
                    new Quantity<>(100.0, CELSIUS);

            Quantity<TemperatureUnit> converted =
                    original.convertTo(FAHRENHEIT);

            assertNotSame(original, converted);
            assertEquals(100.0, original.getValue());
            assertEquals(CELSIUS, original.getUnit());
            assertEquals(212.0, converted.getValue());
        }

        @Test
        void testEquivalentTemperaturesHaveSameHashCode() {
            // Exercise equivalent temperatures have same hash code and check the expected outcome.
            assertEquals(
                    new Quantity<>(0.0, CELSIUS).hashCode(),
                    new Quantity<>(32.0, FAHRENHEIT).hashCode());
        }

        @Test
        void testTemperatureUnitNames() {
            // Exercise temperature unit names and check the expected outcome.
            assertEquals("CELSIUS", CELSIUS.getUnitName());
            assertEquals("FAHRENHEIT", FAHRENHEIT.getUnitName());
            assertEquals("KELVIN", KELVIN.getUnitName());
        }
    }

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
