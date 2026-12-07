package org.howard.edu.lsp.finalexam.question2;

/**
 * Maintains a single application-wide count of generated documents.
 */
public final class DocumentRegistry {

    private static final DocumentRegistry INSTANCE =
            new DocumentRegistry();

    private int documentCount = 0;

    /**
     * Prevents external creation of additional registry instances.
     */
    private DocumentRegistry() {
    }

    /**
     * Returns the shared document registry.
     *
     * @return the single registry instance
     */
    public static DocumentRegistry getInstance() {
        return INSTANCE;
    }

    /**
     * Records one successfully generated document.
     */
    public synchronized void recordDocument() {
        documentCount++;
    }

    /**
     * Returns the total number of generated documents.
     *
     * @return the application-wide document count
     */
    public synchronized int getDocumentCount() {
        return documentCount;
    }
}
