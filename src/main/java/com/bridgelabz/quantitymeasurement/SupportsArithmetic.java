
package com.bridgelabz.quantitymeasurement;

/**
 * UC14: Functional interface for checking arithmetic support.
 */
@FunctionalInterface
public interface SupportsArithmetic {

    // This signature is part of the contract implemented by the application layer.
    boolean isSupported();
}
