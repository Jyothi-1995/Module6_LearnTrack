# LearnTrack

LearnTrack is a simple console-based Java application for managing students, courses, and course enrollments. It supports adding and listing students and courses, changing their active status, enrolling a student in a course, reviewing a student's enrollments, and completing or cancelling an enrollment.
Data is kept in memory and is lost when the application exits.

## Requirements

- JDK 8 or later
- A terminal opened in the `Module6_LearnTrack` project root (the folder
  containing `com`)

Check that Java is available:

```powershell
java -version
javac -version
```

## Compile

From the project root, compile all Java source files into the `out` directory:

```powershell
New-Item -ItemType Directory -Force out | Out-Null
$sources = Get-ChildItem -Recurse -Filter *.java | ForEach-Object { $_.FullName }
javac -d out $sources
```

## Run

After compilation completes successfully, start the console application:

```powershell
java -cp out com.airtribe.learntrack.ui.Main
```

Use the numbered prompts to navigate the menus. Choose `0` in the main menu to
exit.

## Documentation

- [Setup instructions](docs/Setup_Instructions.md)
- [JVM basics](docs/JVM_Basics.md)
- [Design notes](docs/Design_Notes.md)

## Class diagram

```mermaid
classDiagram
    Person <|-- Student

    Main ..> StudentController : uses
    Main ..> CourseController : uses
    Main ..> EnrollmentController : uses

    StudentController "1" o-- "0..*" Student : manages
    CourseController "1" o-- "0..*" Course : manages
    EnrollmentController "1" o-- "0..*" Enrollment : manages
    EnrollmentController --> StudentController : looks up students
    EnrollmentController --> CourseController : looks up courses
    Enrollment --> Student : studentId
    Enrollment --> Course : courseId

    StudentController ..> IdGenerator : generates IDs
    CourseController ..> IdGenerator : generates IDs
    EnrollmentController ..> IdGenerator : generates IDs

    EntityNotFoundException --|> RuntimeException
    StudentController ..> EntityNotFoundException : throws
    CourseController ..> EntityNotFoundException : throws
    EnrollmentController ..> EntityNotFoundException : throws

    class Enrollment {
        <<entity>>
        Status status
    }
    class Status {
        <<enumeration>>
        ACTIVE
        COMPLETED
        CANCELLED
    }
    Enrollment ..> Status : has
```
