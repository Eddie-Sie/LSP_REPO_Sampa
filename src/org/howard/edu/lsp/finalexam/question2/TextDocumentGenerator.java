package org.howard.edu.lsp.finalexam.question2;

/**
 * Creates plain text documents.
 */
public class TextDocumentGenerator extends DocumentGenerator {

    /**
     * Creates a new text document.
     *
     * @return the text document
     */
    @Override
    protected Document createDocument() {
        return new TextDocument();
    }
}
