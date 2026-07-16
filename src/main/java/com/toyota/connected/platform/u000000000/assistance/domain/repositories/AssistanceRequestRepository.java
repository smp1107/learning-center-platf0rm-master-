package com.toyota.connected.platform.u000000000.assistance.domain.repositories;

import com.toyota.connected.platform.u000000000.assistance.domain.model.aggregates.AssistanceRequest;

/**
 * Domain repository for assistance requests.
 *
 * @author Sebastian
 */
public interface AssistanceRequestRepository {

    /**
     * Saves an assistance request aggregate.
     *
     * @param assistanceRequest assistance request aggregate
     * @return persisted aggregate
     */
    AssistanceRequest save(AssistanceRequest assistanceRequest);
}
