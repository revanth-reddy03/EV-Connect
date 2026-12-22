package com.evconnect.co3.state;

/**
 * CO-3: Explicit state machine replacing multiple error-prone boolean flags
 * (isBooked, isCharging, isCompleted, isCancelled).
 */
public enum BookingState {
    REQUESTED,
    CONFIRMED,
    CHARGING,
    COMPLETED,
    CANCELLED;

    public BookingState transitionTo(BookingState next) {
        boolean valid = switch (this) {
            case REQUESTED -> next == CONFIRMED || next == CANCELLED;
            case CONFIRMED -> next == CHARGING || next == CANCELLED;
            case CHARGING -> next == COMPLETED;
            case COMPLETED, CANCELLED -> false;
        };
        if (!valid) {
            throw new IllegalStateException("Invalid booking state transition: " + this + " -> " + next);
        }
        return next;
    }
}
