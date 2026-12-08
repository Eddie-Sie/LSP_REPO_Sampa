
package org.howard.edu.lsp.project;

import java.time.LocalDateTime;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import org.howard.edu.lsp.project.exceptions.*;

/**
 * Tests registration operations, capacity restrictions,
 * cancellation, and registration queries.
 */
public class RegistrationManagementTest {

    private EventRegistrationService service;
    private LocalDateTime futureDate;

    /**
     * Creates a fresh service, two events, and three attendees
     * before each test.
     */
    @BeforeEach
    public void setUp() {
        service = new EventRegistrationService();
        futureDate = LocalDateTime.now().plusDays(10);

        service.createEvent(UserRole.ADMIN, 
                "E001",
                "Career Fair",
                "University networking event",
                "Blackburn Center",
                futureDate,
                2);

        service.createEvent(UserRole.ADMIN, 
                "E002",
                "Research Symposium",
                "Student research presentations",
                "Cramton Auditorium",
                futureDate,
                5);

        service.createAttendee(
                "A001", "Edward", "Sie",
                "edward@example.com");

        service.createAttendee(
                "A002", "John", "Smith",
                "john@example.com");

        service.createAttendee(
                "A003", "Mary", "Jones",
                "mary@example.com");
    }

    /**
     * Verifies that an attendee can register for an open event.
     */
    @Test
    public void testSuccessfulRegistration() {

        LocalDateTime before = LocalDateTime.now();

        Registration registration =
                service.registerAttendee("A001", "E001");

        LocalDateTime after = LocalDateTime.now();

        assertNotNull(registration);
        assertNotNull(registration.getRegistrationId());
        assertFalse(registration.getRegistrationId().isBlank());

        assertSame(service.getAttendee("A001"),
                registration.getAttendee());

        assertSame(service.getEvent("E001"),
                registration.getEvent());

        assertEquals(RegistrationStatus.ACTIVE,
                registration.getStatus());

        assertNotNull(registration.getTimestamp());

        assertFalse(registration.getTimestamp().isBefore(before));
        assertFalse(registration.getTimestamp().isAfter(after));
    }

    /**
     * Verifies that registration identifiers are unique.
     */
    @Test
    public void testUniqueRegistrationIds() {

        Registration first =
                service.registerAttendee("A001", "E001");

        Registration second =
                service.registerAttendee("A002", "E001");

        assertNotEquals(first.getRegistrationId(),
                second.getRegistrationId());
    }

    /**
     * Verifies that an existing registration can be retrieved.
     */
    @Test
    public void testRetrieveRegistration() {

        Registration registration =
                service.registerAttendee("A001", "E001");

        assertSame(registration,
                service.getRegistration(
                        registration.getRegistrationId()));
    }

    /**
     * Verifies that retrieving a nonexistent registration fails.
     */
    @Test
    public void testRegistrationNotFound() {

        assertThrows(EntityNotFoundException.class, () ->
                service.getRegistration("R999"));
    }

    /**
     * Verifies that a nonexistent attendee cannot register.
     */
    @Test
    public void testRegisterNonexistentAttendee() {

        assertThrows(EntityNotFoundException.class, () ->
                service.registerAttendee("A999", "E001"));

        assertTrue(
                service.getAttendeesForEvent("E001").isEmpty());
    }

    /**
     * Verifies that registration for a nonexistent event fails.
     */
    @Test
    public void testRegisterNonexistentEvent() {

        assertThrows(EntityNotFoundException.class, () ->
                service.registerAttendee("A001", "E999"));

        assertTrue(
                service.getEventsForAttendee("A001").isEmpty());
    }

    /**
     * Verifies that duplicate registrations are rejected.
     */
    @Test
    public void testDuplicateRegistration() {

        service.registerAttendee("A001", "E001");

        assertThrows(DuplicateRegistrationException.class, () ->
                service.registerAttendee("A001", "E001"));

        assertEquals(1,
                service.getAttendeesForEvent("E001").size());
    }

    /**
     * Verifies that an attendee can register for different events.
     */
    @Test
    public void testRegisterForMultipleEvents() {

        service.registerAttendee("A001", "E001");
        service.registerAttendee("A001", "E002");

        assertEquals(2,
                service.getEventsForAttendee("A001").size());
    }

