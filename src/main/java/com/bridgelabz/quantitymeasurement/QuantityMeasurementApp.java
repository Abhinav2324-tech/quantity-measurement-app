package com.bridgelabz.quantitymeasurement;

import com.bridgelabz.quantitymeasurement.controller.QuantityMeasurementController;
import com.bridgelabz.quantitymeasurement.dto.QuantityDTO;
import com.bridgelabz.quantitymeasurement.repository.IQuantityMeasurementRepository;
import com.bridgelabz.quantitymeasurement.repository.QuantityMeasurementCacheRepository;
import com.bridgelabz.quantitymeasurement.service.IQuantityMeasurementService;
import com.bridgelabz.quantitymeasurement.service.QuantityMeasurementServiceImpl;

import com.bridgelabz.quantitymeasurement.repository.QuantityMeasurementDatabaseRepository;
import com.bridgelabz.quantitymeasurement.util.ApplicationConfig;
import com.bridgelabz.quantitymeasurement.util.ConnectionPool;
import java.util.logging.Logger;

/**
 * UC 3 — Demonstrates same-unit and cross-unit length equality.
 */
public class QuantityMeasurementApp {
    private static final Logger LOGGER =
            Logger.getLogger(QuantityMeasurementApp.class.getName());
    public static boolean demonstrateLengthEquality(
            QuantityLength first, QuantityLength second) {
        return first.equals(second);
    }

    public static void demonstrateFeetEquality() {
        boolean equal = demonstrateLengthEquality(
                new QuantityLength(1.0, LengthUnit.FEET),
                new QuantityLength(1.0, LengthUnit.FEET));

        System.out.println("Feet to feet equal: " + equal);
    }

    public static void demonstrateInchesEquality() {
        boolean equal = demonstrateLengthEquality(
                new QuantityLength(1.0, LengthUnit.INCHES),
                new QuantityLength(1.0, LengthUnit.INCHES));

        System.out.println("Inches to inches equal: " + equal);
    }

    public static void demonstrateFeetInchesComparison() {
        boolean equal = demonstrateLengthEquality(
                new QuantityLength(1.0, LengthUnit.FEET),
                new QuantityLength(12.0, LengthUnit.INCHES));

        System.out.println("1 foot equals 12 inches: " + equal);
    }
    public static QuantityLength demonstrateLengthConversion(
            double value, LengthUnit source, LengthUnit target) {
        return new QuantityLength(value, source).convertTo(target);
    }

    public static QuantityLength demonstrateLengthConversion(
            QuantityLength length, LengthUnit target) {
        return length.convertTo(target);
    }
    public static QuantityLength demonstrateLengthAddition(
            QuantityLength first, QuantityLength second) {
        return QuantityLength.add(first, second);
    }
    public static QuantityLength demonstrateLengthAddition(
            QuantityLength first, QuantityLength second, LengthUnit targetUnit) {
        return QuantityLength.add(first, second, targetUnit);
    }


    /**
     * Demonstrates equality between two weights.
     */
    public static boolean demonstrateWeightEquality(
            QuantityWeight first,
            QuantityWeight second) {

        return first.equals(second);
    }

    /**
     * Demonstrates weight conversion.
     */
    public static QuantityWeight demonstrateWeightConversion(
            QuantityWeight weight,
            WeightUnit targetUnit) {

        return weight.convertTo(targetUnit);
    }

    /**
     * Demonstrates weight addition.
     */
    public static QuantityWeight demonstrateWeightAddition(
            QuantityWeight first,
            QuantityWeight second,
            WeightUnit targetUnit) {

        return QuantityWeight.add(first, second, targetUnit);
    }


    /**
     * UC10: Generic equality demonstration.
     */
    public static <U extends IMeasurable> boolean demonstrateEquality(
            Quantity<U> first,
            Quantity<U> second) {

        return first.equals(second);
    }

    /**
     * UC10: Generic conversion demonstration.
     */
    public static <U extends IMeasurable> Quantity<U> demonstrateConversion(
            Quantity<U> quantity,
            U targetUnit) {

        return quantity.convertTo(targetUnit);
    }

