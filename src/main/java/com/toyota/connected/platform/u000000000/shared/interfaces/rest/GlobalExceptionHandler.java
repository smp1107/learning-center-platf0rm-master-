package com.toyota.connected.platform.u000000000.shared.interfaces.rest;

import com.toyota.connected.platform.u000000000.shared.domain.exceptions.ApplicationException;
import com.toyota.connected.platform.u000000000.shared.interfaces.rest.resources.ErrorResource;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.format.DateTimeParseException;

/**
 * Centralized REST exception handler for validation and business errors.
 *
 * @author Sebastian
 */
@RestControllerAdvice
public class GlobalExceptionHandler {
    private final MessageSource messageSource;

    /**
     * Creates the exception handler.
     *
     * @param messageSource source used to localize error responses
     */
    public GlobalExceptionHandler(MessageSource messageSource) {
        this.messageSource = messageSource;
    }

    /**
     * Handles application exceptions thrown by domain or application services.
     *
     * @param exception application exception
     * @return localized error response
     */
    @ExceptionHandler(ApplicationException.class)
    public ResponseEntity<ErrorResource> handleApplicationException(ApplicationException exception) {
        var message = messageSource.getMessage(exception.getCode(), exception.getArgs(), exception.getMessage(), LocaleContextHolder.getLocale());
        return ResponseEntity.status(statusFromCode(exception.getCode()))
                .body(new ErrorResource(exception.getCode(), message, exception.getMessage()));
    }

    /**
     * Handles invalid request bodies.
     *
     * @param exception validation exception
     * @return localized validation error response
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResource> handleValidationException(MethodArgumentNotValidException exception) {
        var details = exception.getBindingResult().getFieldErrors().stream()
                .map(error -> "%s: %s".formatted(error.getField(), error.getDefaultMessage()))
                .reduce((left, right) -> left + "; " + right)
                .orElse("Request validation failed.");
        var message = messageSource.getMessage("error.validation", null, "Request validation failed.", LocaleContextHolder.getLocale());
        return ResponseEntity.badRequest().body(new ErrorResource("VALIDATION_ERROR", message, details));
    }

    /**
     * Handles malformed arguments such as invalid date formats.
     *
     * @param exception invalid argument exception
     * @return localized validation error response
     */
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorResource> handleIllegalArgumentException(IllegalArgumentException exception) {
        var message = messageSource.getMessage("error.validation", null, "Request validation failed.", LocaleContextHolder.getLocale());
        return ResponseEntity.badRequest().body(new ErrorResource("VALIDATION_ERROR", message, exception.getMessage()));
    }

    /**
     * Handles invalid date values.
     *
     * @param exception date parsing exception
     * @return localized validation error response
     */
    @ExceptionHandler(DateTimeParseException.class)
    public ResponseEntity<ErrorResource> handleDateTimeParseException(DateTimeParseException exception) {
        var message = messageSource.getMessage("error.validation", null, "Request validation failed.", LocaleContextHolder.getLocale());
        return ResponseEntity.badRequest().body(new ErrorResource("VALIDATION_ERROR", message, "requestedAt must use yyyy-MM-dd HH:mm:ss format."));
    }

    /**
     * Handles unreadable JSON payloads such as invalid enum values.
     *
     * @param exception unreadable message exception
     * @return localized validation error response
     */
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorResource> handleHttpMessageNotReadableException(HttpMessageNotReadableException exception) {
        var message = messageSource.getMessage("error.validation", null, "Request validation failed.", LocaleContextHolder.getLocale());
        return ResponseEntity.badRequest().body(new ErrorResource("VALIDATION_ERROR", message, exception.getMostSpecificCause().getMessage()));
    }

    /**
     * Handles unexpected failures.
     *
     * @param exception unexpected exception
     * @return localized internal error response
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResource> handleException(Exception exception) {
        var message = messageSource.getMessage("error.unexpected", null, "An unexpected error occurred.", LocaleContextHolder.getLocale());
        return ResponseEntity.internalServerError().body(new ErrorResource("UNEXPECTED_ERROR", message, exception.getMessage()));
    }

    private HttpStatus statusFromCode(String code) {
        if (code.endsWith("_NOT_FOUND")) return HttpStatus.NOT_FOUND;
        if (code.endsWith("_CONFLICT")) return HttpStatus.CONFLICT;
        if (code.equals("SUBSCRIPTION_EXPIRED") || code.equals("SUBSCRIPTION_NOT_ELIGIBLE")) return HttpStatus.UNPROCESSABLE_ENTITY;
        return HttpStatus.BAD_REQUEST;
    }
}
