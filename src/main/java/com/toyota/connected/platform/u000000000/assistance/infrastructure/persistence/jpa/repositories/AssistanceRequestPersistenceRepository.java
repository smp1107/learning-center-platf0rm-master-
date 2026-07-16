package com.toyota.connected.platform.u000000000.assistance.infrastructure.persistence.jpa.repositories;

import com.toyota.connected.platform.u000000000.assistance.infrastructure.persistence.jpa.entities.AssistanceRequestPersistenceEntity;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Spring Data repository for assistance request persistence entities.
 *
 * @author Sebastian
 */
public interface AssistanceRequestPersistenceRepository extends JpaRepository<AssistanceRequestPersistenceEntity, Long> {
}
