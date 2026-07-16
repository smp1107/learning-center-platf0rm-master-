package com.toyota.connected.platform.u000000000.subscriptions.domain.repositories;

import com.toyota.connected.platform.u000000000.subscriptions.domain.model.aggregates.VehicleSubscription;

import java.util.Optional;

/**
 * Domain repository for vehicle subscriptions.
 *
 * @author Sebastian
 */
public interface VehicleSubscriptionRepository {

    /**
     * Saves a subscription aggregate.
     *
     * @param subscription subscription aggregate
     * @return persisted aggregate
     */
    VehicleSubscription save(VehicleSubscription subscription);

    /**
     * Finds a subscription by identifier.
     *
     * @param id subscription identifier
     * @return optional subscription aggregate
     */
    Optional<VehicleSubscription> findById(Long id);

    /**
     * Checks whether a subscription code exists.
     *
     * @param subscriptionCode subscription code
     * @return true when the code exists
     */
    boolean existsBySubscriptionCode(String subscriptionCode);

    /**
     * Checks whether a vehicle VIN exists.
     *
     * @param vehicleVin vehicle VIN
     * @return true when the VIN exists
     */
    boolean existsByVehicleVin(String vehicleVin);
}
