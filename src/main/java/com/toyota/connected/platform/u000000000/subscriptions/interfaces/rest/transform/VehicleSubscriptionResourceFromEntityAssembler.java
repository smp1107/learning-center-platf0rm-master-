package com.toyota.connected.platform.u000000000.subscriptions.interfaces.rest.transform;

import com.toyota.connected.platform.u000000000.subscriptions.domain.model.aggregates.VehicleSubscription;
import com.toyota.connected.platform.u000000000.subscriptions.interfaces.rest.resources.VehicleSubscriptionResource;

/**
 * Assembler that converts vehicle subscription aggregates into REST resources.
 *
 * @author Sebastian
 */
public final class VehicleSubscriptionResourceFromEntityAssembler {
    private VehicleSubscriptionResourceFromEntityAssembler() {
    }

    /**
     * Converts a subscription aggregate into a response resource.
     *
     * @param subscription subscription aggregate
     * @return response resource
     */
    public static VehicleSubscriptionResource toResourceFromEntity(VehicleSubscription subscription) {
        return new VehicleSubscriptionResource(
                subscription.getId(),
                subscription.getSubscriptionCode(),
                subscription.getVehicleVin(),
                subscription.getServicePeriod().startDate(),
                subscription.getServicePeriod().endDate(),
                subscription.getSubscriptionStatus(),
                subscription.getLastAssistanceRequestId()
        );
    }
}
