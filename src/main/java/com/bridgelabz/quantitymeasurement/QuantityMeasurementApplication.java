
package com.bridgelabz.quantitymeasurement;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * UC17: Spring Boot application entry point.
 */
@SpringBootApplication
public class QuantityMeasurementApplication {

    public static void main(String[] args) {
        // Pass startup arguments to Spring Boot to create the application context.
        SpringApplication.run(
                QuantityMeasurementApplication.class,
                args);
    }
}
