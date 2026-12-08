package org.howard.edu.lsp.project.exceptions;

/**
 * Represents an invalid operation identified as EntityNotFoundException.
 */
public class EntityNotFoundException extends RuntimeException {

    /**
     * Creates an exception with a descriptive error message.
     *
     * @param message the reason for the exception
     */
    public EntityNotFoundException(String message) {
        super(message);
    }
}
