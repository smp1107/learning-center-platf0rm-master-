package com.toyota.connected.platform.u000000000.assistance.infrastructure.persistence.jpa.entities;

import com.toyota.connected.platform.u000000000.assistance.domain.model.valueobjects.AssistanceStatus;
import com.toyota.connected.platform.u000000000.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

/**
 * JPA persistence entity for assistance requests.
 *
 * @author Sebastian
 */
@Getter
@Setter
@Entity
@NoArgsConstructor
public class AssistanceRequestPersistenceEntity extends AuditableAbstractPersistenceEntity {
    @Column(nullable = false)
    private Long subscriptionId;

    @Column(nullable = false)
    private String issueDescription;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AssistanceStatus assistanceStatus;

    @Column(nullable = false)
    private LocalDateTime requestedAt;
}
