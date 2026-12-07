package org.howard.edu.lsp.finalexam.question2;

/**
 * Creates PDF documents.
 */
public class PDFDocumentGenerator extends DocumentGenerator {

    /**
     * Creates a new PDF document.
     *
     * @return the PDF document
     */
    @Override
    protected Document createDocument() {
        return new PDFDocument();
    }
}
