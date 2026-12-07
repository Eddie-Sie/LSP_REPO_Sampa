# Part B - Proposed Improved Design Using CRC Cards

## CRC Card 1

Class: ReservationProcessor

Responsibilities:
- Coordinate the reservation processing workflow.
- Request the total reservation cost from PricingCalculator.
- Request the display of reservation confirmation details.
- Delegate reservation storage to ReservationRepository.
- Request confirmation notification and timestamp reporting.

Collaborators:
- Reservation
- PricingCalculator
- ReservationRepository
- ConfirmationService

## CRC Card 2

Class: Reservation

Responsibilities:
- Encapsulate reservation information.
- Maintain the associated requester, facility, and duration.
- Store the calculated reservation cost.
- Provide controlled access to reservation information.

Collaborators:
- Requester
- Facility

## CRC Card 3

Class: Facility (Abstract Class)

Responsibilities:
- Encapsulate the facility name.
- Define the common behavior for obtaining an hourly rate.
- Allow different facility types to provide their own rates.

Collaborators:
- None

## CRC Card 4

Class: Classroom

Responsibilities:
- Represent a classroom facility.
- Provide an hourly reservation rate of $50.

Collaborators:
- Facility (superclass)

## CRC Card 5

Class: ConferenceRoom

Responsibilities:
- Represent a conference room facility.
- Provide an hourly reservation rate of $100.

Collaborators:
- Facility (superclass)

## CRC Card 6

Class: Auditorium

Responsibilities:
- Represent an auditorium facility.
- Provide an hourly reservation rate of $250.

Collaborators:
- Facility (superclass)

## CRC Card 7

Class: Requester (Abstract Class)

Responsibilities:
- Encapsulate the requester's name and email address.
- Define the common behavior for obtaining a discount
  multiplier.

Collaborators:
- None

## CRC Card 8

Class: StudentRequester

Responsibilities:
- Represent a student making a reservation.
- Provide a discount multiplier of 0.50.

Collaborators:
- Requester (superclass)

## CRC Card 9

Class: FacultyRequester

Responsibilities:
- Represent a faculty member making a reservation.
- Provide a discount multiplier of 0.75.

Collaborators:
- Requester (superclass)

## CRC Card 10

Class: StandardRequester

Responsibilities:
- Represent a requester who does not receive a discount.
- Provide a discount multiplier of 1.0.

Collaborators:
- Requester (superclass)

## CRC Card 11

Class: PricingCalculator

Responsibilities:
- Obtain the hourly rate from the associated Facility.
- Calculate the base cost using the reservation duration.
- Obtain the discount multiplier from the Requester.
- Calculate and return the final reservation cost.

Collaborators:
- Reservation
- Facility
- Requester

## CRC Card 12

Class: ReservationRepository (Interface)

Responsibilities:
- Define the common operation for storing reservation
  records.
- Provide an abstraction that separates reservation
  processing from storage implementation details.

Collaborators:
- Reservation

## CRC Card 13

Class: FileReservationRepository

Responsibilities:
- Implement the ReservationRepository interface.
- Append reservation records to reservations.txt.
- Store the requester name, facility name, duration,
  and total cost.
- Handle and report file-writing errors.

Collaborators:
- ReservationRepository
- Reservation

## CRC Card 14

Class: ConfirmationService (Interface)

Responsibilities:
- Define operations for displaying reservation details,
  reporting confirmation notifications, and reporting
  the reservation processing time.

Collaborators:
- Reservation

## CRC Card 15

Class: ConsoleConfirmationService

Responsibilities:
- Display the reservation confirmation heading.
- Display the requester name, facility name, duration,
  and total reservation cost.
- Display the confirmation notification message using
  the requester's email address.
- Display the current reservation processing timestamp.

Collaborators:
- ConfirmationService
- Reservation
- Requester
- Facility

## Reservation Processing Workflow

1. ReservationProcessor receives a Reservation containing
   the appropriate Facility and Requester objects.

2. PricingCalculator obtains the facility's hourly rate
   and the requester's discount multiplier through
   polymorphism.

3. The calculated total is stored in the Reservation.

4. ConfirmationService displays the reservation details.

5. ReservationRepository stores the reservation record.
   FileReservationRepository reports any file-writing
   errors without changing the remaining workflow.

6. ConfirmationService displays the notification message
   and the reservation processing timestamp.

Unsupported facility types are rejected when the
appropriate Facility object is selected. Requesters who
are neither students nor faculty are represented by
StandardRequester and receive no discount.

This design preserves the original reservation rates,
discounts, file storage, confirmation output, notification
message, and timestamp reporting.
