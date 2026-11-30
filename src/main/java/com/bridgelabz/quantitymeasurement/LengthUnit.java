package com.bridgelabz.quantitymeasurement;

/**
 * Defines how many inches are in one unit of each supported length.
 */
public enum LengthUnit {
    FEET(12.0),
    INCHES(1.0);

    private final double conversionFactor;

    LengthUnit(double conversionFactor) {
        // Store the values needed by the length unit.
        this.conversionFactor = conversionFactor;
    }

    public double getConversionFactor() {
        return conversionFactor;
    }
}