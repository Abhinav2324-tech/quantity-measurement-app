/*
 * Checks length equality, normalization, conversions, and addition by use case.
 */
package com.bridgelabz.quantitymeasurement;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.EnumSource;
import static org.junit.jupiter.api.Assertions.*;

class QuantityLengthTest {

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
