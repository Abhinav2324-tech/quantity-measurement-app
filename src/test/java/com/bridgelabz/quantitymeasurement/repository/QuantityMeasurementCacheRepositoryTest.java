/*
 * Checks the local file-backed cache in the test working copy.
 */
package com.bridgelabz.quantitymeasurement.repository;

import com.bridgelabz.quantitymeasurement.controller.*;
import com.bridgelabz.quantitymeasurement.dto.*;
import com.bridgelabz.quantitymeasurement.entity.*;
import com.bridgelabz.quantitymeasurement.exception.*;
import com.bridgelabz.quantitymeasurement.model.*;
import com.bridgelabz.quantitymeasurement.repository.*;
import com.bridgelabz.quantitymeasurement.service.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class QuantityMeasurementCacheRepositoryTest {

    private static final QuantityDTO FOOT = new QuantityDTO(1, "LENGTH", "FEET");
    private static final QuantityDTO INCHES = new QuantityDTO(12, "LENGTH", "INCHES");

    @Test
    void usesASharedCache() {
        // Lookups reuse the cache which owns the in-memory history.
        assertSame(QuantityMeasurementCacheRepository.getInstance(), QuantityMeasurementCacheRepository.getInstance());
    }

    @Test
    void appendsNewMeasurements() {
        // Measure the change independently of history left by previous operations.
        var cache = QuantityMeasurementCacheRepository.getInstance();
        int before = cache.getAllMeasurements().size();
        cache.save(QuantityMeasurementEntity.divisionResult(FOOT, INCHES, 1));
        assertEquals(before + 1, cache.getAllMeasurements().size());
    }

    @Test
    void returnsAnIndependentSnapshot() {
        // Changing a returned list must not remove the cached measurements.
        var cache = QuantityMeasurementCacheRepository.getInstance();
        cache.save(QuantityMeasurementEntity.comparisonResult(FOOT, INCHES, true));
        var copy = cache.getAllMeasurements();
        int size = copy.size();
        copy.clear();
        assertEquals(size, cache.getAllMeasurements().size());
    }

    @Test
    void persistsHistoryToDisk() {
        // A saved operation writes the serialized history within the test worktree.
        var cache = QuantityMeasurementCacheRepository.getInstance();
        cache.save(QuantityMeasurementEntity.comparisonResult(FOOT, INCHES, true));
        assertTrue(java.nio.file.Files.isRegularFile(java.nio.file.Path.of("quantity-measurement-history.ser")));
    }

    @Test
    void keepsMeasurementErrorDetails() {
        // Check that error records enter the history like successful ones.
        var cache = QuantityMeasurementCacheRepository.getInstance();
        var failure = QuantityMeasurementEntity.error("CONVERT", FOOT, null, "Unsupported unit");
        cache.save(failure);
        var entries = cache.getAllMeasurements();
        assertEquals("Unsupported unit", entries.get(entries.size() - 1).getErrorMessage());
    }
}
