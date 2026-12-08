
package org.howard.edu.lsp.project;

/**
 * Represents an individual who can register for university events.
 */
public class Attendee {

    /** Unique identifier of the attendee. */
    private final String attendeeId;

    /** First name of the attendee. */
    private final String firstName;

    /** Last name of the attendee. */
    private final String lastName;

    /** Email address of the attendee. */
    private final String email;


    /**
     * Creates a new attendee.
     *
     * @param attendeeId the unique attendee identifier
     * @param firstName the attendee's first name
     * @param lastName the attendee's last name
     * @param email the attendee's email address
     */
    public Attendee(String attendeeId, String firstName,
                    String lastName, String email) {
        this.attendeeId = attendeeId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
    }

    /**
     * Returns the attendee's unique identifier.
     *
     * @return the attendee identifier
     */
    public String getAttendeeId() {
        return attendeeId;
    }

    /**
     * Returns the attendee's first name.
     *
     * @return the first name
     */
    public String getFirstName() {
        return firstName;
    }

    /**
     * Returns the attendee's last name.
     *
     * @return the last name
     */
    public String getLastName() {
        return lastName;
    }

    /**
     * Returns the attendee's email address.
     *
     * @return the email address
     */
    public String getEmail() {
        return email;
    }
}
