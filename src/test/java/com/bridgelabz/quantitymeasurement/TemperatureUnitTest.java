/*
 * Checks temperature offsets, scaling, and unsupported arithmetic.
 */
package com.bridgelabz.quantitymeasurement;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TemperatureUnitTest {

    @Test
    void convertsFahrenheitFreezingPoint() {
        // Convert the Fahrenheit freezing point to base Celsius.
        assertEquals(0.0, TemperatureUnit.FAHRENHEIT.convertToBaseUnit(32), 1e-9);
    }

    @Test
    void convertsCelsiusBoilingPointToFahrenheit() {
        // Check the inverse formula at the Celsius boiling point.
        assertEquals(212.0, TemperatureUnit.FAHRENHEIT.convertFromBaseUnit(100), 1e-9);
    }

    @Test
    void removesTheKelvinOffset() {
        // Convert the Kelvin freezing point to zero Celsius.
        assertEquals(0.0, TemperatureUnit.KELVIN.convertToBaseUnit(273.15), 1e-9);
    }

    @Test
    void preservesNegativeCelsiusValues() {
        // The base unit must retain negative temperatures.
        assertEquals(-40.0, TemperatureUnit.CELSIUS.convertToBaseUnit(-40));
    }

    @Test
    void rejectsArithmeticInAnAbsoluteScale() {
        // Keep temperature conversion separate from unsupported arithmetic.
        assertFalse(TemperatureUnit.CELSIUS.supportsArithmetic());
        assertThrows(UnsupportedOperationException.class, () -> TemperatureUnit.KELVIN.validateOperationSupport("ADD"));
    }
}
