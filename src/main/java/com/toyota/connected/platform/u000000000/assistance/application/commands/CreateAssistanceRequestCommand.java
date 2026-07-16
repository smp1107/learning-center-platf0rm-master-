package com.toyota.connected.platform.u000000000.assistance.application.commands;

import com.toyota.connected.platform.u000000000.assistance.domain.model.valueobjects.AssistanceStatus;

import java.time.LocalDateTime;

/**
 * Command used to create an assistance request.
 *
 * @param subscriptionId related subscription identifier
 * @param issueDescription issue description
 * @param assistanceStatus initial assistance status
 * @param requestedAt request date and time
 * @author Sebastian
 */
public record CreateAssistanceRequestCommand(
        Long subscriptionId,
        String issueDescription,
        AssistanceStatus assistanceStatus,
        LocalDateTime requestedAt
) {
}
