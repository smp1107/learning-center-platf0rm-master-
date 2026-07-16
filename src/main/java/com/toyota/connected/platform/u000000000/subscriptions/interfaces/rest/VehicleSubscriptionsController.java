package com.toyota.connected.platform.u000000000.subscriptions.interfaces.rest;

import com.toyota.connected.platform.u000000000.shared.interfaces.rest.resources.ErrorResource;
import com.toyota.connected.platform.u000000000.subscriptions.application.commandservices.VehicleSubscriptionCommandService;
import com.toyota.connected.platform.u000000000.subscriptions.interfaces.rest.resources.CreateVehicleSubscriptionResource;
import com.toyota.connected.platform.u000000000.subscriptions.interfaces.rest.resources.VehicleSubscriptionResource;
import com.toyota.connected.platform.u000000000.subscriptions.interfaces.rest.transform.CreateVehicleSubscriptionCommandFromResourceAssembler;
import com.toyota.connected.platform.u000000000.subscriptions.interfaces.rest.transform.VehicleSubscriptionResourceFromEntityAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

/**
 * REST controller that exposes vehicle subscription creation.
 *
 * @author Sebastian
 */
@RestController
@RequestMapping(value = "/api/v1/vehicle-subscriptions", produces = APPLICATION_JSON_VALUE)
@Tag(name = "Vehicle Subscriptions", description = "Vehicle subscription management endpoint.")
public class VehicleSubscriptionsController {
    private final VehicleSubscriptionCommandService vehicleSubscriptionCommandService;

    /**
     * Creates the vehicle subscriptions controller.
     *
     * @param vehicleSubscriptionCommandService subscription command service
     */
    public VehicleSubscriptionsController(VehicleSubscriptionCommandService vehicleSubscriptionCommandService) {
        this.vehicleSubscriptionCommandService = vehicleSubscriptionCommandService;
    }

    /**
     * Creates a vehicle subscription.
     *
     * @param resource request body
     * @return created vehicle subscription resource
     */
    @PostMapping(consumes = APPLICATION_JSON_VALUE)
    @Operation(summary = "Create a vehicle subscription", description = "Creates a Toyota Connected Services subscription for a vehicle.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Vehicle subscription created.",
                    content = @Content(schema = @Schema(implementation = VehicleSubscriptionResource.class))),
            @ApiResponse(responseCode = "400", description = "Invalid input.",
                    content = @Content(schema = @Schema(implementation = ErrorResource.class))),
            @ApiResponse(responseCode = "409", description = "Subscription code or VIN already exists.",
                    content = @Content(schema = @Schema(implementation = ErrorResource.class)))
    })
    public ResponseEntity<VehicleSubscriptionResource> createVehicleSubscription(
            @Valid @RequestBody CreateVehicleSubscriptionResource resource
    ) {
        var command = CreateVehicleSubscriptionCommandFromResourceAssembler.toCommandFromResource(resource);
        var subscription = vehicleSubscriptionCommandService.handle(command);
        var response = VehicleSubscriptionResourceFromEntityAssembler.toResourceFromEntity(subscription);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
}
