/*
 * Checks property defaults, overrides, and numeric parsing.
 */
package com.bridgelabz.quantitymeasurement.util;

import com.bridgelabz.quantitymeasurement.controller.*;
import com.bridgelabz.quantitymeasurement.dto.*;
import com.bridgelabz.quantitymeasurement.entity.*;
import com.bridgelabz.quantitymeasurement.exception.*;
import com.bridgelabz.quantitymeasurement.model.*;
import com.bridgelabz.quantitymeasurement.repository.*;
import com.bridgelabz.quantitymeasurement.service.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ApplicationConfigTest {

    private static final String KEY = "test.quantity.override";

    private final ApplicationConfig config = new ApplicationConfig();

    private static void withProperty(String value, Runnable assertion) {
        // Restore JVM configuration after testing an override.
        String previous = System.getProperty(KEY);
        try {
            System.setProperty(KEY, value);
            assertion.run();
        } finally {
            if (previous == null) {
                System.clearProperty(KEY);
            } else {
                System.setProperty(KEY, previous);
            }
        }
    }

    @Test
    void usesDefaultForUnknownKey() {
        // An absent property returns the supplied fallback.
        assertEquals("fallback", config.get("test.quantity.unknown", "fallback"));
    }

    @Test
    void usesDefaultIntegerWhenUnknown() {
        // An absent numeric property uses the caller-provided value.
        assertEquals(8, config.getInt("test.quantity.unknown", 8));
    }

    @Test
    void usesSystemOverrideBeforeFallback() {
        // A JVM property has priority over the fallback.
        withProperty("42", () -> assertEquals("42", config.get(KEY, "fallback")));
    }

    @Test
    void parsesAnIntegerOverride() {
        // Convert the system override from text to its numeric value.
        withProperty("42", () -> assertEquals(42, config.getInt(KEY, 0)));
    }

    @Test
    void rejectsInvalidNumericOverrides() {
        // Report textual input supplied as an integer property.
        withProperty("invalid", () -> assertThrows(NumberFormatException.class, () -> config.getInt(KEY, 0)));
    }
}
