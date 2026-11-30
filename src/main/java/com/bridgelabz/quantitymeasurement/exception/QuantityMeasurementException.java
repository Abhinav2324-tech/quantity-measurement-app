
package com.bridgelabz.quantitymeasurement.exception;

/**
 * UC15: Custom unchecked exception for measurement operations.
 */
public class QuantityMeasurementException extends RuntimeException {

    public QuantityMeasurementException(String message) {
        // Store the values needed by the quantity measurement exception.
        super(message);
    }

    public QuantityMeasurementException(
            String message,
            Throwable cause) {

        // Store the values needed by the quantity measurement exception.
        super(message, cause);
    }
}
