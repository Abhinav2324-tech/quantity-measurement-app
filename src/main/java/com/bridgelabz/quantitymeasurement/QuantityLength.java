package com.bridgelabz.quantitymeasurement;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Represents an immutable length and compares lengths in a common unit.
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

    private BigDecimal convertToBaseUnit() {
        // Apply this unit's conversion rule to express the value in the common unit.
        return BigDecimal.valueOf(value)
                .multiply(BigDecimal.valueOf(unit.getConversionFactor()))
                .setScale(6, RoundingMode.HALF_UP)
                .stripTrailingZeros();
    }

    public boolean compare(QuantityLength other) {
        // Convert to base unit using the supplied values.
        return other != null
                && convertToBaseUnit().equals(other.convertToBaseUnit());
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
        // Build the hash from the converted value used by the equality check.
        return convertToBaseUnit().hashCode();
    }
}