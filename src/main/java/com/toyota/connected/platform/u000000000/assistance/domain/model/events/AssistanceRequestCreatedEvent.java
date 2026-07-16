package com.toyota.connected.platform.u000000000.assistance.domain.model.events;

import java.time.LocalDateTime;

/**
 * Domain event emitted when a valid assistance request is created.
 *
 * @param subscriptionId subscription identifier
 * @param assistanceRequestId assistance request identifier
 * @param requestedAt request date and time
 * @author Sebastian
 */
public record AssistanceRequestCreatedEvent(Long subscriptionId, Long assistanceRequestId, LocalDateTime requestedAt) {
}
