package com.toyota.connected.platform.u000000000.assistance.infrastructure.persistence.jpa.assemblers;

import com.toyota.connected.platform.u000000000.assistance.domain.model.aggregates.AssistanceRequest;
import com.toyota.connected.platform.u000000000.assistance.infrastructure.persistence.jpa.entities.AssistanceRequestPersistenceEntity;

/**
 * Assembler for converting assistance requests between domain and persistence models.
 *
 * @author Sebastian
 */
public final class AssistanceRequestPersistenceAssembler {
    private AssistanceRequestPersistenceAssembler() {
    }

    /**
     * Converts a persistence entity to a domain aggregate.
     *
     * @param entity persistence entity
     * @return domain aggregate
     */
    public static AssistanceRequest toAggregateFromEntity(AssistanceRequestPersistenceEntity entity) {
        return new AssistanceRequest(
                entity.getId(),
                entity.getSubscriptionId(),
                entity.getIssueDescription(),
                entity.getAssistanceStatus(),
                entity.getRequestedAt()
        );
    }

    /**
     * Copies a domain aggregate into a persistence entity.
     *
     * @param aggregate domain aggregate
     * @param entity persistence entity to update
     * @return updated persistence entity
     */
    public static AssistanceRequestPersistenceEntity copyAggregateToEntity(
            AssistanceRequest aggregate,
            AssistanceRequestPersistenceEntity entity
    ) {
        entity.setId(aggregate.getId());
        entity.setSubscriptionId(aggregate.getSubscriptionId());
        entity.setIssueDescription(aggregate.getIssueDescription());
        entity.setAssistanceStatus(aggregate.getAssistanceStatus());
        entity.setRequestedAt(aggregate.getRequestedAt());
        return entity;
    }
}
