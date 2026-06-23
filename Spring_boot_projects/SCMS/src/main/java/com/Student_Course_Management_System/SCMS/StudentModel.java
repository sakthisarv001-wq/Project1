package com.Student_Course_Management_System.SCMS;

import org.springframework.stereotype.Component;

import java.util.ArrayList;


@Component
public class StudentModel {
    private String studentName;
    private int studentId;
    private ArrayList<String> course;

    public StudentModel(){}

    public StudentModel(String studentName, int studentId, ArrayList<String> course) {
        this.studentName = studentName;
        this.studentId = studentId;
        this.course = course;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public ArrayList<String> getCourse() {
        return course;
    }

    public void setCourse(ArrayList<String> course) {
        this.course = course;
    }
}
