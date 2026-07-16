package com.toyota.connected.platform.u000000000.subscriptions.application.internal.eventhandlers;

import com.toyota.connected.platform.u000000000.assistance.domain.model.events.AssistanceRequestCreatedEvent;
import com.toyota.connected.platform.u000000000.shared.domain.exceptions.ApplicationException;
import com.toyota.connected.platform.u000000000.subscriptions.domain.repositories.VehicleSubscriptionRepository;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

/**
 * Handles assistance request creation events to update the related subscription.
 *
 * @author Sebastian
 */
@Component
public class AssistanceRequestCreatedEventHandler {
    private final VehicleSubscriptionRepository vehicleSubscriptionRepository;

    /**
     * Creates the event handler.
     *
     * @param vehicleSubscriptionRepository subscription repository
     */
    public AssistanceRequestCreatedEventHandler(VehicleSubscriptionRepository vehicleSubscriptionRepository) {
        this.vehicleSubscriptionRepository = vehicleSubscriptionRepository;
    }

    /**
     * Updates the subscription with the latest assistance request id in an idempotent transaction.
     *
     * @param event assistance request created event
     */
    @EventListener
    @Transactional
    public void on(AssistanceRequestCreatedEvent event) {
        var subscription = vehicleSubscriptionRepository.findById(event.subscriptionId())
                .orElseThrow(() -> new ApplicationException("SUBSCRIPTION_NOT_FOUND", "Subscription not found.", event.subscriptionId()));
        if (event.assistanceRequestId().equals(subscription.getLastAssistanceRequestId())) {
            return;
        }
        subscription.registerAssistanceRequest(event.assistanceRequestId());
        vehicleSubscriptionRepository.save(subscription);
    }
}
