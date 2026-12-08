
package org.howard.edu.lsp.project;

import java.time.LocalDateTime;

/**
 * Represents a university-sponsored event that attendees
 * can register to attend.
 */
public class Event {

    /** Unique identifier of the event. */
    private final String eventId;
    /** Name of the event. */
    private String name;
    /** Description of the event. */
    private String description;
    /** Location where the event takes place. */
    private String location;
    /** Scheduled date and time of the event. */
    private LocalDateTime dateTime;
    /** Maximum number of attendees allowed. */
    private int capacity;
    /** Current status of the event. */
    private EventStatus status;

    /**
     * Creates a new event with an initial status of OPEN.
     *
     * @param eventId the unique event identifier
     * @param name the event name
     * @param description the event description
     * @param location the event location
     * @param dateTime the scheduled date and time
     * @param capacity the maximum number of attendees
     */
    public Event(String eventId, String name,
                 String description, String location,
                 LocalDateTime dateTime, int capacity) {

        this.eventId = eventId;
        this.name = name;
        this.description = description;
        this.location = location;
        this.dateTime = dateTime;
        this.capacity = capacity;
        this.status = EventStatus.OPEN;
    }

    /**
     * Returns the unique event identifier.
     *
     * @return the event identifier
     */
    public String getEventId() {
        return eventId;
    }

    /**
     * Returns the event name.
     *
     * @return the event name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the event description.
     *
     * @return the event description
     */
    public String getDescription() {
        return description;
    }

    /**
     * Returns the event location.
     *
     * @return the event location
     */
    public String getLocation() {
        return location;
    }

    /**
     * Returns the scheduled date and time.
     *
     * @return the event date and time
     */
    public LocalDateTime getDateTime() {
        return dateTime;
    }

    /**
     * Returns the maximum attendee capacity.
     *
     * @return the event capacity
     */
    public int getCapacity() {
        return capacity;
    }

    /**
     * Returns the current event status.
     *
     * @return the event status
     */
    public EventStatus getStatus() {
        return status;
    }

    /**
     * Updates the event information after validation
     * by the registration service.
     *
     * @param name the updated event name
     * @param description the updated description
     * @param location the updated location
     * @param dateTime the updated date and time
     * @param capacity the updated maximum capacity
     */
    void updateDetails(String name, String description,
                       String location, LocalDateTime dateTime,
                       int capacity) {

        this.name = name;
        this.description = description;
        this.location = location;
        this.dateTime = dateTime;
        this.capacity = capacity;
    }

    /**
     * Updates the event status after validation
     * by the registration service.
     *
     * @param status the new event status
     */
    void setStatus(EventStatus status) {
        this.status = status;
    }
}
