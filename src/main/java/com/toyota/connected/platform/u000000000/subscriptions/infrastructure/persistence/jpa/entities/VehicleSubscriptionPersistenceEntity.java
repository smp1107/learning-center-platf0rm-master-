package com.toyota.connected.platform.u000000000.subscriptions.infrastructure.persistence.jpa.entities;

import com.toyota.connected.platform.u000000000.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Version;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

/**
 * JPA persistence entity for vehicle subscriptions.
 *
 * @author Sebastian
 */
@Getter
@Setter
@Entity
@NoArgsConstructor
public class VehicleSubscriptionPersistenceEntity extends AuditableAbstractPersistenceEntity {
    @Column(nullable = false, unique = true, length = 9)
    private String subscriptionCode;

    @Column(nullable = false, unique = true, length = 17)
    private String vehicleVin;

    @Column(nullable = false)
    private LocalDate startDate;

    @Column(nullable = false)
    private LocalDate endDate;

    @Column(nullable = true)
    private Long lastAssistanceRequestId;

    @Version
    private Long version;
}