    /**
     * UC10: Generic addition demonstration.
     */
    public static <U extends IMeasurable> Quantity<U> demonstrateAddition(
            Quantity<U> first,
            Quantity<U> second,
            U targetUnit) {

        return first.add(second, targetUnit);
    }


    /**
     * UC12: Demonstrates subtraction using
     * the first operand's unit.
     */
    public static <U extends IMeasurable> Quantity<U> demonstrateSubtraction(
            Quantity<U> first,
            Quantity<U> second) {

        return first.subtract(second);
    }

    /**
     * UC12: Demonstrates subtraction using
     * a specified target unit.
     */
    public static <U extends IMeasurable> Quantity<U> demonstrateSubtraction(
            Quantity<U> first,
            Quantity<U> second,
            U targetUnit) {

        return first.subtract(second, targetUnit);
    }

    /**
     * UC12: Demonstrates division of two quantities.
     */
    public static <U extends IMeasurable> double demonstrateDivision(
            Quantity<U> first,
            Quantity<U> second) {

        return first.divide(second);
    }

    /**
     * UC15: Demonstrates the N-Tier architecture.
     */

    /**
     * UC16: Demonstrates database persistence using N-Tier architecture.
     */
    private static void demonstrateNTierArchitecture() {

        // Create repository using the supplied values.
        try (IQuantityMeasurementRepository repository =
                     createRepository()) {

            // Service Layer - constructor injection
            IQuantityMeasurementService service =
                    new QuantityMeasurementServiceImpl(repository);

            // Controller Layer - constructor injection
            QuantityMeasurementController controller =
                    new QuantityMeasurementController(service);

            // DTO input objects
            QuantityDTO tenFeet =
                    new QuantityDTO(10.0, "LENGTH", "FEET");

            QuantityDTO sixInches =
                    new QuantityDTO(6.0, "LENGTH", "INCHES");

            QuantityDTO zeroCelsius =
                    new QuantityDTO(0.0, "TEMPERATURE", "CELSIUS");

            QuantityDTO thirtyTwoFahrenheit =
                    new QuantityDTO(32.0, "TEMPERATURE", "FAHRENHEIT");

            LOGGER.info("=== UC16 JDBC Demonstration ===");

            // Equality
            LOGGER.info(controller.performComparison(
                    zeroCelsius, thirtyTwoFahrenheit).toString());

            // Conversion
            LOGGER.info(controller.performConversion(
                    tenFeet, "INCHES").toString());

            // Addition
            LOGGER.info(controller.performAddition(
                    tenFeet, sixInches, "FEET").toString());

            // Subtraction
            LOGGER.info(controller.performSubtraction(
                    tenFeet, sixInches, "INCHES").toString());

            // Division
            LOGGER.info(controller.performDivision(
                    tenFeet,
                    new QuantityDTO(2.0, "LENGTH", "FEET")).toString());

            // Unsupported temperature arithmetic
            LOGGER.info(controller.performAddition(
                    zeroCelsius,
                    thirtyTwoFahrenheit,
                    "CELSIUS").toString());

            // Database statistics
            LOGGER.info("Total stored operations: "
                    + repository.getTotalCount());

            LOGGER.info("Length measurements: "
                    + repository.getMeasurementsByType("LENGTH").size());

            LOGGER.info("Pool statistics: "
                    + repository.getPoolStatistics());
        }
    }


