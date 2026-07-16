package com.toyota.connected.platform.u000000000.subscriptions.infrastructure.persistence.jpa.assemblers;

import com.toyota.connected.platform.u000000000.shared.domain.model.valueobjects.Period;
import com.toyota.connected.platform.u000000000.subscriptions.domain.model.aggregates.VehicleSubscription;
import com.toyota.connected.platform.u000000000.subscriptions.infrastructure.persistence.jpa.entities.VehicleSubscriptionPersistenceEntity;

/**
 * Assembler for converting vehicle subscriptions between domain and persistence models.
 *
 * @author Sebastian
 */
public final class VehicleSubscriptionPersistenceAssembler {
    private VehicleSubscriptionPersistenceAssembler() {
    }

    /**
     * Converts a persistence entity to a domain aggregate.
     *
     * @param entity persistence entity
     * @return domain aggregate
     */
    public static VehicleSubscription toAggregateFromEntity(VehicleSubscriptionPersistenceEntity entity) {
        return new VehicleSubscription(
                entity.getId(),
                entity.getSubscriptionCode(),
                entity.getVehicleVin(),
                new Period(entity.getStartDate(), entity.getEndDate()),
                entity.getLastAssistanceRequestId()
        );
    }

    /**
     * Copies a domain aggregate into a persistence entity.
     *
     * @param aggregate domain aggregate
     * @param entity persistence entity to update
     * @return updated persistence entity
     */
    public static VehicleSubscriptionPersistenceEntity copyAggregateToEntity(
            VehicleSubscription aggregate,
            VehicleSubscriptionPersistenceEntity entity
    ) {
        entity.setId(aggregate.getId());
        entity.setSubscriptionCode(aggregate.getSubscriptionCode());
        entity.setVehicleVin(aggregate.getVehicleVin());
        entity.setStartDate(aggregate.getServicePeriod().startDate());
        entity.setEndDate(aggregate.getServicePeriod().endDate());
        entity.setLastAssistanceRequestId(aggregate.getLastAssistanceRequestId());
        return entity;
    }
}
