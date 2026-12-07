package org.howard.edu.lsp.finalexam.question2;

/**
 * Defines the common behavior of supported document types.
 */
public interface Document {

    /**
     * Generates the document representation.
     *
     * @return the document generation message
     */
    String generate();
}