    /**
     * Verifies that registration is allowed up to maximum capacity.
     */
    @Test
    public void testExactEventCapacity() {

        service.registerAttendee("A001", "E001");
        service.registerAttendee("A002", "E001");

        assertEquals(2,
                service.getAttendeesForEvent("E001").size());

        assertEquals(2,
                service.getEvent("E001").getCapacity());
    }

    /**
     * Verifies that event capacity cannot be exceeded.
     */
    @Test
    public void testEventCapacityExceeded() {

        service.registerAttendee("A001", "E001");
        service.registerAttendee("A002", "E001");

        assertThrows(EventCapacityException.class, () ->
                service.registerAttendee("A003", "E001"));

        assertEquals(2,
                service.getAttendeesForEvent("E001").size());

        assertTrue(
                service.getEventsForAttendee("A003").isEmpty());
    }

    /**
     * Verifies that a zero-capacity event rejects registrations.
     */
    @Test
    public void testZeroCapacityRegistration() {

        service.createEvent(UserRole.ADMIN, 
                "E003",
                "Restricted Event",
                "Event with no available capacity",
                "Howard University",
                futureDate,
                0);

        assertThrows(EventCapacityException.class, () ->
                service.registerAttendee("A001", "E003"));

        assertTrue(
                service.getAttendeesForEvent("E003").isEmpty());
    }

    /**
     * Verifies that closed events reject new registrations.
     */
    @Test
    public void testRegistrationForClosedEvent() {

        service.closeEvent("E001");

        assertThrows(InvalidOperationException.class, () ->
                service.registerAttendee("A001", "E001"));

        assertTrue(
                service.getAttendeesForEvent("E001").isEmpty());
    }

    /**
     * Verifies that canceled events reject new registrations.
     */
    @Test
    public void testRegistrationForCanceledEvent() {

        service.cancelEvent("E001");

        assertThrows(InvalidOperationException.class, () ->
                service.registerAttendee("A001", "E001"));

        assertTrue(
                service.getAttendeesForEvent("E001").isEmpty());
    }

    /**
     * Verifies that an existing registration can be canceled.
     */
    @Test
    public void testCancelRegistration() {

        Registration registration =
                service.registerAttendee("A001", "E001");

        service.cancelRegistration(
                registration.getRegistrationId());

        assertEquals(RegistrationStatus.CANCELED,
                registration.getStatus());

        assertSame(registration,
                service.getRegistration(
                        registration.getRegistrationId()));
    }

    /**
     * Verifies that canceling a nonexistent registration fails.
     */
    @Test
    public void testCancelNonexistentRegistration() {

        assertThrows(EntityNotFoundException.class, () ->
                service.cancelRegistration("R999"));
    }

    /**
     * Verifies that cancellation releases capacity for
     * another attendee.
     */
    @Test
    public void testCancellationReleasesCapacity() {

        Registration first =
                service.registerAttendee("A001", "E001");

        service.registerAttendee("A002", "E001");

        assertThrows(EventCapacityException.class, () ->
                service.registerAttendee("A003", "E001"));

        service.cancelRegistration(first.getRegistrationId());

        Registration third =
                service.registerAttendee("A003", "E001");

        assertEquals(RegistrationStatus.ACTIVE,
                third.getStatus());

        assertEquals(RegistrationStatus.CANCELED,
                first.getStatus());

        assertEquals(2,
                service.getAttendeesForEvent("E001").size());
    }

    /**
     * Verifies that a previous registration prevents
     * re-registration after cancellation under the current policy.
     */
    @Test
    public void testRegistrationAfterCancellation() {

        Registration registration =
                service.registerAttendee("A001", "E001");

        service.cancelRegistration(
                registration.getRegistrationId());

        assertThrows(DuplicateRegistrationException.class, () ->
                service.registerAttendee("A001", "E001"));
    }

    /**
     * Verifies that attendees registered for an event
     * can be retrieved.
     */
    @Test
    public void testGetAttendeesForEvent() {

        service.registerAttendee("A001", "E001");
        service.registerAttendee("A002", "E001");
        service.registerAttendee("A003", "E002");

        List<Attendee> attendees =
                service.getAttendeesForEvent("E001");

        assertEquals(2, attendees.size());

        assertTrue(attendees.contains(
                service.getAttendee("A001")));

        assertTrue(attendees.contains(
                service.getAttendee("A002")));

        assertFalse(attendees.contains(
                service.getAttendee("A003")));
    }

