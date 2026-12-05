/*
 * Checks isolated H2 history and database integration.
 */
package com.bridgelabz.quantitymeasurement.repository;

import com.bridgelabz.quantitymeasurement.controller.QuantityMeasurementController;
import com.bridgelabz.quantitymeasurement.dto.QuantityDTO;
import com.bridgelabz.quantitymeasurement.entity.QuantityMeasurementEntity;
import com.bridgelabz.quantitymeasurement.repository.QuantityMeasurementDatabaseRepository;
import com.bridgelabz.quantitymeasurement.service.QuantityMeasurementServiceImpl;
import com.bridgelabz.quantitymeasurement.util.ConnectionPool;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.UUID;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class QuantityMeasurementDatabaseRepositoryTest {

    @Nested

    class ExistingQuantityMeasurementDatabaseRepositoryTest {

        private ConnectionPool pool;
        private QuantityMeasurementDatabaseRepository repository;

        @BeforeEach
        void setUp() {
            // Prepare an independent fixture for the checks in this class.
            String databaseName =
                    "uc16_" + UUID.randomUUID().toString()
                            .replace("-", "");

            String url = "jdbc:h2:mem:" + databaseName
                    + ";DB_CLOSE_DELAY=-1";

            pool = new ConnectionPool(
                    url, "sa", "", 3, 1, 10000);

            repository =
                    new QuantityMeasurementDatabaseRepository(pool);
        }

        @AfterEach
        void tearDown() {
            // Exercise tear down and check the expected outcome.
            repository.releaseResources();
        }

        private QuantityDTO length(double value, String unit) {
            // Exercise length and check the expected outcome.
            return new QuantityDTO(value, "LENGTH", unit);
        }

        private QuantityMeasurementEntity addition() {
            // Exercise addition and check the expected outcome.
            return QuantityMeasurementEntity.quantityResult(
                    "ADD",
                    length(1.0, "FEET"),
                    length(12.0, "INCHES"),
                    length(2.0, "FEET"));
        }

        private QuantityMeasurementEntity comparison() {
            // Exercise comparison and check the expected outcome.
            return QuantityMeasurementEntity.comparisonResult(
                    length(1.0, "FEET"),
                    length(12.0, "INCHES"),
                    true);
        }

        @Test
        void testSaveMeasurement() {
            // Exercise save measurement and check the expected outcome.
            repository.save(addition());

            assertEquals(1, repository.getTotalCount());
        }

        @Test
        void testRetrieveAllMeasurements() {
            // Exercise retrieve all measurements and check the expected outcome.
            repository.save(addition());
            // Persist the record so later requests can read the change.
            repository.save(comparison());

            assertEquals(2,
                    repository.getAllMeasurements().size());
        }

        @Test
        void testRetrieveAdditionResult() {
            // Exercise retrieve addition result and check the expected outcome.
            repository.save(addition());

            QuantityMeasurementEntity stored =
                    repository.getAllMeasurements().get(0);

            assertEquals("ADD", stored.getOperation());
            assertEquals(2.0,
                    stored.getResult().getValue());
            assertEquals("FEET",
                    stored.getResult().getUnitName());
        }

        @Test
        void testRetrieveComparisonResult() {
            // Exercise retrieve comparison result and check the expected outcome.
            repository.save(comparison());

            QuantityMeasurementEntity stored =
                    repository.getAllMeasurements().get(0);

            assertEquals(Boolean.TRUE,
                    stored.getComparisonResult());
        }

        @Test
        void testFilterByOperation() {
            // Exercise filter by operation and check the expected outcome.
            repository.save(addition());
            // Persist the record so later requests can read the change.
            repository.save(comparison());

            assertEquals(1,
                    repository.getMeasurementsByOperation("ADD").size());

            assertEquals(1,
                    repository.getMeasurementsByOperation("COMPARE").size());
        }

        @Test
        void testFilterByMeasurementType() {
            // Exercise filter by measurement type and check the expected outcome.
            repository.save(addition());

            assertEquals(1,
                    repository.getMeasurementsByType("LENGTH").size());

            assertEquals(0,
                    repository.getMeasurementsByType("WEIGHT").size());
        }

        @Test
        void testDeleteAllMeasurements() {
            // Exercise delete all measurements and check the expected outcome.
            repository.save(addition());
            // Persist the record so later requests can read the change.
            repository.save(comparison());

            repository.deleteAll();

            assertEquals(0, repository.getTotalCount());
            assertTrue(repository.getAllMeasurements().isEmpty());
        }

        @Test
        void testSaveErrorEntity() {
            // Exercise save error entity and check the expected outcome.
            QuantityMeasurementEntity error =
                    QuantityMeasurementEntity.error(
                            "DIVIDE",
                            length(10.0, "FEET"),
                            length(0.0, "FEET"),
                            "Cannot divide by zero");

            // Persist the record so later requests can read the change.
            repository.save(error);

            QuantityMeasurementEntity stored =
                    repository.getAllMeasurements().get(0);

            assertTrue(stored.hasError());
            assertEquals("Cannot divide by zero",
                    stored.getErrorMessage());
        }

        @Test
        void testSQLInjectionPrevention() {
            // Exercise SQL injection prevention and check the expected outcome.
            repository.save(addition());

            assertTrue(repository.getMeasurementsByOperation(
                    "ADD' OR '1'='1").isEmpty());

            assertEquals(1, repository.getTotalCount());
        }

        @Test
        void testNullEntityRejected() {
            // Exercise null entity rejected and check the expected outcome.
            assertThrows(IllegalArgumentException.class,
                    () -> repository.save(null));
        }

        @Test
        void testPoolStatisticsAvailable() {
            // Exercise pool statistics available and check the expected outcome.
            String statistics = repository.getPoolStatistics();

            assertNotNull(statistics);
            assertTrue(statistics.contains("Active:"));
        }

        @Test
        void testDatabaseTablesCreated() throws Exception {
            // Exercise database tables created and check the expected outcome.
            try (Connection connection = pool.getConnection();
                 Statement statement = connection.createStatement();
                 ResultSet result = statement.executeQuery(
                         "SELECT COUNT(*) FROM quantity_measurement_history")) {

                assertTrue(result.next());
                assertEquals(0, result.getLong(1));
            }
        }

        @Test
        void testHistoryEntryCreated() throws Exception {
            // Exercise history entry created and check the expected outcome.
            repository.save(addition());

            // Keep the database resources scoped to this operation so they close when it finishes.
            try (Connection connection = pool.getConnection();
                 Statement statement = connection.createStatement();
                 ResultSet result = statement.executeQuery(
                         "SELECT COUNT(*) FROM quantity_measurement_history")) {

                assertTrue(result.next());
                assertEquals(1, result.getLong(1));
            }
        }
    }

    @Nested

    class ExistingQuantityMeasurementIntegrationTest {

        private ConnectionPool pool;
        private QuantityMeasurementDatabaseRepository repository;
        private QuantityMeasurementController controller;

        @BeforeEach
        void setUp() {

            // Prepare an independent fixture for the checks in this class.
            String url = "jdbc:h2:mem:integration_"
                    + UUID.randomUUID().toString().replace("-", "")
                    + ";DB_CLOSE_DELAY=-1";

            pool = new ConnectionPool(
                    url, "sa", "", 3, 1, 10000);

            repository =
                    new QuantityMeasurementDatabaseRepository(pool);

            var service =
                    new QuantityMeasurementServiceImpl(repository);

            controller = new QuantityMeasurementController(service);
        }

        @AfterEach
        void tearDown() {
            // Exercise tear down and check the expected outcome.
            repository.releaseResources();
        }

        private QuantityDTO length(double value, String unit) {
            // Exercise length and check the expected outcome.
            return new QuantityDTO(value, "LENGTH", unit);
        }

        @Test
        void testEndToEndAdditionPersistence() {

            // Exercise end to end addition persistence and check the expected outcome.
            QuantityMeasurementEntity result =
                    controller.performAddition(
                            length(10.0, "FEET"),
                            length(12.0, "INCHES"),
                            "FEET");

            assertFalse(result.hasError());
            assertEquals(11.0, result.getResult().getValue());

            assertEquals(1, repository.getTotalCount());

            QuantityMeasurementEntity stored =
                    repository.getAllMeasurements().get(0);

            assertEquals(11.0,
                    stored.getResult().getValue());
        }

        @Test
        void testEndToEndConversionPersistence() {

            // Exercise end to end conversion persistence and check the expected outcome.
            QuantityMeasurementEntity result =
                    controller.performConversion(
                            length(2.0, "FEET"),
                            "INCHES");

            assertFalse(result.hasError());
            assertEquals(24.0,
                    result.getResult().getValue());

            assertEquals(1,
                    repository.getMeasurementsByOperation("CONVERT").size());
        }

        @Test
        void testDivisionByZeroPersistedAsError() {

            // Exercise division by zero persisted as error and check the expected outcome.
            QuantityMeasurementEntity result =
                    controller.performDivision(
                            length(10.0, "FEET"),
                            length(0.0, "FEET"));

            assertTrue(result.hasError());
            assertEquals(1, repository.getTotalCount());

            QuantityMeasurementEntity stored =
                    repository.getAllMeasurements().get(0);

            assertTrue(stored.hasError());
        }

        @Test
        void testMultipleOperationsPersisted() {

            // Exercise multiple operations persisted and check the expected outcome.
            controller.performComparison(
                    length(1.0, "FEET"),
                    length(12.0, "INCHES"));

            controller.performAddition(
                    length(1.0, "FEET"),
                    length(1.0, "FEET"),
                    "FEET");

            controller.performSubtraction(
                    length(10.0, "FEET"),
                    length(5.0, "FEET"),
                    "FEET");

            assertEquals(3, repository.getTotalCount());
            assertEquals(3,
                    repository.getAllMeasurements().size());
        }
    }
}
