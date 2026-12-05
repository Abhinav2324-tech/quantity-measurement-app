/*
 * Checks the Spring context and end-to-end REST and persistence behavior.
 */
package com.bridgelabz.quantitymeasurement;

import com.bridgelabz.quantitymeasurement.repository.QuantityMeasurementRepository;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

class QuantityMeasurementApplicationTest {

    @Nested
    @SpringBootTest
    @AutoConfigureMockMvc
    class ExistingQuantityMeasurementApplicationTests {

        @Autowired
        private MockMvc mockMvc;

        @Autowired
        private QuantityMeasurementRepository repository;

        private static final String ADD_REQUEST = """
                {
                  "thisQuantityDTO": {
                    "value": 1.0,
                    "unit": "FEET",
                    "measurementType": "LengthUnit"
                  },
                  "thatQuantityDTO": {
                    "value": 12.0,
                    "unit": "INCHES",
                    "measurementType": "LengthUnit"
                  }
                }
                """;

        @Test
        void returnsBadRequestForEmptyConversion() throws Exception {
            // Verify the application validates missing required inputs on the conversion route.
            mockMvc.perform(post("/api/v1/quantities/convert")
                    .contentType(MediaType.APPLICATION_JSON).content("{}"))
                    .andExpect(status().isBadRequest());
        }

        @Test
        void testSpringBootContextLoads() {
            // Exercise spring boot context loads and check the expected outcome.
            assertNotNull(repository);
        }

        @Test
        void testEndToEndAdditionAndPersistence() throws Exception {

            // Exercise end to end addition and persistence and check the expected outcome.
            long before = repository.count();

            mockMvc.perform(post("/api/v1/quantities/add")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(ADD_REQUEST))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.result.value")
                            .value(2.0));

            assertEquals(before + 1, repository.count());
        }

        @Test
        void testInvalidRequest() throws Exception {

            // Exercise invalid request and check the expected outcome.
            mockMvc.perform(post("/api/v1/quantities/add")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content("{}"))
                    .andExpect(status().isBadRequest());
        }

        @Test
        void testHistoryEndpoint() throws Exception {

            // Exercise history endpoint and check the expected outcome.
            mockMvc.perform(get(
                            "/api/v1/quantities/history/operation/ADD"))
                    .andExpect(status().isOk());
        }
    }
}
