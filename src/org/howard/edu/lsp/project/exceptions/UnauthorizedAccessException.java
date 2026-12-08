
package org.howard.edu.lsp.project.exceptions;

/**
 * Indicates that a user does not have permission
 * to perform a requested operation.
 */
public class UnauthorizedAccessException extends RuntimeException {

    /**
     * Creates an exception with a descriptive error message.
     *
     * @param message the reason access was denied
     */
    public UnauthorizedAccessException(String message) {
        super(message);
    }
}
