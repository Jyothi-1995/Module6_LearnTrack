package com.airtribe.learntrack.service;

import java.util.ArrayList;
import java.util.List;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.util.IdGenerator;

public class CourseController {
    private final List<Course> courses = new ArrayList<>();

    public Course addCourse(String courseName, String description, int durationInWeeks) {
        Course course = new Course(
                IdGenerator.getNextCourseId(), courseName, description, durationInWeeks, true);
        courses.add(course);
        return course;
    }

    public void listCourses() {
        if (courses.isEmpty()) {
            System.out.println("No courses found.");
            return;
        }

        for (Course course : courses) {
            System.out.println("Course ID: " + course.getId());
            System.out.println("Name: " + course.getCourseName());
            System.out.println("Description: " + course.getDescription());
            System.out.println("Duration: " + course.getDurationInWeeks() + " weeks");
            System.out.println("Status: " + (course.isActive() ? "Active" : "Inactive"));
            System.out.println("------------------------------");
        }
    }

    public List<Course> getCourses() {
        return courses;
    }

    public void setCourseActive(int id, boolean active) {
        for (Course course : courses) {
            if (course.getId() == id) {
                if (course.isActive() == active) {
                    System.out.println("Course is already " + (active ? "active." : "inactive."));
                } else {
                    course.setActive(active);
                    System.out.println("Course " + (active ? "activated." : "deactivated."));
                }
                return;
            }
        }

        throw new EntityNotFoundException("No course found with ID " + id + ".");
    }
}
