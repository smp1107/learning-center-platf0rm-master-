package com.toyota.connected.platform.u000000000.assistance.interfaces.rest.transform;

import com.toyota.connected.platform.u000000000.assistance.domain.model.aggregates.AssistanceRequest;
import com.toyota.connected.platform.u000000000.assistance.interfaces.rest.resources.AssistanceRequestResource;

/**
 * Assembler that converts assistance request aggregates into REST resources.
 *
 * @author Sebastian
 */
public final class AssistanceRequestResourceFromEntityAssembler {
    private AssistanceRequestResourceFromEntityAssembler() {
    }

    /**
     * Converts an assistance request aggregate into a response resource.
     *
     * @param assistanceRequest assistance request aggregate
     * @return response resource
     */
    public static AssistanceRequestResource toResourceFromEntity(AssistanceRequest assistanceRequest) {
        return new AssistanceRequestResource(
                assistanceRequest.getId(),
                assistanceRequest.getSubscriptionId(),
                assistanceRequest.getIssueDescription(),
                assistanceRequest.getAssistanceStatus(),
                assistanceRequest.getRequestedAt()
        );
    }
}
