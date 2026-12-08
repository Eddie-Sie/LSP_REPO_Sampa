
package org.howard.edu.lsp.project;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import org.howard.edu.lsp.project.exceptions.*;

/**
 * Tests attendee creation, retrieval, and validation.
 */
public class AttendeeManagementTest {

    private EventRegistrationService service;

    /**
     * Initializes a fresh service before each test.
     */
    @BeforeEach
    public void setUp() {
        service = new EventRegistrationService();
    }

    /**
     * Creates a sample attendee for testing.
     *
     * @return the sample attendee
     */
    private Attendee createSampleAttendee() {
        return service.createAttendee(
                "A001",
                "Edward",
                "Sie",
                "edward@example.com");
    }

    /**
     * Verifies that attendee information is stored correctly.
     */
    @Test
    public void testCreateAttendee() {
        Attendee attendee = createSampleAttendee();

        assertEquals("A001", attendee.getAttendeeId());
        assertEquals("Edward", attendee.getFirstName());
        assertEquals("Sie", attendee.getLastName());
        assertEquals("edward@example.com", attendee.getEmail());
    }

    /**
     * Verifies that an existing attendee can be retrieved.
     */
    @Test
    public void testRetrieveAttendee() {
        Attendee attendee = createSampleAttendee();

        assertSame(attendee, service.getAttendee("A001"));
    }

    /**
     * Verifies that duplicate attendee identifiers are rejected.
     */
    @Test
    public void testDuplicateAttendeeId() {
        Attendee original = createSampleAttendee();

        assertThrows(DuplicateIdException.class, () ->
                service.createAttendee(
                        "A001",
                        "John",
                        "Smith",
                        "john@example.com"));

        assertSame(original, service.getAttendee("A001"));
    }

    /**
     * Verifies that retrieving a nonexistent attendee fails.
     */
    @Test
    public void testAttendeeNotFound() {
        assertThrows(EntityNotFoundException.class, () ->
                service.getAttendee("A999"));
    }

    /**
     * Verifies that an empty attendee identifier is rejected.
     */
    @Test
    public void testEmptyAttendeeId() {
        assertThrows(InvalidOperationException.class, () ->
                service.createAttendee(
                        "",
                        "Edward",
                        "Sie",
                        "edward@example.com"));
    }

    /**
     * Verifies that a null attendee identifier is rejected.
     */
    @Test
    public void testNullAttendeeId() {
        assertThrows(InvalidOperationException.class, () ->
                service.createAttendee(
                        null,
                        "Edward",
                        "Sie",
                        "edward@example.com"));
    }

    /**
     * Verifies that a missing first name is rejected.
     */
    @Test
    public void testMissingFirstName() {
        assertThrows(InvalidOperationException.class, () ->
                service.createAttendee(
                        "A001",
                        "",
                        "Sie",
                        "edward@example.com"));
    }

    /**
     * Verifies that a missing last name is rejected.
     */
    @Test
    public void testMissingLastName() {
        assertThrows(InvalidOperationException.class, () ->
                service.createAttendee(
                        "A001",
                        "Edward",
                        "",
                        "edward@example.com"));
    }

    /**
     * Verifies that a missing email address is rejected.
     */
    @Test
    public void testMissingEmail() {
        assertThrows(InvalidOperationException.class, () ->
                service.createAttendee(
                        "A001",
                        "Edward",
                        "Sie",
                        ""));
    }

    /**
     * Verifies that multiple attendees can be stored independently.
     */
    @Test
    public void testMultipleAttendees() {
        Attendee first = createSampleAttendee();

        Attendee second = service.createAttendee(
                "A002",
                "John",
                "Smith",
                "john@example.com");

        assertSame(first, service.getAttendee("A001"));
        assertSame(second, service.getAttendee("A002"));
        assertNotEquals(first.getAttendeeId(),
                second.getAttendeeId());
    }
}
