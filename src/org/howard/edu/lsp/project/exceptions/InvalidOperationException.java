package org.howard.edu.lsp.project.exceptions;

/**
 * Represents an invalid operation identified as InvalidOperationException.
 */
public class InvalidOperationException extends RuntimeException {

    /**
     * Creates an exception with a descriptive error message.
     *
     * @param message the reason for the exception
     */
    public InvalidOperationException(String message) {
        super(message);
    }
}
