package com.toyota.connected.platform.u000000000.assistance.interfaces.rest.resources;

import com.toyota.connected.platform.u000000000.assistance.domain.model.valueobjects.AssistanceStatus;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

/**
 * Response body for an assistance request.
 *
 * @param id generated assistance request identifier
 * @param subscriptionId related subscription identifier
 * @param issueDescription issue description
 * @param assistanceStatus current assistance status
 * @param requestedAt request date and time
 * @author Sebastian
 */
@Schema(description = "Assistance request response without audit fields.")
public record AssistanceRequestResource(
        Long id,
        Long subscriptionId,
        String issueDescription,
        AssistanceStatus assistanceStatus,
        LocalDateTime requestedAt
) {
}
