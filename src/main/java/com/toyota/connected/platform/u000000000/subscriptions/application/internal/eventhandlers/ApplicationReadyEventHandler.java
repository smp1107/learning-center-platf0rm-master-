package com.toyota.connected.platform.u000000000.subscriptions.application.internal.eventhandlers;

import com.toyota.connected.platform.u000000000.shared.domain.model.valueobjects.Period;
import com.toyota.connected.platform.u000000000.subscriptions.domain.model.aggregates.VehicleSubscription;
import com.toyota.connected.platform.u000000000.subscriptions.domain.repositories.VehicleSubscriptionRepository;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

/**
 * Seeds the initial Toyota Connected Services subscriptions at application startup.
 *
 * @author Sebastian
 */
@Component
public class ApplicationReadyEventHandler {
    private final VehicleSubscriptionRepository vehicleSubscriptionRepository;

    /**
     * Creates the seeding handler.
     *
     * @param vehicleSubscriptionRepository subscription repository
     */
    public ApplicationReadyEventHandler(VehicleSubscriptionRepository vehicleSubscriptionRepository) {
        this.vehicleSubscriptionRepository = vehicleSubscriptionRepository;
    }

    /**
     * Seeds the subscriptions required by the exam statement.
     *
     * @param event Spring application ready event
     */
    @EventListener
    @Transactional
    public void on(ApplicationReadyEvent event) {
        seedIfMissing("TCS-10001", "JTDBR32E720123456", "2026-01-01", "2027-12-31");
        seedIfMissing("TCS-10002", "2T1BURHE5JC654321", "2026-01-01", "2028-06-15");
        seedIfMissing("TCS-10003", "JTDKN3DU8A0123456", "2024-01-01", "2025-01-01");
        seedIfMissing("TCS-10004", "5YFBURHE6JP987654", "2026-01-01", "2029-01-20");
    }

    private void seedIfMissing(String code, String vin, String startDate, String endDate) {
        if (vehicleSubscriptionRepository.existsBySubscriptionCode(code) || vehicleSubscriptionRepository.existsByVehicleVin(vin)) {
            return;
        }
        vehicleSubscriptionRepository.save(new VehicleSubscription(
                null,
                code,
                vin,
                new Period(LocalDate.parse(startDate), LocalDate.parse(endDate)),
                null
        ));
    }
}
