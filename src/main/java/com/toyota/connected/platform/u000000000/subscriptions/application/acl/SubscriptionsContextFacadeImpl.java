package com.toyota.connected.platform.u000000000.subscriptions.application.acl;

import com.toyota.connected.platform.u000000000.shared.domain.exceptions.ApplicationException;
import com.toyota.connected.platform.u000000000.subscriptions.domain.model.valueobjects.SubscriptionStatus;
import com.toyota.connected.platform.u000000000.subscriptions.domain.repositories.VehicleSubscriptionRepository;
import com.toyota.connected.platform.u000000000.subscriptions.interfaces.acl.SubscriptionsContextFacade;
import org.springframework.stereotype.Service;

/**
 * ACL implementation used by other bounded contexts to query subscriptions safely.
 *
 * @author Sebastian
 */
@Service
public class SubscriptionsContextFacadeImpl implements SubscriptionsContextFacade {
    private final VehicleSubscriptionRepository vehicleSubscriptionRepository;

    /**
     * Creates the subscriptions facade.
     *
     * @param vehicleSubscriptionRepository subscription repository
     */
    public SubscriptionsContextFacadeImpl(VehicleSubscriptionRepository vehicleSubscriptionRepository) {
        this.vehicleSubscriptionRepository = vehicleSubscriptionRepository;
    }

    /**
     * Gets the calculated status for a subscription.
     *
     * @param subscriptionId subscription identifier
     * @return calculated subscription status
     */
    @Override
    public SubscriptionStatus fetchSubscriptionStatusById(Long subscriptionId) {
        return vehicleSubscriptionRepository.findById(subscriptionId)
                .orElseThrow(() -> new ApplicationException("SUBSCRIPTION_NOT_FOUND", "Subscription not found.", subscriptionId))
                .getSubscriptionStatus();
    }

    /**
     * Checks assistance eligibility without exposing subscription internals.
     *
     * @param subscriptionId subscription identifier
     * @return true when the subscription is eligible
     */
    @Override
    public boolean isEligibleForAssistance(Long subscriptionId) {
        return vehicleSubscriptionRepository.findById(subscriptionId)
                .orElseThrow(() -> new ApplicationException("SUBSCRIPTION_NOT_FOUND", "Subscription not found.", subscriptionId))
                .isEligibleForAssistance();
    }
}
