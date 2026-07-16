package com.toyota.connected.platform.u000000000.assistance.infrastructure.persistence.jpa.adapters;

import com.toyota.connected.platform.u000000000.assistance.domain.model.aggregates.AssistanceRequest;
import com.toyota.connected.platform.u000000000.assistance.domain.repositories.AssistanceRequestRepository;
import com.toyota.connected.platform.u000000000.assistance.infrastructure.persistence.jpa.assemblers.AssistanceRequestPersistenceAssembler;
import com.toyota.connected.platform.u000000000.assistance.infrastructure.persistence.jpa.entities.AssistanceRequestPersistenceEntity;
import com.toyota.connected.platform.u000000000.assistance.infrastructure.persistence.jpa.repositories.AssistanceRequestPersistenceRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository adapter that hides JPA persistence details from the assistance domain.
 *
 * @author Sebastian
 */
@Repository
public class AssistanceRequestRepositoryImpl implements AssistanceRequestRepository {
    private final AssistanceRequestPersistenceRepository persistenceRepository;

    /**
     * Creates the repository adapter.
     *
     * @param persistenceRepository Spring Data persistence repository
     */
    public AssistanceRequestRepositoryImpl(AssistanceRequestPersistenceRepository persistenceRepository) {
        this.persistenceRepository = persistenceRepository;
    }

    /**
     * Saves a domain assistance request using a JPA entity.
     *
     * @param assistanceRequest assistance request aggregate
     * @return persisted aggregate
     */
    @Override
    public AssistanceRequest save(AssistanceRequest assistanceRequest) {
        var entity = assistanceRequest.getId() == null
                ? new AssistanceRequestPersistenceEntity()
                : persistenceRepository.findById(assistanceRequest.getId()).orElseGet(AssistanceRequestPersistenceEntity::new);
        var savedEntity = persistenceRepository.save(AssistanceRequestPersistenceAssembler.copyAggregateToEntity(assistanceRequest, entity));
        return AssistanceRequestPersistenceAssembler.toAggregateFromEntity(savedEntity);
    }
}
