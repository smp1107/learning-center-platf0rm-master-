package com.toyota.connected.platform.u000000000.subscriptions.interfaces.acl;

import com.toyota.connected.platform.u000000000.subscriptions.domain.model.valueobjects.SubscriptionStatus;

/**
 * Public ACL facade exposed by the Subscriptions bounded context.
 *
 * @author Sebastian
 */
public interface SubscriptionsContextFacade {

    /**
     * Gets the calculated status for a subscription.
     *
     * @param subscriptionId subscription identifier
     * @return calculated status
     */
    SubscriptionStatus fetchSubscriptionStatusById(Long subscriptionId);

    /**
     * Checks whether a subscription can receive an assistance request.
     *
     * @param subscriptionId subscription identifier
     * @return true when eligible for assistance
     */
    boolean isEligibleForAssistance(Long subscriptionId);
}
