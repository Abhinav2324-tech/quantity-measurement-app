package com.bridgelabz.quantitymeasurement;

/**
 * UC 1 — Checks equality between two measurements in feet.
 */
public class QuantityMeasurementApp {

    public static final class Feet {

        private final double value;

        public Feet(double value) {
            // Store the values needed by the feet.
            this.value = value;
        }

        @Override
        public boolean equals(Object obj) {
            // Compare this object with the supplied value using the class's equality rules.
            if (this == obj) {
                return true;
            }

            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }

            Feet other = (Feet) obj;
            return Double.compare(value, other.value) == 0;
        }

        @Override
        public int hashCode() {
            // Derive the hash using the fields that represent this value.
            return Double.hashCode(value);
        }
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        Feet first = new Feet(1.0);
        Feet second = new Feet(1.0);

        boolean equal = first.equals(second);
        System.out.println(equal ? "Equal (true)" : "Not equal (false)");
    }
}