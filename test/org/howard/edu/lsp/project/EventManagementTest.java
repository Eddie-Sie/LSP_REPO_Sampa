
package org.howard.edu.lsp.project;

import java.time.LocalDateTime;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import org.howard.edu.lsp.project.EventRegistrationService;
import org.howard.edu.lsp.project.EventStatus;
import org.howard.edu.lsp.project.UserRole;
import org.howard.edu.lsp.project.exceptions.*;

/**
 * Tests event management operations and business rules.
 */
public class EventManagementTest {

    private EventRegistrationService service;
    private LocalDateTime futureDate;

    /**
     * Initializes a fresh registration service before each test.
     */
    @BeforeEach
    public void setUp() {
        service = new EventRegistrationService();
        futureDate = LocalDateTime.now().plusDays(10);
    }

    /**
     * Creates a sample event for testing.
     *
     * @return the sample event
     */
    private Event createSampleEvent() {
        return service.createEvent(UserRole.ADMIN, 
                "E001",
                "Career Fair",
                "University career networking event",
                "Blackburn Center",
                futureDate,
                50);
    }

    /**
     * Verifies that an event is created with the correct information.
     */
    @Test
    public void testCreateEvent() {
        Event event = createSampleEvent();

        assertEquals("E001", event.getEventId());
        assertEquals("Career Fair", event.getName());
        assertEquals("University career networking event",
                event.getDescription());
        assertEquals("Blackburn Center", event.getLocation());
        assertEquals(futureDate, event.getDateTime());
        assertEquals(50, event.getCapacity());
        assertEquals(EventStatus.OPEN, event.getStatus());
    }

    /**
     * Verifies that an existing event can be retrieved.
     */
    @Test
    public void testRetrieveEvent() {
        Event event = createSampleEvent();

        assertSame(event, service.getEvent("E001"));
    }

    /**
     * Verifies that duplicate event identifiers are rejected.
     */
    @Test
    public void testDuplicateEventId() {
        Event original = createSampleEvent();

        assertThrows(DuplicateIdException.class, () ->
                service.createEvent(UserRole.ADMIN, 
                        "E001",
                        "Another Event",
                        "Another description",
                        "Howard University",
                        futureDate,
                        20));

        assertSame(original, service.getEvent("E001"));
    }

    /**
     * Verifies that retrieving a nonexistent event fails.
     */
    @Test
    public void testEventNotFound() {
        assertThrows(EntityNotFoundException.class, () ->
                service.getEvent("E999"));
    }

    /**
     * Verifies that event information can be updated
     * before the scheduled event date.
     */
    @Test
    public void testUpdateEventBeforeDate() {
        createSampleEvent();

        LocalDateTime updatedDate = futureDate.plusDays(2);

        service.updateEvent(
                "E001",
                "Updated Career Fair",
                "Updated description",
                "Cramton Auditorium",
                updatedDate,
                100);

        Event event = service.getEvent("E001");

        assertEquals("E001", event.getEventId());
        assertEquals("Updated Career Fair", event.getName());
        assertEquals("Updated description",
                event.getDescription());
        assertEquals("Cramton Auditorium", event.getLocation());
        assertEquals(updatedDate, event.getDateTime());
        assertEquals(100, event.getCapacity());
        assertEquals(EventStatus.OPEN, event.getStatus());
    }

    /**
     * Verifies that past events cannot be modified.
     */
    @Test
    public void testUpdateEventAfterDate() {
        Event event = service.createEvent(UserRole.ADMIN, 
                "E002",
                "Past Event",
                "An event that already occurred",
                "Blackburn Center",
                LocalDateTime.now().minusDays(1),
                30);

        assertThrows(InvalidOperationException.class, () ->
                service.updateEvent(
                        "E002",
                        "Updated Event",
                        "Updated description",
                        "New Location",
                        futureDate,
                        50));

        assertEquals("Past Event", event.getName());
        assertEquals(30, event.getCapacity());
    }

    /**
     * Verifies that a nonexistent event cannot be updated.
     */
    @Test
    public void testUpdateNonexistentEvent() {
        assertThrows(EntityNotFoundException.class, () ->
                service.updateEvent(
                        "E999",
                        "Updated Event",
                        "Updated description",
                        "New Location",
                        futureDate,
                        50));
    }

    /**
     * Verifies that an event can be closed.
     */
    @Test
    public void testCloseEvent() {
        createSampleEvent();

        service.closeEvent("E001");

        assertEquals(EventStatus.CLOSED,
                service.getEvent("E001").getStatus());
    }

