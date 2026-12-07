package org.howard.edu.lsp.finalexam.question2;

/**
 * Defines the common document generation workflow.
 */
public abstract class DocumentGenerator {

    private final DocumentRegistry registry =
            DocumentRegistry.getInstance();

    /**
     * Creates the document associated with this generator.
     *
     * @return the document to generate
     */
    protected abstract Document createDocument();

    /**
     * Generates a document and records successful generation.
     *
     * @return the document generation message
     */
    public final String generate() {
        Document document = createDocument();
        String result = document.generate();
        registry.recordDocument();
        return result;
    }

    /**
     * Returns the application-wide document count.
     *
     * @return the total number of generated documents
     */
    public int getDocumentCount() {
        return registry.getDocumentCount();
    }
}
