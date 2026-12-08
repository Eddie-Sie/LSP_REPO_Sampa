package org.howard.edu.lsp.project.exceptions;

/**
 * Represents an invalid operation identified as DuplicateIdException.
 */
public class DuplicateIdException extends RuntimeException {

    /**
     * Creates an exception with a descriptive error message.
     *
     * @param message the reason for the exception
     */
    public DuplicateIdException(String message) {
        super(message);
    }
}
