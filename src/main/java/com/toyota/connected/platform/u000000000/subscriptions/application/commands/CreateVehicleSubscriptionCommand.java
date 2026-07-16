package com.toyota.connected.platform.u000000000.subscriptions.application.commands;

import java.time.LocalDate;

/**
 * Command used to create a vehicle subscription.
 *
 * @param subscriptionCode unique subscription code
 * @param vehicleVin unique vehicle VIN
 * @param startDate service start date
 * @param endDate service end date
 * @author Sebastian
 */
public record CreateVehicleSubscriptionCommand(String subscriptionCode, String vehicleVin, LocalDate startDate, LocalDate endDate) {
}
