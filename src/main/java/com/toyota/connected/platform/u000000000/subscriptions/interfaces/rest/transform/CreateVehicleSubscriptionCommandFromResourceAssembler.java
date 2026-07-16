package com.toyota.connected.platform.u000000000.subscriptions.interfaces.rest.transform;

import com.toyota.connected.platform.u000000000.subscriptions.application.commands.CreateVehicleSubscriptionCommand;
import com.toyota.connected.platform.u000000000.subscriptions.interfaces.rest.resources.CreateVehicleSubscriptionResource;

/**
 * Assembler that converts subscription creation resources into commands.
 *
 * @author Sebastian
 */
public final class CreateVehicleSubscriptionCommandFromResourceAssembler {
    private CreateVehicleSubscriptionCommandFromResourceAssembler() {
    }

    /**
     * Converts a REST resource into a command.
     *
     * @param resource request body
     * @return creation command
     */
    public static CreateVehicleSubscriptionCommand toCommandFromResource(CreateVehicleSubscriptionResource resource) {
        return new CreateVehicleSubscriptionCommand(
                resource.subscriptionCode(),
                resource.vehicleVin(),
                resource.startDate(),
                resource.endDate()
        );
    }
}
