
package com.bridgelabz.quantitymeasurement;

/**
 * UC11: Volume units with conversion factors relative to litres.
 */
public enum VolumeUnit implements IMeasurable {

    LITRE(1.0),
    MILLILITRE(0.001),
    GALLON(3.78541);

    private final double conversionFactor;

    VolumeUnit(double conversionFactor) {
        // Store the values needed by the volume unit.
        this.conversionFactor = conversionFactor;
    }

    @Override
    public double getConversionFactor() {
        return conversionFactor;
    }

    /**
     * Converts the given volume to litres.
     */
    @Override
    public double convertToBaseUnit(double value) {
        // Apply this unit's conversion rule to express the value in the common unit.
        return value * conversionFactor;
    }

    /**
     * Converts litres to the current unit.
     */
    @Override
    public double convertFromBaseUnit(double baseValue) {
        // Apply the inverse conversion to express the common value in this unit.
        return baseValue / conversionFactor;
    }

    @Override
    public String getUnitName() {
        return name();
    }
}
