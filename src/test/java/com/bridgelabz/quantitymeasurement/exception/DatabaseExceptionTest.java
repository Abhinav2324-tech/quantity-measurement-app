/*
 * Checks diagnostics carried by database failures.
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

class DatabaseExceptionTest {

    @Test
    void keepsMessageText() {
        // The message supplied by the validation layer remains available.
        assertEquals("Unsupported unit", new DatabaseException("Unsupported unit").getMessage());
    }

    @Test
    void keepsOriginalCause() {
        // Preserve the underlying failure for troubleshooting.
        var cause = new IllegalArgumentException("bad value");
        assertSame(cause, new DatabaseException("Quantity failed", cause).getCause());
    }

    @Test
    void startsWithoutAnImplicitCause() {
        // A standalone failure has no underlying exception.
        assertNull(new DatabaseException("Quantity failed").getCause());
    }

    @Test
    void includesTheDetailInStringForm() {
        // The diagnostic form retains the message for logs.
        assertTrue(new DatabaseException("missing value").toString().endsWith("missing value"));
    }

    @Test
    void canBeHandledAsRuntimeFailure() {
        // The exception reaches the caller through its unchecked contract.
        assertThrows(RuntimeException.class, () -> { throw new DatabaseException("conversion failed"); });
    }
}
