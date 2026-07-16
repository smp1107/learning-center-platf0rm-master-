package com.toyota.connected.platform.u000000000.subscriptions.application.commandservices;

import com.toyota.connected.platform.u000000000.subscriptions.application.commands.CreateVehicleSubscriptionCommand;
import com.toyota.connected.platform.u000000000.subscriptions.domain.model.aggregates.VehicleSubscription;

/**
 * Application command service for vehicle subscriptions.
 *
 * @author Sebastian
 */
public interface VehicleSubscriptionCommandService {

    /**
     * Handles vehicle subscription creation.
     *
     * @param command creation command
     * @return created subscription
     */
    VehicleSubscription handle(CreateVehicleSubscriptionCommand command);
}
