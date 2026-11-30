
package com.bridgelabz.quantitymeasurement.exception;

/**
 * UC16: Exception for database persistence failures.
 */
public class DatabaseException extends RuntimeException {

    public DatabaseException(String message) {
        // Store the values needed by the database exception.
        super(message);
    }

    public DatabaseException(String message, Throwable cause) {
        // Store the values needed by the database exception.
        super(message, cause);
    }
}
