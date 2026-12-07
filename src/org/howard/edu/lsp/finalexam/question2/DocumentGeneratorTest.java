package org.howard.edu.lsp.finalexam.question2;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests document generation and shared registry behavior.
 */
public class DocumentGeneratorTest {

    /** Verifies generating PDF produces the expected message. */
    @Test void testPDFGeneration() {
        DocumentGenerator generator = new PDFDocumentGenerator();
        String result = generator.generate();
        assertEquals("Generating PDF document", result);
    }

    /** Verifies generating Word produces the expected message. */
    @Test void testWordGeneration() {
        DocumentGenerator generator = new WordDocumentGenerator();
        String result = generator.generate();
        assertEquals("Generating Word document", result);
    }

    /** Verifies generating Text produces the expected message. */
    @Test void testTextGeneration() {
        DocumentGenerator generator = new TextDocumentGenerator();
        String result = generator.generate();
        assertEquals("Generating Text document", result);
    }

    /** Verifies repeated requests for the registry return the same object. */
    @Test void testSharedRegistryIdentity() {
        DocumentRegistry registry1 = DocumentRegistry.getInstance();
        DocumentRegistry registry2 = DocumentRegistry.getInstance();
        assertNotNull(registry1);
        assertSame(registry1, registry2);
    }

    /** Verifies three documents through different generators increment
     * the shared count by exactly three. Do not assume initial count zero. */
    @Test void testApplicationWideDocumentCount() {
        DocumentGenerator pdf = new PDFDocumentGenerator();
        DocumentGenerator word = new WordDocumentGenerator();
        DocumentGenerator text = new TextDocumentGenerator();

        int initialCount = pdf.getDocumentCount();

        pdf.generate();
        word.generate();
        text.generate();

        int finalCount = text.getDocumentCount();

        assertEquals(3, finalCount - initialCount);
        assertEquals(finalCount, pdf.getDocumentCount());
        assertEquals(finalCount, word.getDocumentCount());
    }
}
