# Part C - Justification of Proposed Design

## Single Responsibility and Cohesion

The proposed design separates the responsibilities that
were previously combined in ReservationProcessor.

ReservationProcessor now coordinates the reservation
workflow instead of performing every operation itself.

PricingCalculator handles cost calculations,
FileReservationRepository handles file storage, and
ConsoleConfirmationService handles confirmation output,
notification messages, and timestamp reporting.

This improves cohesion because each class has a more
clearly defined purpose and fewer reasons to change.

## Improved Encapsulation

The Reservation, Facility, and Requester CRC cards
introduce objects that encapsulate related information.

Instead of exposing all reservation information as
public variables in ReservationProcessor, the proposed
classes maintain their own internal state and provide
controlled access to their information.

This makes the application easier to maintain and reduces
unnecessary dependencies on internal data representations.

## Extensibility Through Polymorphism

The Facility abstraction allows Classroom, ConferenceRoom,
and Auditorium to provide their own hourly rates.

Similarly, the Requester abstraction allows StudentRequester,
FacultyRequester, and StandardRequester to provide their
own discount multipliers.

PricingCalculator can calculate the reservation cost
through these common abstractions without using conditional
statements to identify every facility or requester type.

If a new facility or requester category is introduced,
a new subclass can be added without modifying the existing
pricing calculation logic.

This improves adherence to the Open-Closed Principle.

## Reduced Coupling

ReservationProcessor collaborates with the
ReservationRepository and ConfirmationService abstractions
rather than depending directly on FileWriter and System.out.

For example, if the university decides to replace text
file storage with database storage, a new repository
implementation can be introduced without changing the
reservation processing workflow.

The same approach applies to future changes in how
reservation confirmations are presented.

## Improved Maintainability and Testability

The separation of responsibilities makes individual
components easier to understand and test.

For example, PricingCalculator can be tested independently
of file storage and confirmation output. ReservationProcessor
can also be tested using alternative implementations of
ReservationRepository and ConfirmationService.

Overall, the proposed design preserves the functionality
of the original implementation while improving
encapsulation, cohesion, extensibility, and separation
of responsibilities.

The application is better prepared for future expansion
because changes to individual responsibilities are less
likely to affect unrelated parts of the system.
