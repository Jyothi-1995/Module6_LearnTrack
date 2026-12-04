package com.airtribe.learntrack.ui;

import java.util.Scanner;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment.Status;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.service.CourseController;
import com.airtribe.learntrack.service.EnrollmentController;
import com.airtribe.learntrack.service.StudentController;

class Main {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            StudentController studentServices = new StudentController();
            CourseController courseServices = new CourseController();
            EnrollmentController enrollmentServices =
                    new EnrollmentController(studentServices, courseServices);
            boolean running = true;

            while (running) {
                try {
                    System.out.println("\n*** LearnTrack Solutions ***");
                    System.out.println("1. Student Management");
                    System.out.println("2. Course Management");
                    System.out.println("3. Enrollment Management");
                    System.out.println("0. Exit");

                    int choice = readInt(sc, "Choose: ");

                    switch (choice) {
                        case 1:
                            System.out.println("1. Add new student");
                            System.out.println("2. View all students");
                            System.out.println("3. Search student by ID");
                            System.out.println("4. Deactivate a student");

                            int featureChoice = readInt(sc, "Choose: ");

                            switch (featureChoice) {
                                case 1:
                                    Student student = new Student();

                                    System.out.print("Enter the first name*: ");
                                    String firstName = sc.nextLine();
                                    if (firstName.isEmpty()) {
                                        System.out.println("First name can't be empty.");
                                        break;
                                    }
                                    student.setFirstName(firstName);

                                    System.out.print("Enter the last name: ");
                                    String lastName = sc.nextLine();
                                    if (!lastName.isEmpty()) {
                                        student.setLastName(lastName);
                                    }

                                    System.out.print("Enter email ID: ");
                                    String email = sc.nextLine();
                                    if (!email.isEmpty()) {
                                        student.setEmail(email);
                                    }

                                    int batch = readInt(sc, "Batch: ");
                                    if (batch < 1) {
                                        System.out.println("Batch must be at least 1.");
                                        break;
                                    }
                                    student.setBatch(batch);

                                    student.setActive(readBoolean(sc, "Active (true/false): "));

                                    studentServices.addStudent(student);
                                    System.out.println("Student added.");
                                    break;
                                case 2:
                                    studentServices.listStudents();
                                    break;
                                case 3:
                                    int searchId = readInt(sc, "Enter the ID to search: ");
                                    studentServices.getStudentById(searchId).displayName();
                                    break;
                                case 4:
                                    int inputId = readInt(sc, "Enter student ID to deactivate: ");
                                    studentServices.setStudentActive(inputId, false);
                                    break;
                                default:
                                    System.out.println("Invalid student menu choice.");
                                    break;
                            }
                            break;
                        case 2:
                            System.out.println("1. Add new course");
                            System.out.println("2. View all courses");
                            System.out.println("3. Activate a course");
                            System.out.println("4. Deactivate a course");

                            int courseChoice = readInt(sc, "Choose: ");

                            switch (courseChoice) {
                                case 1:
                                    System.out.print("Course name: ");
                                    String courseName = sc.nextLine().trim();
                                    if (courseName.isEmpty()) {
                                        System.out.println("Course name can't be empty.");
                                        break;
                                    }

                                    System.out.print("Description: ");
                                    String description = sc.nextLine().trim();
                                    if (description.isEmpty()) {
                                        System.out.println("Description can't be empty.");
                                        break;
                                    }

                                    int durationInWeeks = readInt(sc, "Duration in weeks: ");
                                    if (durationInWeeks < 1) {
                                        System.out.println("Duration must be at least 1 week.");
                                        break;
                                    }

                                    Course course = courseServices.addCourse(
                                            courseName, description, durationInWeeks);
                                    System.out.println("Course added with ID " + course.getId() + ".");
                                    break;
                                case 2:
                                    courseServices.listCourses();
                                    break;
                                case 3:
                                case 4:
                                    int courseId = readInt(sc, "Enter course ID: ");
                                    courseServices.setCourseActive(courseId, courseChoice == 3);
                                    break;
                                default:
                                    System.out.println("Invalid course menu choice.");
                                    break;
                            }
                            break;
                        case 3:
                            System.out.println("1. Enroll a student in a course");
                            System.out.println("2. View enrollments for a student");
                            System.out.println("3. Mark enrollment as completed");
                            System.out.println("4. Cancel enrollment");

                            int enrollmentChoice = readInt(sc, "Choose: ");

                            switch (enrollmentChoice) {
                                case 1:
                                    int studentId = readInt(sc, "Enter student ID: ");
                                    int courseId = readInt(sc, "Enter course ID: ");
                                    enrollmentServices.enrollStudent(studentId, courseId);
                                    break;
                                case 2:
                                    int enrollmentStudentId = readInt(sc, "Enter student ID: ");
                                    enrollmentServices.listStudentEnrollments(enrollmentStudentId);
                                    break;
                                case 3:
                                case 4:
                                    int enrollmentId = readInt(sc, "Enter enrollment ID: ");
                                    enrollmentServices.updateEnrollmentStatus(
                                            enrollmentId,
                                            enrollmentChoice == 3 ? Status.COMPLETED : Status.CANCELLED);
                                    break;
                                default:
                                    System.out.println("Invalid enrollment menu choice.");
                                    break;
                            }
                            break;
                        case 0:
                            running = false;
                            System.out.println("Goodbye!");
                            break;
                        default:
                            System.out.println("Invalid choice. Try again.");
                            break;
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Invalid number. Please enter a whole number.");
                } catch (EntityNotFoundException | IllegalStateException e) {
                    System.out.println(e.getMessage());
                } catch (IllegalArgumentException e) {
                    System.out.println(e.getMessage());
                }
            }
        }
    }

    private static int readInt(Scanner scanner, String prompt) {
        System.out.print(prompt);
        return Integer.parseInt(scanner.nextLine().trim());
    }

    private static boolean readBoolean(Scanner scanner, String prompt) {
        System.out.print(prompt);
        String input = scanner.nextLine().trim();
        if (!input.equalsIgnoreCase("true") && !input.equalsIgnoreCase("false")) {
            throw new IllegalArgumentException("Enter true or false.");
        }
        return Boolean.parseBoolean(input);
    }
}
