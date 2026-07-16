package com.toyota.connected.platform.u000000000.assistance.domain.model.aggregates;

import com.toyota.connected.platform.u000000000.assistance.domain.model.valueobjects.AssistanceStatus;
import lombok.Getter;

import java.time.LocalDateTime;

/**
 * Aggregate root that represents a remote assistance request for a connected vehicle.
 *
 * @author Sebastian
 */
@Getter
public class AssistanceRequest {
    private final Long id;
    private final Long subscriptionId;
    private final String issueDescription;
    private final AssistanceStatus assistanceStatus;
    private final LocalDateTime requestedAt;

    /**
     * Creates an assistance request aggregate.
     *
     * @param id generated assistance request identifier
     * @param subscriptionId related subscription identifier
     * @param issueDescription issue description provided by the user
     * @param assistanceStatus current assistance status
     * @param requestedAt request date and time
     */
    public AssistanceRequest(
            Long id,
            Long subscriptionId,
            String issueDescription,
            AssistanceStatus assistanceStatus,
            LocalDateTime requestedAt
    ) {
        if (subscriptionId == null) {
            throw new IllegalArgumentException("Subscription id is required.");
        }
        if (issueDescription == null || issueDescription.isBlank()) {
            throw new IllegalArgumentException("Issue description is required.");
        }
        if (assistanceStatus == null) {
            throw new IllegalArgumentException("Assistance status is required.");
        }
        if (requestedAt == null) {
            throw new IllegalArgumentException("Requested at is required.");
        }
        if (requestedAt.isAfter(LocalDateTime.now())) {
            throw new IllegalArgumentException("Requested at cannot be greater than the current date and time.");
        }
        this.id = id;
        this.subscriptionId = subscriptionId;
        this.issueDescription = issueDescription;
        this.assistanceStatus = assistanceStatus;
        this.requestedAt = requestedAt;
    }
}
