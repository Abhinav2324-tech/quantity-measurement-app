/*
 * Checks borrowing, querying, returning, and closing isolated H2 connections.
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

class ConnectionPoolTest {

    @Test
    void opensAValidConnection() throws Exception {
        // Borrow a connection and validate its session.
        try (var pool = new ConnectionPool("jdbc:h2:mem:pool_" + java.util.UUID.randomUUID(), "sa", "", 2, 0, 1000); var connection = pool.getConnection()) {
            assertTrue(connection.isValid(1));
        }
    }

    @Test
    void executesAQuery() throws Exception {
        // Run a simple SQL expression on a pooled connection.
        try (var pool = new ConnectionPool("jdbc:h2:mem:pool_" + java.util.UUID.randomUUID(), "sa", "", 2, 0, 1000); var connection = pool.getConnection(); var query = connection.createStatement(); var rows = query.executeQuery("select 42")) {
            assertTrue(rows.next());
            assertEquals(42, rows.getInt(1));
        }
    }

    @Test
    void tracksBorrowedConnections() throws Exception {
        // Inspect active connections while a connection is held.
        try (var pool = new ConnectionPool("jdbc:h2:mem:pool_" + java.util.UUID.randomUUID(), "sa", "", 2, 0, 1000); var connection = pool.getConnection()) {
            assertTrue(pool.getStatistics().contains("Active: 1"));
        }
    }

    @Test
    void canBorrowAfterAReturn() throws Exception {
        // Close one session before borrowing another.
        try (var pool = new ConnectionPool("jdbc:h2:mem:pool_" + java.util.UUID.randomUUID(), "sa", "", 2, 0, 1000)) {
            pool.getConnection().close();
            try (var connection = pool.getConnection()) {
                assertTrue(connection.isValid(1));
            }
        }
    }

    @Test
    void refusesNewConnectionsAfterClose() throws Exception {
        // A closed pool rejects further borrowing.
        var pool = new ConnectionPool("jdbc:h2:mem:pool_" + java.util.UUID.randomUUID(), "sa", "", 2, 0, 1000);
        pool.close();
        assertThrows(java.sql.SQLException.class, pool::getConnection);
    }
}
