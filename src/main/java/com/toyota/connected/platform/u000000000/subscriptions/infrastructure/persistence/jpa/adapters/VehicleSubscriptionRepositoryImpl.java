package com.toyota.connected.platform.u000000000.subscriptions.infrastructure.persistence.jpa.adapters;

import com.toyota.connected.platform.u000000000.subscriptions.domain.model.aggregates.VehicleSubscription;
import com.toyota.connected.platform.u000000000.subscriptions.domain.repositories.VehicleSubscriptionRepository;
import com.toyota.connected.platform.u000000000.subscriptions.infrastructure.persistence.jpa.assemblers.VehicleSubscriptionPersistenceAssembler;
import com.toyota.connected.platform.u000000000.subscriptions.infrastructure.persistence.jpa.entities.VehicleSubscriptionPersistenceEntity;
import com.toyota.connected.platform.u000000000.subscriptions.infrastructure.persistence.jpa.repositories.VehicleSubscriptionPersistenceRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repository adapter that hides JPA persistence details from the subscription domain.
 *
 * @author Sebastian
 */
@Repository
public class VehicleSubscriptionRepositoryImpl implements VehicleSubscriptionRepository {
    private final VehicleSubscriptionPersistenceRepository persistenceRepository;

    /**
     * Creates the repository adapter.
     *
     * @param persistenceRepository Spring Data persistence repository
     */
    public VehicleSubscriptionRepositoryImpl(VehicleSubscriptionPersistenceRepository persistenceRepository) {
        this.persistenceRepository = persistenceRepository;
    }

    /**
     * Saves a domain subscription using a JPA entity.
     *
     * @param subscription subscription aggregate
     * @return persisted aggregate
     */
    @Override
    public VehicleSubscription save(VehicleSubscription subscription) {
        var entity = subscription.getId() == null
                ? new VehicleSubscriptionPersistenceEntity()
                : persistenceRepository.findById(subscription.getId()).orElseGet(VehicleSubscriptionPersistenceEntity::new);
        var savedEntity = persistenceRepository.save(VehicleSubscriptionPersistenceAssembler.copyAggregateToEntity(subscription, entity));
        return VehicleSubscriptionPersistenceAssembler.toAggregateFromEntity(savedEntity);
    }

    /**
     * Finds a subscription by identifier.
     *
     * @param id subscription identifier
     * @return optional aggregate
     */
    @Override
    public Optional<VehicleSubscription> findById(Long id) {
        return persistenceRepository.findById(id)
                .map(VehicleSubscriptionPersistenceAssembler::toAggregateFromEntity);
    }

    /**
     * Checks whether a subscription code exists.
     *
     * @param subscriptionCode subscription code
     * @return true when the code exists
     */
    @Override
    public boolean existsBySubscriptionCode(String subscriptionCode) {
        return persistenceRepository.existsBySubscriptionCode(subscriptionCode);
    }

    /**
     * Checks whether a vehicle VIN exists.
     *
     * @param vehicleVin vehicle VIN
     * @return true when the VIN exists
     */
    @Override
    public boolean existsByVehicleVin(String vehicleVin) {
        return persistenceRepository.existsByVehicleVin(vehicleVin);
    }
}
