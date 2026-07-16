package com.toyota.connected.platform.u000000000.shared.domain.model.valueobjects;

import java.time.LocalDate;

/**
 * Immutable value object that represents the service period for a subscription.
 *
 * @param startDate first date covered by the service
 * @param endDate last date covered by the service
 * @author Sebastian
 */
public record Period(LocalDate startDate, LocalDate endDate) {

    /**
     * Creates a valid service period.
     *
     * @param startDate first date covered by the service
     * @param endDate last date covered by the service
     */
    public Period {
        if (startDate == null) {
            throw new IllegalArgumentException("Start date is required.");
        }
        if (endDate == null) {
            throw new IllegalArgumentException("End date is required.");
        }
        if (endDate.isBefore(startDate)) {
            throw new IllegalArgumentException("End date cannot be before start date.");
        }
    }

    /**
     * Indicates whether a date belongs to this period.
     *
     * @param date date to evaluate
     * @return true when the date is inside the inclusive period
     */
    public boolean includes(LocalDate date) {
        return !date.isBefore(startDate) && !date.isAfter(endDate);
    }
}