    /**
     * Verifies that events registered for by an attendee
     * can be retrieved.
     */
    @Test
    public void testGetEventsForAttendee() {

        service.registerAttendee("A001", "E001");
        service.registerAttendee("A001", "E002");

        List<Event> events =
                service.getEventsForAttendee("A001");

        assertEquals(2, events.size());

        assertTrue(events.contains(
                service.getEvent("E001")));

        assertTrue(events.contains(
                service.getEvent("E002")));
    }

    /**
     * Verifies that canceled registrations are excluded
     * from attendee queries.
     */
    @Test
    public void testCanceledRegistrationExcludedFromAttendees() {

        Registration registration =
                service.registerAttendee("A001", "E001");

        service.registerAttendee("A002", "E001");

        service.cancelRegistration(
                registration.getRegistrationId());

        List<Attendee> attendees =
                service.getAttendeesForEvent("E001");

        assertEquals(1, attendees.size());

        assertFalse(attendees.contains(
                service.getAttendee("A001")));

        assertTrue(attendees.contains(
                service.getAttendee("A002")));
    }

    /**
     * Verifies that canceled registrations are excluded
     * from event queries.
     */
    @Test
    public void testCanceledRegistrationExcludedFromEvents() {

        Registration registration =
                service.registerAttendee("A001", "E001");

        service.registerAttendee("A001", "E002");

        service.cancelRegistration(
                registration.getRegistrationId());

        List<Event> events =
                service.getEventsForAttendee("A001");

        assertEquals(1, events.size());

        assertFalse(events.contains(
                service.getEvent("E001")));

        assertTrue(events.contains(
                service.getEvent("E002")));
    }

    /**
     * Verifies that an event without registrations
     * returns an empty attendee list.
     */
    @Test
    public void testEventWithoutRegistrations() {

        assertTrue(
                service.getAttendeesForEvent("E001").isEmpty());
    }

    /**
     * Verifies that an attendee without registrations
     * returns an empty event list.
     */
    @Test
    public void testAttendeeWithoutRegistrations() {

        assertTrue(
                service.getEventsForAttendee("A001").isEmpty());
    }

    /**
     * Verifies that querying a nonexistent event fails.
     */
    @Test
    public void testQueryNonexistentEvent() {

        assertThrows(EntityNotFoundException.class, () ->
                service.getAttendeesForEvent("E999"));
    }

    /**
     * Verifies that querying a nonexistent attendee fails.
     */
    @Test
    public void testQueryNonexistentAttendee() {

        assertThrows(EntityNotFoundException.class, () ->
                service.getEventsForAttendee("A999"));
    }

    /**
     * Verifies that event capacity cannot be reduced below
     * the number of active registrations.
     */
    @Test
    public void testReduceCapacityBelowActiveRegistrations() {

        service.registerAttendee("A001", "E001");
        service.registerAttendee("A002", "E001");

        assertThrows(InvalidOperationException.class, () ->
                service.updateEvent(
                        "E001",
                        "Career Fair",
                        "Updated description",
                        "Blackburn Center",
                        futureDate,
                        1));

        assertEquals(2,
                service.getEvent("E001").getCapacity());

        assertEquals(2,
                service.getAttendeesForEvent("E001").size());
    }

    /**
     * Verifies that increasing event capacity allows
     * additional registrations.
     */
    @Test
    public void testIncreaseEventCapacity() {

        service.registerAttendee("A001", "E001");
        service.registerAttendee("A002", "E001");

        service.updateEvent(
                "E001",
                "Career Fair",
                "Updated description",
                "Blackburn Center",
                futureDate,
                3);

        service.registerAttendee("A003", "E001");

        assertEquals(3,
                service.getEvent("E001").getCapacity());

        assertEquals(3,
                service.getAttendeesForEvent("E001").size());
    }

    /**
     * Verifies that closing an event preserves
     * existing registrations.
     */
    @Test
    public void testClosingEventPreservesRegistrations() {

        Registration registration =
                service.registerAttendee("A001", "E001");

        service.closeEvent("E001");

        assertEquals(EventStatus.CLOSED,
                service.getEvent("E001").getStatus());

        assertEquals(RegistrationStatus.ACTIVE,
                registration.getStatus());

        assertEquals(1,
                service.getAttendeesForEvent("E001").size());
    }
}
