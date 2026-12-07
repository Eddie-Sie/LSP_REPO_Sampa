# Part A - Object-Oriented Design Evaluation

## 1. Violation of the Single Responsibility Principle

The ReservationProcessor class has too many responsibilities.
Its processReservation() method calculates facility rates,
applies requester discounts, displays reservation details,
writes reservation records to a file, and handles confirmation
notifications and timestamps.

These responsibilities are different aspects of the application
and should not all be handled by the same class. A change in
pricing, storage, or notification requirements would require
modifying the ReservationProcessor class.

## 2. Poor Encapsulation

All six instance variables in ReservationProcessor are public.
These include requesterName, requesterEmail, facilityName,
facilityType, requesterType, and hours.

This allows other classes to directly access and modify the
internal state of ReservationProcessor. The class does not
have control over how its data is accessed or changed.

Reservation information should be encapsulated within
appropriate domain classes that provide controlled access
to their internal state.

## 3. Low Cohesion

The processReservation() method combines several unrelated
operations. For example, calculating an hourly rate and
writing reservation information to reservations.txt are
different responsibilities.

Having these operations in the same class reduces cohesion
because the class does not have a clearly defined purpose.
Each class should focus on a related set of responsibilities.

## 4. Violation of the Open-Closed Principle

The implementation uses if-else statements to determine
facility rates for classrooms, conference rooms, and
auditoriums.

It also uses conditional statements to determine discounts
for students and faculty members.

If the university introduces another facility type or
requester category, the existing processReservation()
method would need to be modified.

Using abstractions and polymorphism would allow new pricing
and discount behaviors to be introduced without changing
the existing reservation processing logic.

## 5. Tight Coupling

ReservationProcessor directly depends on FileWriter,
System.out, and LocalDateTime for storage, output, and
timestamp handling.

For example, the file name reservations.txt is directly
specified inside processReservation(). The class is
therefore tied to a particular storage implementation.

If the university decides to use a database instead of a
text file, the reservation processing class would need
to change.

Depending on abstractions rather than concrete storage
and notification implementations would reduce this coupling.

## 6. Inadequate Object-Oriented Abstraction

The implementation represents facilities and requesters
using individual public fields and strings rather than
objects with their own responsibilities.

For example, facilityType is used to determine the hourly
rate, while requesterType is used to determine the discount.

Facilities and requesters are important entities in the
application and should be represented through appropriate
abstractions that encapsulate their information and behavior.

The current implementation does not take full advantage of
encapsulation, delegation, and polymorphism.
