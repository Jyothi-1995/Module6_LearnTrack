# Design Notes

## Why `ArrayList` instead of an array?

The application lets users add students, courses, and enrollments while it is running, so the number of records is not known in advance. An array has a fixed size, while an ArrayList grows as records are added and provides convenient operations for iterating and removing items. The controllers use lists to keep these records in memory.

## Where are static members used, and why?

`IdGenerator` uses static counters and static methods for student, course, and enrollment IDs. The counters and methods belong to the generator itself rather than to a particular generator object. This lets all controllers share the same sequences without creating an `IdGenerator` instance. Its private constructor
prevents instances from being created.

## Where is inheritance used, and what does it provide?

`Student` extends `Person`. A student is a person, so `Student` inherits the common identity and contact fields, constructors, and accessors from `Person`, then adds student-specific fields such as batch and active status. This avoids duplicating the shared person data and behavior. `Student` also overrides `displayName()` to provide student-specific output.
