package com.toyota.connected.platform.u000000000.subscriptions.application.internal.commandservices;

import com.toyota.connected.platform.u000000000.shared.domain.exceptions.ApplicationException;
import com.toyota.connected.platform.u000000000.shared.domain.model.valueobjects.Period;
import com.toyota.connected.platform.u000000000.subscriptions.application.commands.CreateVehicleSubscriptionCommand;
import com.toyota.connected.platform.u000000000.subscriptions.application.commandservices.VehicleSubscriptionCommandService;
import com.toyota.connected.platform.u000000000.subscriptions.domain.model.aggregates.VehicleSubscription;
import com.toyota.connected.platform.u000000000.subscriptions.domain.repositories.VehicleSubscriptionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Default implementation of vehicle subscription command operations.
 *
 * @author Sebastian
 */
@Service
public class VehicleSubscriptionCommandServiceImpl implements VehicleSubscriptionCommandService {
    private final VehicleSubscriptionRepository vehicleSubscriptionRepository;

    /**
     * Creates the command service.
     *
     * @param vehicleSubscriptionRepository subscription repository
     */
    public VehicleSubscriptionCommandServiceImpl(VehicleSubscriptionRepository vehicleSubscriptionRepository) {
        this.vehicleSubscriptionRepository = vehicleSubscriptionRepository;
    }

    /**
     * Creates a subscription after enforcing uniqueness rules.
     *
     * @param command creation command
     * @return created subscription
     */
    @Override
    @Transactional
    public VehicleSubscription handle(CreateVehicleSubscriptionCommand command) {
        if (vehicleSubscriptionRepository.existsBySubscriptionCode(command.subscriptionCode())) {
            throw new ApplicationException("SUBSCRIPTION_CODE_CONFLICT", "Subscription code already exists.", command.subscriptionCode());
        }
        if (vehicleSubscriptionRepository.existsByVehicleVin(command.vehicleVin())) {
            throw new ApplicationException("VEHICLE_VIN_CONFLICT", "Vehicle VIN already exists.", command.vehicleVin());
        }
        var subscription = new VehicleSubscription(
                null,
                command.subscriptionCode(),
                command.vehicleVin(),
                new Period(command.startDate(), command.endDate()),
                null
        );
        return vehicleSubscriptionRepository.save(subscription);
    }
}