    /**
     * Verifies that closing a nonexistent event fails.
     */
    @Test
    public void testCloseNonexistentEvent() {
        assertThrows(EntityNotFoundException.class, () ->
                service.closeEvent("E999"));
    }

    /**
     * Verifies that an event can be canceled.
     */
    @Test
    public void testCancelEvent() {
        createSampleEvent();

        service.cancelEvent("E001");

        assertEquals(EventStatus.CANCELED,
                service.getEvent("E001").getStatus());
    }

    /**
     * Verifies that canceling a nonexistent event fails.
     */
    @Test
    public void testCancelNonexistentEvent() {
        assertThrows(EntityNotFoundException.class, () ->
                service.cancelEvent("E999"));
    }

    /**
     * Verifies that a canceled event cannot be closed.
     */
    @Test
    public void testCloseCanceledEvent() {
        createSampleEvent();
        service.cancelEvent("E001");

        assertThrows(InvalidOperationException.class, () ->
                service.closeEvent("E001"));

        assertEquals(EventStatus.CANCELED,
                service.getEvent("E001").getStatus());
    }

    /**
     * Verifies that negative event capacity is rejected.
     */
    @Test
    public void testNegativeCapacity() {
        assertThrows(InvalidOperationException.class, () ->
                service.createEvent(UserRole.ADMIN, 
                        "E001",
                        "Career Fair",
                        "Description",
                        "Blackburn Center",
                        futureDate,
                        -1));
    }

    /**
     * Verifies that a zero-capacity event can be created.
     */
    @Test
    public void testZeroCapacity() {
        Event event = service.createEvent(UserRole.ADMIN, 
                "E001",
                "Career Fair",
                "Description",
                "Blackburn Center",
                futureDate,
                0);

        assertEquals(0, event.getCapacity());
    }

    /**
     * Verifies that an empty event identifier is rejected.
     */
    @Test
    public void testEmptyEventId() {
        assertThrows(InvalidOperationException.class, () ->
                service.createEvent(UserRole.ADMIN, 
                        "",
                        "Career Fair",
                        "Description",
                        "Blackburn Center",
                        futureDate,
                        50));
    }

    /**
     * Verifies that an empty event name is rejected.
     */
    @Test
    public void testEmptyEventName() {
        assertThrows(InvalidOperationException.class, () ->
                service.createEvent(UserRole.ADMIN, 
                        "E001",
                        "",
                        "Description",
                        "Blackburn Center",
                        futureDate,
                        50));
    }

    /**
     * Verifies that a missing event date is rejected.
     */
    @Test
    public void testNullEventDate() {
        assertThrows(InvalidOperationException.class, () ->
                service.createEvent(UserRole.ADMIN, 
                        "E001",
                        "Career Fair",
                        "Description",
                        "Blackburn Center",
                        null,
                        50));
    }

    /**
     * Verifies that an invalid update does not modify an event.
     */
    @Test
    public void testInvalidEventUpdate() {
        Event event = createSampleEvent();

        assertThrows(InvalidOperationException.class, () ->
                service.updateEvent(
                        "E001",
                        "Updated Event",
                        "Updated description",
                        "New Location",
                        futureDate,
                        -10));

        assertEquals("Career Fair", event.getName());
        assertEquals(50, event.getCapacity());
    }





    /**
     * Verifies that administrators can create events.
     */
    @Test
    public void testAuthorizedEventCreation() {

        Event event = service.createEvent(
                UserRole.ADMIN,
                "E010",
                "Authorized Event",
                "Test description",
                "Blackburn Center",
                futureDate,
                50);

        assertNotNull(event);
        assertEquals("E010", event.getEventId());
        assertEquals(EventStatus.OPEN, event.getStatus());
    }

    /**
     * Verifies that regular attendees cannot create events.
     */
    @Test
    public void testUnauthorizedEventCreation() {

        assertThrows(UnauthorizedAccessException.class, () ->
                service.createEvent(
                        UserRole.ATTENDEE,
                        "E010",
                        "Unauthorized Event",
                        "Test description",
                        "Blackburn Center",
                        futureDate,
                        50));

        assertThrows(EntityNotFoundException.class, () ->
                service.getEvent("E010"));
    }

    /**
     * Verifies that a missing user role is denied access.
     */
    @Test
    public void testNullRoleEventCreation() {

        assertThrows(UnauthorizedAccessException.class, () ->
                service.createEvent(
                        null,
                        "E010",
                        "Unauthorized Event",
                        "Test description",
                        "Blackburn Center",
                        futureDate,
                        50));

        assertThrows(EntityNotFoundException.class, () ->
                service.getEvent("E010"));
    }

}
