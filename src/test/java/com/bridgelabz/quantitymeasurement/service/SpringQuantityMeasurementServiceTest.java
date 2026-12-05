/*
 * Checks Spring service responses for each supported measurement operation.
 */
package com.bridgelabz.quantitymeasurement.service;

import com.bridgelabz.quantitymeasurement.controller.*;
import com.bridgelabz.quantitymeasurement.dto.*;
import com.bridgelabz.quantitymeasurement.entity.*;
import com.bridgelabz.quantitymeasurement.exception.*;
import com.bridgelabz.quantitymeasurement.model.*;
import com.bridgelabz.quantitymeasurement.repository.*;
import com.bridgelabz.quantitymeasurement.service.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class SpringQuantityMeasurementServiceTest {

    private static final QuantityDTO FOOT = new QuantityDTO(1, "LENGTH", "FEET");
    private static final QuantityDTO INCHES = new QuantityDTO(12, "LENGTH", "INCHES");

    private final QuantityMeasurementRepository store = mock(QuantityMeasurementRepository.class);

    private final JpaMeasurementHistoryAdapter adapter = new JpaMeasurementHistoryAdapter(store);

    private final SpringQuantityMeasurementService service = new SpringQuantityMeasurementService(adapter);

    @Test
    void comparesEquivalentLengths() {
        // Compare amounts expressed in different units.
        assertTrue(service.compare(FOOT, INCHES).comparisonResult());
    }

    @Test
    void convertsToTheRequestedUnit() {
        // Check the returned amount and its destination unit.
        assertEquals(INCHES, service.convert(FOOT, "INCHES").result());
    }

    @Test
    void addsUsingTheRequestedUnit() {
        // Normalize one foot and twelve inches before adding.
        assertEquals(new QuantityDTO(2, "LENGTH", "FEET"), service.add(FOOT, INCHES, "FEET").result());
    }

    @Test
    void subtractsEquivalentAmounts() {
        // Equal measurements subtract to zero.
        assertEquals(0.0, service.subtract(FOOT, INCHES, "FEET").result().getValue());
    }

    @Test
    void dividesToARatio() {
        // Division returns a unitless ratio.
        assertEquals(1.0, service.divide(FOOT, INCHES).divisionResult());
    }
}
