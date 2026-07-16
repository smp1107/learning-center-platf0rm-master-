package com.toyota.connected.platform.u000000000.subscriptions.interfaces.rest.resources;

import com.toyota.connected.platform.u000000000.subscriptions.domain.model.valueobjects.SubscriptionStatus;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDate;

/**
 * Response body for a vehicle subscription.
 *
 * @param id generated subscription identifier
 * @param subscriptionCode unique subscription code
 * @param vehicleVin unique vehicle VIN
 * @param startDate service start date
 * @param endDate service end date
 * @param subscriptionStatus calculated subscription status
 * @param lastAssistanceRequestId active assistance request identifier
 * @author Sebastian
 */
@Schema(description = "Vehicle subscription response without audit fields.")
public record VehicleSubscriptionResource(
        Long id,
        String subscriptionCode,
        String vehicleVin,
        LocalDate startDate,
        LocalDate endDate,
        SubscriptionStatus subscriptionStatus,
        Long lastAssistanceRequestId
) {
}
