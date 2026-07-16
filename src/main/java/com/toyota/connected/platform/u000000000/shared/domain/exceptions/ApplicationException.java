package com.toyota.connected.platform.u000000000.shared.domain.exceptions;

import lombok.Getter;

/**
 * Runtime exception that carries an application error code and message arguments.
 *
 * @author Sebastian
 */
@Getter
public class ApplicationException extends RuntimeException {
    private final String code;
    private final Object[] args;

    /**
     * Creates an application exception.
     *
     * @param code machine-readable error code
     * @param message fallback message
     * @param args message arguments
     */
    public ApplicationException(String code, String message, Object... args) {
        super(message);
        this.code = code;
        this.args = args;
    }
}
