/*
 * Exercises quantity subtraction division behavior and checks the expected
 * results for the cases in this use case.
 */

package com.bridgelabz.quantitymeasurement;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static com.bridgelabz.quantitymeasurement.LengthUnit.*;
import static org.junit.jupiter.api.Assertions.*;

class QuantitySubtractionDivisionTest {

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
