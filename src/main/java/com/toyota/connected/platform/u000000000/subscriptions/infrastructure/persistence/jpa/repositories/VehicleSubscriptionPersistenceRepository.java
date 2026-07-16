package com.toyota.connected.platform.u000000000.subscriptions.infrastructure.persistence.jpa.repositories;

import com.toyota.connected.platform.u000000000.subscriptions.infrastructure.persistence.jpa.entities.VehicleSubscriptionPersistenceEntity;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Spring Data repository for vehicle subscription persistence entities.
 *
 * @author Sebastian
 */
public interface VehicleSubscriptionPersistenceRepository extends JpaRepository<VehicleSubscriptionPersistenceEntity, Long> {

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
