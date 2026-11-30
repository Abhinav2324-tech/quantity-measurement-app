/*
 * Defines the input fields used to identify a measured value and its unit.
 */

package com.bridgelabz.quantitymeasurement.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record QuantityInputDTO(

        @NotNull @Valid
        QuantityPayload thisQuantityDTO,

        @Valid
        QuantityPayload thatQuantityDTO,

        String targetUnit
) {

    public record QuantityPayload(
            @NotNull Double value,
            @NotBlank String unit,
            @NotBlank String measurementType
    ) {

        public QuantityDTO toDTO() {

            // Convert the HTTP input fields into the DTO used by the measurement service.
            String category = measurementType.trim().toUpperCase();

            // Accept names from the UC17 reference:
            // LengthUnit, WeightUnit, VolumeUnit, TemperatureUnit.
            if (category.endsWith("UNIT")) {
                category = category.substring(
                        0, category.length() - 4);
            }

            return new QuantityDTO(
                    value, category, unit);
        }
    }
}
