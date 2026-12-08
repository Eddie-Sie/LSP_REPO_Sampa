
package org.howard.edu.lsp.project;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.howard.edu.lsp.project.exceptions.*;

/**
 * Manages university events, attendees, and registrations.
 * Enforces the business rules of the registration system.
 */
public class EventRegistrationService {

    /**
     * Creates an event registration service with empty storage.
     */
    public EventRegistrationService() {
    }


    /** Stores events by their unique identifiers. */
    private final Map<String, Event> events = new HashMap<>();

    /** Stores attendees by their unique identifiers. */
    private final Map<String, Attendee> attendees = new HashMap<>();

    /** Stores registrations by their unique identifiers. */
    private final Map<String, Registration> registrations =
            new HashMap<>();

    /**
     * Creates and stores a new university event.
     *
     * @param eventId the unique event identifier
     * @param name the event name
     * @param description the event description
     * @param location the event location
     * @param dateTime the scheduled date and time
     * @param capacity the maximum attendee capacity
     * @return the newly created event
     * @throws DuplicateIdException if the event ID already exists
     * @throws InvalidOperationException if event details are invalid
     */

    /**
     * Creates and stores a new university event.
     * Only authorized administrators may create events.
     *
     * @param role the trusted role of the requesting user
     * @param eventId the unique event identifier
     * @param name the event name
     * @param description the event description
     * @param location the event location
     * @param dateTime the scheduled date and time
     * @param capacity the maximum attendee capacity
     * @return the newly created event
     * @throws UnauthorizedAccessException if the user is unauthorized
     * @throws DuplicateIdException if the event ID already exists
     * @throws InvalidOperationException if event details are invalid
     */
    public Event createEvent(UserRole role,
                             String eventId, String name,
                             String description, String location,
                             LocalDateTime dateTime, int capacity) {

        if (role != UserRole.ADMIN) {
            throw new UnauthorizedAccessException(
                    "Only administrators can create events.");
        }

        validateRequiredText(eventId, "Event ID");
        validateEventDetails(name, description, location,
                dateTime, capacity);

        if (events.containsKey(eventId)) {
            throw new DuplicateIdException(
                    "Event ID already exists: " + eventId);
        }

        Event event = new Event(eventId, name, description,
                location, dateTime, capacity);

        events.put(eventId, event);

        return event;
    }


    /**
     * Retrieves an event using its unique identifier.
     *
     * @param eventId the event identifier
     * @return the matching event
     * @throws EntityNotFoundException if the event does not exist
     */
    public Event getEvent(String eventId) {

        Event event = events.get(eventId);

        if (event == null) {
            throw new EntityNotFoundException(
                    "Event not found: " + eventId);
        }

        return event;
    }

    /**
     * Updates event information before the scheduled event date.
     *
     * @param eventId the event identifier
     * @param name the updated event name
     * @param description the updated description
     * @param location the updated location
     * @param dateTime the updated date and time
     * @param capacity the updated maximum capacity
     * @throws EntityNotFoundException if the event does not exist
     * @throws InvalidOperationException if the update is invalid
     */
    public void updateEvent(String eventId, String name,
                            String description, String location,
                            LocalDateTime dateTime, int capacity) {

        Event event = getEvent(eventId);

        validateEventDetails(name, description, location,
                dateTime, capacity);

        if (!LocalDateTime.now().isBefore(event.getDateTime())) {
            throw new InvalidOperationException(
                    "Event information cannot be modified "
                    + "on or after the event start time.");
        }

        if (capacity < countActiveRegistrations(eventId)) {
            throw new InvalidOperationException(
                    "Capacity cannot be less than the "
                    + "number of active registrations.");
        }

        event.updateDetails(name, description, location,
                dateTime, capacity);
    }

    /**
     * Closes an event to additional registrations.
     *
     * @param eventId the event identifier
     * @throws EntityNotFoundException if the event does not exist
     * @throws InvalidOperationException if the event is canceled
     */
    public void closeEvent(String eventId) {

        Event event = getEvent(eventId);

        if (event.getStatus() == EventStatus.CANCELED) {
            throw new InvalidOperationException(
                    "A canceled event cannot be closed.");
        }

        event.setStatus(EventStatus.CLOSED);
    }

    /**
     * Cancels an event and prevents further registrations.
     *
     * @param eventId the event identifier
     * @throws EntityNotFoundException if the event does not exist
     */
    public void cancelEvent(String eventId) {

        Event event = getEvent(eventId);

        event.setStatus(EventStatus.CANCELED);
    }

    /**
     * Creates and stores a new attendee record.
     *
     * @param attendeeId the unique attendee identifier
     * @param firstName the attendee's first name
     * @param lastName the attendee's last name
     * @param email the attendee's email address
     * @return the newly created attendee
     * @throws DuplicateIdException if the attendee ID already exists
     * @throws InvalidOperationException if attendee details are invalid
     */
    public Attendee createAttendee(String attendeeId,
                                   String firstName,
                                   String lastName,
                                   String email) {

        validateRequiredText(attendeeId, "Attendee ID");
        validateRequiredText(firstName, "First name");
        validateRequiredText(lastName, "Last name");
        validateRequiredText(email, "Email address");

        if (attendees.containsKey(attendeeId)) {
            throw new DuplicateIdException(
                    "Attendee ID already exists: " + attendeeId);
        }

        Attendee attendee = new Attendee(
                attendeeId, firstName, lastName, email);

        attendees.put(attendeeId, attendee);

        return attendee;
    }

