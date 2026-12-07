package org.howard.edu.lsp.finalexam.question2;

/**
 * Represents a plain text document.
 */
public class TextDocument implements Document {

    /**
     * Generates the text document message.
     *
     * @return the text generation message
     */
    @Override
    public String generate() {
        return "Generating Text document";
    }
}