    /**
     * UC16: Selects cache or database storage.
     */
    private static IQuantityMeasurementRepository createRepository() {

        // Choose the history repository used by this run of the example.
        ApplicationConfig config = new ApplicationConfig();

        // Use the comparison result to select the matching case.
        if ("cache".equalsIgnoreCase(config.getRepositoryType())) {
            LOGGER.info("Using cache repository");

            return QuantityMeasurementCacheRepository.getInstance();
        }

        if ("database".equalsIgnoreCase(config.getRepositoryType())) {
            LOGGER.info("Using JDBC database repository");

            ConnectionPool pool = new ConnectionPool(config);

            try {
                return new QuantityMeasurementDatabaseRepository(pool);
            } catch (RuntimeException exception) {
                pool.close();
                throw exception;
            }
        }

        throw new IllegalArgumentException(
                "Unknown repository type: " + config.getRepositoryType());
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        demonstrateFeetEquality();
        demonstrateInchesEquality();
        demonstrateFeetInchesComparison();

        System.out.println("1 yard equals 3 feet: " + demonstrateLengthEquality(
                new QuantityLength(1.0, LengthUnit.YARDS),
                new QuantityLength(3.0, LengthUnit.FEET)));

        System.out.println("1 centimeter equals 0.393701 inches: " + demonstrateLengthEquality(
                new QuantityLength(1.0, LengthUnit.CENTIMETERS),
                new QuantityLength(0.393701, LengthUnit.INCHES)));

        System.out.println("1 foot in inches: "
                + demonstrateLengthConversion(1.0, LengthUnit.FEET, LengthUnit.INCHES));

        QuantityLength yards = new QuantityLength(3.0, LengthUnit.YARDS);
        System.out.println("3 yards in feet: "
                + demonstrateLengthConversion(yards, LengthUnit.FEET));
        QuantityLength oneFoot = new QuantityLength(1.0, LengthUnit.FEET);
        QuantityLength twelveInches = new QuantityLength(12.0, LengthUnit.INCHES);

        System.out.println("1 foot + 12 inches = "
                + demonstrateLengthAddition(oneFoot, twelveInches));

        System.out.println("12 inches + 1 foot = "
                + demonstrateLengthAddition(twelveInches, oneFoot));
        System.out.println("1 foot + 12 inches in inches = "
                + demonstrateLengthAddition(oneFoot, twelveInches, LengthUnit.INCHES));

        System.out.println("1 foot + 12 inches in yards = "
                + demonstrateLengthAddition(oneFoot, twelveInches, LengthUnit.YARDS));


// UC9: Weight measurement demonstrations

        QuantityWeight oneKilogram =
                new QuantityWeight(1.0, WeightUnit.KILOGRAM);

        QuantityWeight thousandGrams =
                new QuantityWeight(1000.0, WeightUnit.GRAM);

        System.out.println("1 kg equals 1000 g: "
                + demonstrateWeightEquality(
                oneKilogram, thousandGrams));

        System.out.println("1 kg converted to grams: "
                + demonstrateWeightConversion(
                oneKilogram, WeightUnit.GRAM));

        System.out.println("1 kg + 500 g = "
                + demonstrateWeightAddition(
                oneKilogram,
                new QuantityWeight(500.0, WeightUnit.GRAM),
                WeightUnit.KILOGRAM));

        System.out.println("1 kg + 500 g in grams = "
                + demonstrateWeightAddition(
                oneKilogram,
                new QuantityWeight(500.0, WeightUnit.GRAM),
                WeightUnit.GRAM));

// UC10: Generic Quantity demonstrations

        Quantity<LengthUnit> length1 =
                new Quantity<>(1.0, LengthUnit.FEET);

        Quantity<LengthUnit> length2 =
                new Quantity<>(12.0, LengthUnit.INCHES);

        System.out.println("Generic Length Equality: "
                + demonstrateEquality(length1, length2));

        System.out.println("Generic Length Addition: "
                + demonstrateAddition(
                length1, length2, LengthUnit.INCHES));

        Quantity<WeightUnit> weight1 =
                new Quantity<>(1.0, WeightUnit.KILOGRAM);

        Quantity<WeightUnit> weight2 =
                new Quantity<>(500.0, WeightUnit.GRAM);

        System.out.println("Generic Weight Addition: "
                + demonstrateAddition(
                weight1, weight2, WeightUnit.KILOGRAM));

        System.out.println("Generic Weight Conversion: "
                + demonstrateConversion(
                weight1, WeightUnit.GRAM));

// UC11: Volume Measurement Demonstration

        Quantity<VolumeUnit> oneLitre =
                new Quantity<>(1.0, VolumeUnit.LITRE);

        Quantity<VolumeUnit> thousandMillilitres =
                new Quantity<>(1000.0, VolumeUnit.MILLILITRE);

        Quantity<VolumeUnit> oneGallon =
                new Quantity<>(1.0, VolumeUnit.GALLON);

// Equality
        System.out.println("1 litre equals 1000 millilitres: "
                + demonstrateEquality(oneLitre, thousandMillilitres));

// Conversion
        System.out.println("1 litre in millilitres: "
                + demonstrateConversion(oneLitre, VolumeUnit.MILLILITRE));

        System.out.println("1 gallon in litres: "
                + demonstrateConversion(oneGallon, VolumeUnit.LITRE));

// Addition using first operand's unit
        System.out.println("1 litre + 1000 millilitres: "
                + oneLitre.add(thousandMillilitres));

// Addition with explicit target unit
        System.out.println("1 litre + 1 gallon in millilitres: "
                + demonstrateAddition(
                oneLitre, oneGallon, VolumeUnit.MILLILITRE));


// UC12: Subtraction and Division Demonstrations

        Quantity<LengthUnit> tenFeet =
                new Quantity<>(10.0, LengthUnit.FEET);

        Quantity<LengthUnit> sixInches =
                new Quantity<>(6.0, LengthUnit.INCHES);

// Subtraction using first operand's unit
        System.out.println("10 feet - 6 inches = "
                + demonstrateSubtraction(tenFeet, sixInches));

// Subtraction with explicit target unit
        System.out.println("10 feet - 6 inches in inches = "
                + demonstrateSubtraction(
                tenFeet, sixInches, LengthUnit.INCHES));

// Weight subtraction
        System.out.println("10 kg - 5000 g = "
                + demonstrateSubtraction(
                new Quantity<>(10.0, WeightUnit.KILOGRAM),
                new Quantity<>(5000.0, WeightUnit.GRAM)));

// Volume subtraction
        System.out.println("5 L - 500 mL = "
                + demonstrateSubtraction(
                new Quantity<>(5.0, VolumeUnit.LITRE),
                new Quantity<>(500.0, VolumeUnit.MILLILITRE)));

// Division using different length units
        System.out.println("24 inches / 2 feet = "
                + demonstrateDivision(
                new Quantity<>(24.0, LengthUnit.INCHES),
                new Quantity<>(2.0, LengthUnit.FEET)));

// Weight division
        System.out.println("2000 grams / 1 kilogram = "
                + demonstrateDivision(
                new Quantity<>(2000.0, WeightUnit.GRAM),
                new Quantity<>(1.0, WeightUnit.KILOGRAM)));

// UC14: Temperature Measurement Demonstration

        Quantity<TemperatureUnit> zeroCelsius =
                new Quantity<>(0.0, TemperatureUnit.CELSIUS);

        Quantity<TemperatureUnit> thirtyTwoFahrenheit =
                new Quantity<>(32.0, TemperatureUnit.FAHRENHEIT);

        Quantity<TemperatureUnit> kelvin =
                new Quantity<>(273.15, TemperatureUnit.KELVIN);

// Equality
        System.out.println("0 C equals 32 F: "
                + zeroCelsius.equals(thirtyTwoFahrenheit));

        System.out.println("0 C equals 273.15 K: "
                + zeroCelsius.equals(kelvin));

// Conversion
        System.out.println("100 C in Fahrenheit: "
                + new Quantity<>(100.0, TemperatureUnit.CELSIUS)
                .convertTo(TemperatureUnit.FAHRENHEIT));

        System.out.println("32 F in Celsius: "
                + thirtyTwoFahrenheit.convertTo(TemperatureUnit.CELSIUS));

        System.out.println("0 C in Kelvin: "
                + zeroCelsius.convertTo(TemperatureUnit.KELVIN));

// Unsupported arithmetic
        try {
            new Quantity<>(100.0, TemperatureUnit.CELSIUS)
                    .add(new Quantity<>(50.0, TemperatureUnit.CELSIUS));
        } catch (UnsupportedOperationException e) {
            System.out.println("Temperature addition: " + e.getMessage());
        }

        try {
            new Quantity<>(100.0, TemperatureUnit.CELSIUS)
                    .subtract(new Quantity<>(50.0, TemperatureUnit.CELSIUS));
        } catch (UnsupportedOperationException e) {
            System.out.println("Temperature subtraction: " + e.getMessage());
        }

        try {
            new Quantity<>(100.0, TemperatureUnit.CELSIUS)
                    .divide(new Quantity<>(50.0, TemperatureUnit.CELSIUS));
        } catch (UnsupportedOperationException e) {
            System.out.println("Temperature division: " + e.getMessage());
        }
        // UC15: Execute N-Tier demonstration
        demonstrateNTierArchitecture();
    }
    }
