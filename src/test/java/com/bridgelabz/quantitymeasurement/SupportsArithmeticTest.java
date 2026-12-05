/*
 * Checks the operation capability used by length, weight, and temperature units.
 */
package com.bridgelabz.quantitymeasurement;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SupportsArithmeticTest {

    @Test
    void permitsAdditionsByDefault() {
        // A length unit inherits the default arithmetic capability.
        assertTrue(IMeasurable.DEFAULT_ARITHMETIC_SUPPORT.isSupported());
        assertTrue(LengthUnit.FEET.supportsAddition());
    }

    @Test
    void permitsWeightSubtraction() {
        // Verify a weight unit can validate its subtraction operation.
        assertDoesNotThrow(() -> WeightUnit.GRAM.validateOperationSupport("SUBTRACT"));
    }

    @Test
    void permitsVolumeDivision() {
        // Check that the shared capability allows division for a volume unit.
        assertTrue(VolumeUnit.LITRE.supportsDivision());
        assertDoesNotThrow(() -> VolumeUnit.LITRE.validateOperationSupport("DIVIDE"));
    }

    @Test
    void disablesTemperatureArithmetic() {
        // Check the capability override in an absolute temperature unit.
        assertFalse(TemperatureUnit.KELVIN.supportsAddition());
        assertFalse(TemperatureUnit.FAHRENHEIT.supportsDivision());
    }

    @Test
    void canReadCapabilityFromASuppliedRule() {
        // Assign a rule that changes its answer and observe the current value.
        var enabled = new java.util.concurrent.atomic.AtomicBoolean();
        SupportsArithmetic rule = enabled::get;
        assertFalse(rule.isSupported());
        enabled.set(true);
        assertTrue(rule.isSupported());
    }
}
