
package com.bridgelabz.quantitymeasurement;

/**
 * UC9: Defines weight units and their conversion factors
 * relative to kilograms.
 */
public enum WeightUnit implements IMeasurable {

    KILOGRAM(1.0),
    GRAM(0.001),
    POUND(0.453592);

    private final double conversionFactor;

    WeightUnit(double conversionFactor) {
        // Store the values needed by the weight unit.
        this.conversionFactor = conversionFactor;
    }

    public double getConversionFactor() {
        return conversionFactor;
    }

    /**
     * Converts the given weight to kilograms.
     */
    public double convertToBaseUnit(double value) {
        // Apply this unit's conversion rule to express the value in the common unit.
        return value * conversionFactor;
    }

    /**
     * Converts kilograms to the current unit.
     */
    public double convertFromBaseUnit(double baseValue) {
        // Apply the inverse conversion to express the common value in this unit.
        return baseValue / conversionFactor;
    }
    @Override
    public String getUnitName() {
        return name();
    }
}
