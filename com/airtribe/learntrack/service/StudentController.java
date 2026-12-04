package com.airtribe.learntrack.service;

import java.util.ArrayList;
//import java.util.Collections;
import java.util.Iterator;
import java.util.List;

import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.util.IdGenerator;

public class StudentController{
    
    ArrayList<Student> studentsList = new ArrayList<>();
    public void addStudent(Student student){
        student.setId(IdGenerator.getNextStudentId());
        studentsList.add(student);
    }

    public void removeStudent(int id) {
        Iterator<Student> iterator = studentsList.iterator();
        while (iterator.hasNext()) {
            Student student = iterator.next();
            if (student.getId() == id) {
                iterator.remove();
                return;
            }
        }
        throw new EntityNotFoundException("No student found with ID " + id + ".");
    }

    public void updateStudent(Student updatedStudent){
       for(int i=0; i< studentsList.size(); i++){
            if(studentsList.get(i).getId() == updatedStudent.getId()){
                studentsList.set(i, updatedStudent);
                System.out.println("Student replaced successfully");
                return;
            }
       }
       throw new EntityNotFoundException("No student found with ID " + updatedStudent.getId() + ".");
    }

    public Student getStudentById(int id) {
        for (Student student : studentsList) {
            if (student.getId() == id) {
                return student;
            }
        }
        throw new EntityNotFoundException("No student found with ID " + id + ".");
    }

    public void setStudentActive(int id, boolean active) {
        Student student = getStudentById(id);
        if (student.isActive() == active) {
            System.out.println("Student is already " + (active ? "active." : "inactive."));
            return;
        }
        student.setActive(active);
        System.out.println("Student " + (active ? "activated." : "deactivated."));
    }

    public void listStudents(){
        if (studentsList.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        for (Student student: studentsList){
            System.out.println("Student ID:" + student.getId());
            System.out.println("Student Name:" + student.getFirstName() + " " + student.getLastName());
            if(student.getEmail() != null){
                System.out.println("Email ID :" + student.getEmail());
            }
            System.out.println("Batch: " + student.getBatch());
            System.out.println("Status: " + student.isActive());
            System.out.println("****************************");
        }
    }

    public List<Student> getStudents() {
        return studentsList;
    }
}