package com.bridgelabz.quantitymeasurement;

import java.math.BigDecimal;
import java.math.MathContext;

/**
 * Owns length unit conversions to and from feet.
 */
public enum LengthUnit implements IMeasurable {
    FEET(12.0),
    INCHES(1.0),
    YARDS(36.0),
    CENTIMETERS(1.0 / 2.54);

    private static final BigDecimal INCHES_PER_FOOT = BigDecimal.valueOf(12);
    private final BigDecimal inchesPerUnit;

    LengthUnit(double inchesPerUnit) {
        // Store the values needed by the length unit.
        this.inchesPerUnit = BigDecimal.valueOf(inchesPerUnit);
    }

    public double getConversionFactor() {
        return convertToBaseUnit(1.0);
    }

    public double convertToBaseUnit(double value) {
        // Apply this unit's conversion rule to express the value in the common unit.
        return convertToBaseUnit(BigDecimal.valueOf(value)).doubleValue();
    }

    public double convertFromBaseUnit(double baseValue) {
        // Apply the inverse conversion to express the common value in this unit.
        return convertFromBaseUnit(BigDecimal.valueOf(baseValue)).doubleValue();
    }

    @Override
    public String getUnitName() {
        return "";
    }

    BigDecimal convertToBaseUnit(BigDecimal value) {
        // Apply this unit's conversion rule to express the value in the common unit.
        return toInches(value).divide(INCHES_PER_FOOT, MathContext.DECIMAL128);
    }

    BigDecimal convertFromBaseUnit(BigDecimal baseValue) {
        // Apply the inverse conversion to express the common value in this unit.
        return baseValue.multiply(INCHES_PER_FOOT)
                .divide(inchesPerUnit, MathContext.DECIMAL128);
    }

    BigDecimal toInches(BigDecimal value) {
        return value.multiply(inchesPerUnit);
    }
}