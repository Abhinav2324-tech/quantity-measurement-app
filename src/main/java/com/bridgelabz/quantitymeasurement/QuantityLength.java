package com.bridgelabz.quantitymeasurement;

import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;

/**
 * Represents an immutable length that can be compared or converted.
 */
public final class QuantityLength {
    private final double value;
    private final LengthUnit unit;

    public QuantityLength(double value, LengthUnit unit) {
        // Store the values needed by the quantity length.
        if (!Double.isFinite(value)) {
            throw new IllegalArgumentException("Length must be a finite number");
        }

        // Reject the operation when the unit is missing.
        if (unit == null) {
            throw new IllegalArgumentException("Length unit is required");
        }

        this.value = value;
        this.unit = unit;
    }

    public double getValue() {
        return value;
    }

    public LengthUnit getUnit() {
        return unit;
    }

    /**
     * Converts a raw value between length units without applying equality rounding.
     *
     * @throws IllegalArgumentException if the value is not finite, a unit is
     *         null, or the result overflows or underflows the double range
     */
    public static double convert(double value, LengthUnit source, LengthUnit target) {
        // Reject non-finite input before applying the calculation.
        if (!Double.isFinite(value)) {
            throw new IllegalArgumentException("Length must be a finite number");
        }

        if (source == null || target == null) {
            throw new IllegalArgumentException("Source and target units are required");
        }

        if (source == target || value == 0.0) {
            return value;
        }

        double result = toBaseValue(value, source)
                .divide(BigDecimal.valueOf(target.getConversionFactor()),
                        MathContext.DECIMAL128)
                .doubleValue();

        // Reject non-finite results before returning the value.
        if (!Double.isFinite(result) || result == 0.0) {
            throw new IllegalArgumentException("Converted length is outside the double range");
        }

        return result;
    }

    /**
     * Returns a new length in the target unit without changing this object.
     */
    public QuantityLength convertTo(LengthUnit target) {
        // Convert through the common unit before expressing the value in the requested unit.
        return new QuantityLength(convert(value, unit, target), target);
    }
    /**
     * Adds another length and keeps this length's unit.
     */
    public QuantityLength add(QuantityLength other) {
        return add(this, other, unit);
    }

    /**
     * Adds two lengths and defaults to the first operand's unit.
     */
    public static QuantityLength add(QuantityLength first, QuantityLength second) {
        // Reject the operation when the first is missing.
        if (first == null) {
            throw new IllegalArgumentException("First length is required");
        }

        return first.add(second);
    }

    /**
     * Adds two lengths and returns a new result in the requested unit.
     */
    public static QuantityLength add(
            QuantityLength first, QuantityLength second, LengthUnit targetUnit) {

        // Look up the conversion factor used by this operation.
        if (first == null || second == null) {
            throw new IllegalArgumentException("Both lengths are required");
        }

        // Reject the operation when the target unit is missing.
        if (targetUnit == null) {
            throw new IllegalArgumentException("Target unit is required");
        }

        BigDecimal sumInInches = toBaseValue(first.value, first.unit)
                .add(toBaseValue(second.value, second.unit));

        double result = sumInInches
                .divide(BigDecimal.valueOf(targetUnit.getConversionFactor()),
                        MathContext.DECIMAL128)
                .doubleValue();

        // Reject non-finite results before returning the value.
        if (!Double.isFinite(result)
                || (result == 0.0 && sumInInches.signum() != 0)) {
            throw new IllegalArgumentException("Sum is outside the double range");
        }

        return new QuantityLength(result, targetUnit);
    }
    private static BigDecimal toBaseValue(double value, LengthUnit unit) {
        // Look up the conversion factor used by this operation.
        return BigDecimal.valueOf(value)
                .multiply(BigDecimal.valueOf(unit.getConversionFactor()));
    }

    private BigDecimal comparisonKey() {
        return toBaseValue(value, unit)
                .setScale(6, RoundingMode.HALF_UP)
                .stripTrailingZeros();
    }

    public boolean compare(QuantityLength other) {
        return other != null && comparisonKey().equals(other.comparisonKey());
    }

    @Override
    public boolean equals(Object obj) {
        // Compare this object with the supplied value using the class's equality rules.
        if (this == obj) {
            return true;
        }

        if (!(obj instanceof QuantityLength other)) {
            return false;
        }

        return compare(other);
    }

    @Override
    public int hashCode() {
        // Derive the hash using the fields that represent this value.
        return comparisonKey().hashCode();
    }

    @Override
    public String toString() {
        // Format the values for display.
        return value + " " + unit;
    }
}