package org.howard.edu.lsp.project.exceptions;

/**
 * Represents an invalid operation identified as DuplicateRegistrationException.
 */
public class DuplicateRegistrationException extends RuntimeException {

    /**
     * Creates an exception with a descriptive error message.
     *
     * @param message the reason for the exception
     */
    public DuplicateRegistrationException(String message) {
        super(message);
    }
}
