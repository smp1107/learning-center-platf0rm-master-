package com.toyota.connected.platform.u000000000.assistance.application.commandservices;

import com.toyota.connected.platform.u000000000.assistance.application.commands.CreateAssistanceRequestCommand;
import com.toyota.connected.platform.u000000000.assistance.domain.model.aggregates.AssistanceRequest;

/**
 * Application command service for assistance requests.
 *
 * @author Sebastian
 */
public interface AssistanceRequestCommandService {

    /**
     * Handles assistance request creation.
     *
     * @param command creation command
     * @return created assistance request
     */
    AssistanceRequest handle(CreateAssistanceRequestCommand command);
}