    /**
     * Retrieves an attendee using their unique identifier.
     *
     * @param attendeeId the attendee identifier
     * @return the matching attendee
     * @throws EntityNotFoundException if the attendee does not exist
     */
    public Attendee getAttendee(String attendeeId) {

        Attendee attendee = attendees.get(attendeeId);

        if (attendee == null) {
            throw new EntityNotFoundException(
                    "Attendee not found: " + attendeeId);
        }

        return attendee;
    }

    /**
     * Registers an existing attendee for an existing event.
     *
     * @param attendeeId the attendee identifier
     * @param eventId the event identifier
     * @return the newly created registration
     * @throws EntityNotFoundException if either entity does not exist
     * @throws InvalidOperationException if the event is not open
     * @throws DuplicateRegistrationException if the attendee
     *         has already registered for the event
     * @throws EventCapacityException if the event is full
     */
    public Registration registerAttendee(String attendeeId,
                                         String eventId) {

        Attendee attendee = getAttendee(attendeeId);
        Event event = getEvent(eventId);

        if (event.getStatus() != EventStatus.OPEN) {
            throw new InvalidOperationException(
                    "Event is not accepting registrations.");
        }

        for (Registration registration : registrations.values()) {

            if (registration.getAttendee().getAttendeeId()
                    .equals(attendeeId)
                    && registration.getEvent().getEventId()
                    .equals(eventId)) {

                throw new DuplicateRegistrationException(
                        "Attendee has already registered "
                        + "for this event.");
            }
        }

        if (countActiveRegistrations(eventId)
                >= event.getCapacity()) {

            throw new EventCapacityException(
                    "Event has reached maximum capacity.");
        }

        String registrationId = UUID.randomUUID().toString();

        Registration registration = new Registration(
                registrationId,
                attendee,
                event,
                LocalDateTime.now());

        registrations.put(registrationId, registration);

        return registration;
    }

    /**
     * Retrieves a registration using its unique identifier.
     *
     * @param registrationId the registration identifier
     * @return the matching registration
     * @throws EntityNotFoundException if the registration
     *         does not exist
     */
    public Registration getRegistration(String registrationId) {

        Registration registration =
                registrations.get(registrationId);

        if (registration == null) {
            throw new EntityNotFoundException(
                    "Registration not found: " + registrationId);
        }

        return registration;
    }

    /**
     * Cancels an existing registration and releases its capacity.
     *
     * @param registrationId the registration identifier
     * @throws EntityNotFoundException if the registration
     *         does not exist
     */
    public void cancelRegistration(String registrationId) {

        Registration registration =
                getRegistration(registrationId);

        registration.cancel();
    }

    /**
     * Returns attendees with active registrations for an event.
     *
     * @param eventId the event identifier
     * @return a list of registered attendees
     * @throws EntityNotFoundException if the event does not exist
     */
    public List<Attendee> getAttendeesForEvent(String eventId) {

        getEvent(eventId);

        List<Attendee> result = new ArrayList<>();

        for (Registration registration : registrations.values()) {

            if (registration.getEvent().getEventId()
                    .equals(eventId)
                    && registration.getStatus()
                    == RegistrationStatus.ACTIVE) {

                result.add(registration.getAttendee());
            }
        }

        return result;
    }

    /**
     * Returns events for which an attendee has active registrations.
     *
     * @param attendeeId the attendee identifier
     * @return a list of registered events
     * @throws EntityNotFoundException if the attendee does not exist
     */
    public List<Event> getEventsForAttendee(String attendeeId) {

        getAttendee(attendeeId);

        List<Event> result = new ArrayList<>();

        for (Registration registration : registrations.values()) {

            if (registration.getAttendee().getAttendeeId()
                    .equals(attendeeId)
                    && registration.getStatus()
                    == RegistrationStatus.ACTIVE) {

                result.add(registration.getEvent());
            }
        }

        return result;
    }

    /**
     * Counts the active registrations associated with an event.
     *
     * @param eventId the event identifier
     * @return the number of active registrations
     */
    private int countActiveRegistrations(String eventId) {

        int count = 0;

        for (Registration registration : registrations.values()) {

            if (registration.getEvent().getEventId().equals(eventId)
                    && registration.getStatus()
                    == RegistrationStatus.ACTIVE) {

                count++;
            }
        }

        return count;
    }

    /**
     * Validates that a required text value is present.
     *
     * @param value the value being validated
     * @param fieldName the name of the field
     * @throws InvalidOperationException if the value is missing
     */
    private void validateRequiredText(String value,
                                      String fieldName) {

        if (value == null || value.isBlank()) {
            throw new InvalidOperationException(
                    fieldName + " must not be empty.");
        }
    }

    /**
     * Validates the required information for an event.
     *
     * @param name the event name
     * @param description the event description
     * @param location the event location
     * @param dateTime the event date and time
     * @param capacity the maximum attendee capacity
     * @throws InvalidOperationException if event details are invalid
     */
    private void validateEventDetails(String name,
                                      String description,
                                      String location,
                                      LocalDateTime dateTime,
                                      int capacity) {

        validateRequiredText(name, "Event name");
        validateRequiredText(description, "Event description");
        validateRequiredText(location, "Event location");

        if (dateTime == null) {
            throw new InvalidOperationException(
                    "Event date and time are required.");
        }

        if (capacity < 0) {
            throw new InvalidOperationException(
                    "Event capacity cannot be negative.");
        }
    }
}
