package com.toyota.connected.platform.u000000000.assistance.interfaces.rest.resources;

import com.toyota.connected.platform.u000000000.assistance.domain.model.valueobjects.AssistanceStatus;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * Request body for creating an assistance request.
 *
 * @param subscriptionId related subscription identifier
 * @param issueDescription issue description
 * @param assistanceStatus requested assistance status
 * @param requestedAt request date and time in yyyy-MM-dd HH:mm:ss format
 * @author Sebastian
 */
@Schema(description = "Request body used to create an assistance request.")
public record CreateAssistanceRequestResource(
        @NotNull
        @Schema(example = "1", description = "Existing vehicle subscription identifier.")
        Long subscriptionId,

        @NotBlank
        @Schema(example = "The vehicle does not start after remote unlock.", description = "Issue description.")
        String issueDescription,

        @NotNull
        @Schema(example = "REQUESTED", description = "Assistance status.")
        AssistanceStatus assistanceStatus,

        @NotBlank
        @Schema(example = "2026-07-15 10:30:00", description = "Request date and time using yyyy-MM-dd HH:mm:ss.")
        String requestedAt
) {
}
