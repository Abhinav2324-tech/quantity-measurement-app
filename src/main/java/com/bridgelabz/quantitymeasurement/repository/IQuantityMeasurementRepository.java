
package com.bridgelabz.quantitymeasurement.repository;

import com.bridgelabz.quantitymeasurement.entity.QuantityMeasurementEntity;

import java.util.List;

/**
 * UC15: Data access contract for measurement history.
 */
public interface IQuantityMeasurementRepository {

    // This signature is part of the contract implemented by the application layer.
    void save(QuantityMeasurementEntity entity);

    List<QuantityMeasurementEntity> getAllMeasurements();
}
