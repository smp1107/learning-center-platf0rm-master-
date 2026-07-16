package com.toyota.connected.platform.u000000000.subscriptions.domain.model.aggregates;

import com.toyota.connected.platform.u000000000.shared.domain.model.valueobjects.Period;
import com.toyota.connected.platform.u000000000.subscriptions.domain.model.valueobjects.SubscriptionStatus;
import lombok.Getter;

import java.time.LocalDate;

/**
 * Aggregate root that represents a Toyota Connected Services vehicle subscription.
 *
 * @author Sebastian
 */
@Getter
public class VehicleSubscription {
    private static final String SUBSCRIPTION_CODE_PATTERN = "^TCS-[0-9]{5}$";
    private static final int VIN_LENGTH = 17;

    private final Long id;
    private final String subscriptionCode;
    private final String vehicleVin;
    private final Period servicePeriod;
    private Long lastAssistanceRequestId;

    /**
     * Creates a vehicle subscription aggregate.
     *
     * @param id generated subscription identifier
     * @param subscriptionCode unique subscription code with TCS-XXXXX format
     * @param vehicleVin unique vehicle identification number
     * @param servicePeriod covered service period
     * @param lastAssistanceRequestId active assistance request identifier
     */
    public VehicleSubscription(Long id, String subscriptionCode, String vehicleVin, Period servicePeriod, Long lastAssistanceRequestId) {
        validateSubscriptionCode(subscriptionCode);
        validateVehicleVin(vehicleVin);
        if (servicePeriod == null) {
            throw new IllegalArgumentException("Service period is required.");
        }
        this.id = id;
        this.subscriptionCode = subscriptionCode;
        this.vehicleVin = vehicleVin;
        this.servicePeriod = servicePeriod;
        this.lastAssistanceRequestId = lastAssistanceRequestId;
    }

    /**
     * Calculates the subscription status from the service period.
     *
     * @return active when current date is inside the period, otherwise expired
     */
    public SubscriptionStatus getSubscriptionStatus() {
        return servicePeriod.includes(LocalDate.now()) ? SubscriptionStatus.ACTIVE : SubscriptionStatus.EXPIRED;
    }

    /**
     * Checks whether the subscription can create a new assistance request.
     *
     * @return true when the subscription is active and has no assistance request in progress
     */
    public boolean isEligibleForAssistance() {
        return getSubscriptionStatus() == SubscriptionStatus.ACTIVE && lastAssistanceRequestId == null;
    }

    /**
     * Records an assistance request against this subscription.
     *
     * @param assistanceRequestId assistance request identifier to track
     */
    public void registerAssistanceRequest(Long assistanceRequestId) {
        if (assistanceRequestId == null) {
            throw new IllegalArgumentException("Assistance request id is required.");
        }
        if (lastAssistanceRequestId != null && !lastAssistanceRequestId.equals(assistanceRequestId)) {
            throw new IllegalStateException("Subscription already has an assistance request in progress.");
        }
        this.lastAssistanceRequestId = assistanceRequestId;
    }

    private void validateSubscriptionCode(String subscriptionCode) {
        if (subscriptionCode == null || !subscriptionCode.matches(SUBSCRIPTION_CODE_PATTERN)) {
            throw new IllegalArgumentException("Subscription code must match TCS-XXXXX format.");
        }
    }

    private void validateVehicleVin(String vehicleVin) {
        if (vehicleVin == null || vehicleVin.isBlank()) {
            throw new IllegalArgumentException("Vehicle VIN is required.");
        }
        if (vehicleVin.length() != VIN_LENGTH) {
            throw new IllegalArgumentException("Vehicle VIN must have 17 characters.");
        }
    }
}
