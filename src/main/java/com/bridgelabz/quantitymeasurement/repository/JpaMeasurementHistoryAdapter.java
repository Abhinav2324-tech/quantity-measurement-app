/*
 * Converts measurement history records between the service representation
 * and the JPA repository.
 */

package com.bridgelabz.quantitymeasurement.repository;

import com.bridgelabz.quantitymeasurement.entity.QuantityJpaEntity;
import com.bridgelabz.quantitymeasurement.entity.QuantityMeasurementEntity;

import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class JpaMeasurementHistoryAdapter
        implements IQuantityMeasurementRepository {

    private final QuantityMeasurementRepository repository;

    public JpaMeasurementHistoryAdapter(
            QuantityMeasurementRepository repository) {
        // Store the values needed by the JPA measurement history adapter.
        this.repository = repository;
    }

    @Override
    public void save(QuantityMeasurementEntity entity) {
        // Persist the record so later requests can read the change.
        repository.save(QuantityJpaEntity.from(entity));
    }

    @Override
    public List<QuantityMeasurementEntity> getAllMeasurements() {
        // Collect the processed values into the list returned by this operation.
        return repository.findAll()
                .stream()
                .map(QuantityJpaEntity::toDomainEntity)
                .toList();
    }

    @Override
    public List<QuantityMeasurementEntity>
    getMeasurementsByOperation(String operation) {
        // Collect the processed values into the list returned by this operation.
        return repository.findByOperation(operation.toUpperCase())
                .stream()
                .map(QuantityJpaEntity::toDomainEntity)
                .toList();
    }

    @Override
    public List<QuantityMeasurementEntity>
    getMeasurementsByType(String type) {
        // Collect the processed values into the list returned by this operation.
        return repository.findByFirstMeasurementType(
                        type.toUpperCase())
                .stream()
                .map(QuantityJpaEntity::toDomainEntity)
                .toList();
    }

    @Override
    public long getTotalCount() {
        return repository.count();
    }

    @Override
    public void deleteAll() {
        repository.deleteAll();
    }
}
