/*
 * Checks that the console controller delegates each unit operation correctly.
 */
package com.bridgelabz.quantitymeasurement.controller;

import com.bridgelabz.quantitymeasurement.controller.*;
import com.bridgelabz.quantitymeasurement.dto.*;
import com.bridgelabz.quantitymeasurement.entity.*;
import com.bridgelabz.quantitymeasurement.exception.*;
import com.bridgelabz.quantitymeasurement.model.*;
import com.bridgelabz.quantitymeasurement.repository.*;
import com.bridgelabz.quantitymeasurement.service.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class QuantityMeasurementControllerTest {

    private static final QuantityDTO FOOT = new QuantityDTO(1, "LENGTH", "FEET");
    private static final QuantityDTO INCHES = new QuantityDTO(12, "LENGTH", "INCHES");

    private final java.util.List<QuantityMeasurementEntity> records = new java.util.ArrayList<>();

    private final IQuantityMeasurementRepository repository = new IQuantityMeasurementRepository() {
        @Override
        public void save(QuantityMeasurementEntity entity) {
            // Keep saved history isolated to this test instance.
            records.add(entity);
        }

        @Override
        public java.util.List<QuantityMeasurementEntity> getAllMeasurements() {
            // Return a snapshot so callers cannot change the stored history.
            return java.util.List.copyOf(records);
        }
    };

    private final QuantityMeasurementController controller = new QuantityMeasurementController(new QuantityMeasurementServiceImpl(repository));

    @Test
    void comparesEquivalentLengths() {
        // Compare amounts expressed in different units.
        assertTrue(controller.performComparison(FOOT, INCHES).getComparisonResult());
    }

    @Test
    void convertsToTheRequestedUnit() {
        // Check the returned amount and its destination unit.
        assertEquals(INCHES, controller.performConversion(FOOT, "INCHES").getResult());
    }

    @Test
    void addsUsingTheRequestedUnit() {
        // Normalize one foot and twelve inches before adding.
        assertEquals(new QuantityDTO(2, "LENGTH", "FEET"), controller.performAddition(FOOT, INCHES, "FEET").getResult());
    }

    @Test
    void subtractsEquivalentAmounts() {
        // Equal measurements subtract to zero.
        assertEquals(0.0, controller.performSubtraction(FOOT, INCHES, "FEET").getResult().getValue());
    }

    @Test
    void dividesToARatio() {
        // Division returns a unitless ratio.
        assertEquals(1.0, controller.performDivision(FOOT, INCHES).getDivisionResult());
    }
}
