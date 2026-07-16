package com.toyota.connected.platform.u000000000.subscriptions.interfaces.rest.resources;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

/**
 * Request body for creating a vehicle subscription.
 *
 * @param subscriptionCode unique subscription code
 * @param vehicleVin unique vehicle VIN
 * @param startDate service start date
 * @param endDate service end date
 * @author Sebastian
 */
@Schema(description = "Request body used to create a vehicle subscription.")
public record CreateVehicleSubscriptionResource(
        @NotBlank
        @Pattern(regexp = "^TCS-[0-9]{5}$")
        @Schema(example = "TCS-20001", description = "Unique subscription code with TCS-XXXXX format.")
        String subscriptionCode,

        @NotBlank
        @Size(min = 17, max = 17)
        @Schema(example = "JTDBR32E720123999", description = "Unique vehicle VIN with exactly 17 characters.")
        String vehicleVin,

        @NotNull
        @Schema(example = "2026-01-01", description = "Service start date.")
        LocalDate startDate,

        @NotNull
        @Schema(example = "2027-12-31", description = "Service end date.")
        LocalDate endDate
) {
}
