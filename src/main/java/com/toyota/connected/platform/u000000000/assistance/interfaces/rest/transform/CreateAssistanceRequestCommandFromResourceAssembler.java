package com.toyota.connected.platform.u000000000.assistance.interfaces.rest.transform;

import com.toyota.connected.platform.u000000000.assistance.application.commands.CreateAssistanceRequestCommand;
import com.toyota.connected.platform.u000000000.assistance.interfaces.rest.resources.CreateAssistanceRequestResource;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Assembler that converts assistance request resources into commands.
 *
 * @author Sebastian
 */
public final class CreateAssistanceRequestCommandFromResourceAssembler {
    private static final DateTimeFormatter REQUESTED_AT_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private CreateAssistanceRequestCommandFromResourceAssembler() {
    }

    /**
     * Converts a REST resource into a command.
     *
     * @param resource request body
     * @return creation command
     */
    public static CreateAssistanceRequestCommand toCommandFromResource(CreateAssistanceRequestResource resource) {
        return new CreateAssistanceRequestCommand(
                resource.subscriptionId(),
                resource.issueDescription(),
                resource.assistanceStatus(),
                LocalDateTime.parse(resource.requestedAt(), REQUESTED_AT_FORMATTER)
        );
    }
}
