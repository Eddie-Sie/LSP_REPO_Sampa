
package org.howard.edu.lsp.project;

import java.time.LocalDateTime;

/**
 * Represents an attendee's registration for a university event.
 * Each registration connects one attendee to one event.
 */
public class Registration {

    /** Unique identifier of the registration. */
    private final String registrationId;
    /** Attendee associated with the registration. */
    private final Attendee attendee;
    /** Event associated with the registration. */
    private final Event event;
    /** Date and time when registration occurred. */
    private final LocalDateTime timestamp;
    /** Current status of the registration. */
    private RegistrationStatus status;

    /**
     * Creates a new active registration.
     *
     * @param registrationId the unique registration identifier
     * @param attendee the attendee registering for the event
     * @param event the event being registered for
     * @param timestamp the date and time of registration
     */
    public Registration(String registrationId,
                        Attendee attendee,
                        Event event,
                        LocalDateTime timestamp) {

        this.registrationId = registrationId;
        this.attendee = attendee;
        this.event = event;
        this.timestamp = timestamp;
        this.status = RegistrationStatus.ACTIVE;
    }

    /**
     * Returns the registration identifier.
     *
     * @return the registration identifier
     */
    public String getRegistrationId() {
        return registrationId;
    }

    /**
     * Returns the registered attendee.
     *
     * @return the attendee
     */
    public Attendee getAttendee() {
        return attendee;
    }

    /**
     * Returns the event associated with this registration.
     *
     * @return the event
     */
    public Event getEvent() {
        return event;
    }

    /**
     * Returns the registration timestamp.
     *
     * @return the date and time of registration
     */
    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    /**
     * Returns the current registration status.
     *
     * @return the registration status
     */
    public RegistrationStatus getStatus() {
        return status;
    }

    /**
     * Changes the registration status to CANCELED
     * after validation by the registration service.
     */
    void cancel() {
        this.status = RegistrationStatus.CANCELED;
    }
}
