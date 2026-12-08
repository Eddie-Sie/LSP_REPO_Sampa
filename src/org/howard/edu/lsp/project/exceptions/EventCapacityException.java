package org.howard.edu.lsp.project.exceptions;

/**
 * Represents an invalid operation identified as EventCapacityException.
 */
public class EventCapacityException extends RuntimeException {

    /**
     * Creates an exception with a descriptive error message.
     *
     * @param message the reason for the exception
     */
    public EventCapacityException(String message) {
        super(message);
    }
}
