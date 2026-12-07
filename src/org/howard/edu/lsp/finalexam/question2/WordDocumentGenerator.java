package org.howard.edu.lsp.finalexam.question2;

/**
 * Creates Word documents.
 */
public class WordDocumentGenerator extends DocumentGenerator {

    /**
     * Creates a new Word document.
     *
     * @return the Word document
     */
    @Override
    protected Document createDocument() {
        return new WordDocument();
    }
}
