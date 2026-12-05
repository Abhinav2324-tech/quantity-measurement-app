/*
 * Checks the statuses and details produced for handled REST failures.
 */
package com.bridgelabz.quantitymeasurement.exception;

import com.bridgelabz.quantitymeasurement.controller.*;
import com.bridgelabz.quantitymeasurement.dto.*;
import com.bridgelabz.quantitymeasurement.entity.*;
import com.bridgelabz.quantitymeasurement.exception.*;
import com.bridgelabz.quantitymeasurement.model.*;
import com.bridgelabz.quantitymeasurement.repository.*;
import com.bridgelabz.quantitymeasurement.service.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GlobalExceptionHandlerTest {

    private final GlobalExceptionHandler handler = new GlobalExceptionHandler();

    private final org.springframework.mock.web.MockHttpServletRequest request = new org.springframework.mock.web.MockHttpServletRequest("POST", "/quantities");

    @Test
    void returnsBadRequestForAnInvalidQuantity() {
        // Translate quantity validation failures to HTTP 400.
        assertEquals(400, handler.handleQuantityError(new IllegalArgumentException("Bad unit"), request).getStatusCode().value());
    }

    @Test
    void returnsTheQuantityErrorMessage() {
        // Expose a validation message the caller can act on.
        assertEquals("Bad unit", handler.handleQuantityError(new IllegalArgumentException("Bad unit"), request).getBody().get("message"));
    }

    @Test
    void includesTheRequestPath() {
        // Report which API path received the invalid input.
        assertEquals("/quantities", handler.handleQuantityError(new IllegalArgumentException("Bad unit"), request).getBody().get("path"));
    }

    @Test
    void reportsUnexpectedErrorsAsServerFailures() {
        // Use HTTP 500 for a failure outside validation.
        assertEquals(500, handler.handleUnexpectedError(new Exception("internal"), request).getStatusCode().value());
    }

    @Test
    void usesThePublicMessageForUnexpectedExceptions() {
        // Return the common diagnostic for an unexpected exception.
        assertEquals("An unexpected server error occurred", handler.handleUnexpectedError(new Exception("internal"), request).getBody().get("message"));
    }
}
