/*
 * Checks how request payloads are translated into typed quantity inputs.
 */
package com.bridgelabz.quantitymeasurement.dto;

import com.bridgelabz.quantitymeasurement.controller.*;
import com.bridgelabz.quantitymeasurement.dto.*;
import com.bridgelabz.quantitymeasurement.entity.*;
import com.bridgelabz.quantitymeasurement.exception.*;
import com.bridgelabz.quantitymeasurement.model.*;
import com.bridgelabz.quantitymeasurement.repository.*;
import com.bridgelabz.quantitymeasurement.service.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class QuantityInputDTOTest {

    private static final QuantityDTO FOOT = new QuantityDTO(1, "LENGTH", "FEET");
    private static final QuantityDTO INCHES = new QuantityDTO(12, "LENGTH", "INCHES");

    @Test
    void handlesNamedUnitCategory() {
        // Remove the enum-style suffix in the length category.
        assertEquals(FOOT, new QuantityInputDTO.QuantityPayload(1.0, "feet", "LengthUnit").toDTO());
    }

    @Test
    void trimsCategoryBeforeTranslation() {
        // Trim the incoming category before removing its suffix.
        assertEquals("WEIGHT", new QuantityInputDTO.QuantityPayload(1.0, "GRAM", " weightunit ").toDTO().getMeasurementType());
    }

    @Test
    void preservesCanonicalCategory() {
        // An already normalized category does not need a suffix.
        assertEquals("VOLUME", new QuantityInputDTO.QuantityPayload(2.0, "LITRE", "VOLUME").toDTO().getMeasurementType());
    }

    @Test
    void storesTargetUnit() {
        // The requested output unit is available to the controller.
        assertEquals("INCHES", new QuantityInputDTO(new QuantityInputDTO.QuantityPayload(1.0, "FEET", "LENGTH"), null, "INCHES").targetUnit());
    }

    @Test
    void rejectsInvalidValueDuringConversion() {
        // Domain conversion still validates non-finite values.
        assertThrows(IllegalArgumentException.class, () -> new QuantityInputDTO.QuantityPayload(Double.NaN, "feet", "LENGTH").toDTO());
    }
}
