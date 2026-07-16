package com.toyota.connected.platform.u000000000.assistance.interfaces.rest;

import com.toyota.connected.platform.u000000000.assistance.application.commandservices.AssistanceRequestCommandService;
import com.toyota.connected.platform.u000000000.assistance.interfaces.rest.resources.AssistanceRequestResource;
import com.toyota.connected.platform.u000000000.assistance.interfaces.rest.resources.CreateAssistanceRequestResource;
import com.toyota.connected.platform.u000000000.assistance.interfaces.rest.transform.AssistanceRequestResourceFromEntityAssembler;
import com.toyota.connected.platform.u000000000.assistance.interfaces.rest.transform.CreateAssistanceRequestCommandFromResourceAssembler;
import com.toyota.connected.platform.u000000000.shared.interfaces.rest.resources.ErrorResource;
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
 * REST controller that exposes assistance request creation.
 *
 * @author Sebastian
 */
@RestController
@RequestMapping(value = "/api/v1/assistance-requests", produces = APPLICATION_JSON_VALUE)
@Tag(name = "Assistance Requests", description = "Remote assistance request endpoint.")
public class AssistanceRequestsController {
    private final AssistanceRequestCommandService assistanceRequestCommandService;

    /**
     * Creates the assistance requests controller.
     *
     * @param assistanceRequestCommandService assistance request command service
     */
    public AssistanceRequestsController(AssistanceRequestCommandService assistanceRequestCommandService) {
        this.assistanceRequestCommandService = assistanceRequestCommandService;
    }

    /**
     * Creates an assistance request.
     *
     * @param resource request body
     * @return created assistance request resource
     */
    @PostMapping(consumes = APPLICATION_JSON_VALUE)
    @Operation(summary = "Create an assistance request", description = "Creates a remote assistance request for an active and eligible subscription.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Assistance request created.",
                    content = @Content(schema = @Schema(implementation = AssistanceRequestResource.class))),
            @ApiResponse(responseCode = "400", description = "Invalid input.",
                    content = @Content(schema = @Schema(implementation = ErrorResource.class))),
            @ApiResponse(responseCode = "404", description = "Subscription not found.",
                    content = @Content(schema = @Schema(implementation = ErrorResource.class))),
            @ApiResponse(responseCode = "422", description = "Subscription expired or not eligible.",
                    content = @Content(schema = @Schema(implementation = ErrorResource.class)))
    })
    public ResponseEntity<AssistanceRequestResource> createAssistanceRequest(
            @Valid @RequestBody CreateAssistanceRequestResource resource
    ) {
        var command = CreateAssistanceRequestCommandFromResourceAssembler.toCommandFromResource(resource);
        var assistanceRequest = assistanceRequestCommandService.handle(command);
        var response = AssistanceRequestResourceFromEntityAssembler.toResourceFromEntity(assistanceRequest);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
}
