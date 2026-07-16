package com.toyota.connected.platform.u000000000.assistance.application.internal.outboundservices.acl;

import com.toyota.connected.platform.u000000000.subscriptions.domain.model.valueobjects.SubscriptionStatus;
import com.toyota.connected.platform.u000000000.subscriptions.interfaces.acl.SubscriptionsContextFacade;
import org.springframework.stereotype.Service;

/**
 * Anti-corruption service used by Assistance to interact with Subscriptions.
 *
 * @author Sebastian
 */
@Service
public class ExternalSubscriptionService {
    private final SubscriptionsContextFacade subscriptionsContextFacade;

    /**
     * Creates the external subscription service.
     *
     * @param subscriptionsContextFacade subscriptions bounded context facade
     */
    public ExternalSubscriptionService(SubscriptionsContextFacade subscriptionsContextFacade) {
        this.subscriptionsContextFacade = subscriptionsContextFacade;
    }

    /**
     * Gets the calculated subscription status.
     *
     * @param subscriptionId subscription identifier
     * @return calculated subscription status
     */
    public SubscriptionStatus fetchSubscriptionStatusById(Long subscriptionId) {
        return subscriptionsContextFacade.fetchSubscriptionStatusById(subscriptionId);
    }

    /**
     * Checks whether the subscription can receive an assistance request.
     *
     * @param subscriptionId subscription identifier
     * @return true when eligible
     */
    public boolean isEligibleForAssistance(Long subscriptionId) {
        return subscriptionsContextFacade.isEligibleForAssistance(subscriptionId);
    }
}
