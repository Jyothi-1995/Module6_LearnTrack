package com.airtribe.learntrack.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.Enrollment.Status;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.util.IdGenerator;

public class EnrollmentController {
    private final List<Enrollment> enrollments = new ArrayList<>();
    private final StudentController studentController;
    private final CourseController courseController;

    public EnrollmentController(StudentController studentController, CourseController courseController) {
        this.studentController = studentController;
        this.courseController = courseController;
    }

    public void enrollStudent(int studentId, int courseId) {
        Student student = findStudent(studentId);
        if (!student.isActive()) {
            throw new IllegalStateException("Cannot enroll an inactive student.");
        }

        Course course = findCourse(courseId);
        if (!course.isActive()) {
            throw new IllegalStateException("Cannot enroll in an inactive course.");
        }

        for (Enrollment enrollment : enrollments) {
            if (enrollment.getStudentId() == studentId
                    && enrollment.getCourseId() == courseId
                    && enrollment.getStatus() == Status.ACTIVE) {
                throw new IllegalStateException("Student already has an active enrollment in this course.");
            }
        }

        Enrollment enrollment = new Enrollment(
                IdGenerator.getNextEnrollmentId(),
                studentId,
                courseId,
                LocalDate.now(),
                Status.ACTIVE);
        enrollments.add(enrollment);
        System.out.println("Enrollment created with ID " + enrollment.getId() + ".");
    }

    public void listStudentEnrollments(int studentId) {
        findStudent(studentId);

        boolean found = false;
        for (Enrollment enrollment : enrollments) {
            if (enrollment.getStudentId() == studentId) {
                Course course = findCourse(enrollment.getCourseId());
                System.out.println("Enrollment ID: " + enrollment.getId());
                System.out.println("Course: " + course.getCourseName());
                System.out.println("Enrollment date: " + enrollment.getEnrollmentDate());
                System.out.println("Status: " + enrollment.getStatus());
                System.out.println("------------------------------");
                found = true;
            }
        }

        if (!found) {
            System.out.println("This student has no enrollments.");
        }
    }

    public void updateEnrollmentStatus(int enrollmentId, Status status) {
        for (Enrollment enrollment : enrollments) {
            if (enrollment.getId() == enrollmentId) {
                if (enrollment.getStatus() != Status.ACTIVE) {
                    throw new IllegalStateException("Only active enrollments can be completed or cancelled.");
                }
                enrollment.setStatus(status);
                System.out.println("Enrollment marked as " + status + ".");
                return;
            }
        }

        throw new EntityNotFoundException("No enrollment found with ID " + enrollmentId + ".");
    }

    private Student findStudent(int studentId) {
        for (Student student : studentController.getStudents()) {
            if (student.getId() == studentId) {
                return student;
            }
        }
        throw new EntityNotFoundException("No student found with ID " + studentId + ".");
    }

    private Course findCourse(int courseId) {
        for (Course course : courseController.getCourses()) {
            if (course.getId() == courseId) {
                return course;
            }
        }
        throw new EntityNotFoundException("No course found with ID " + courseId + ".");
    }
}
