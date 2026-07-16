package com.toyota.connected.platform.u000000000.shared.interfaces.rest.resources;

/**
 * Response body for application errors.
 *
 * @param code machine-readable error code
 * @param message localized human-readable message
 * @param details optional error detail
 * @author Sebastian
 */
public record ErrorResource(String code, String message, String details) {
}
