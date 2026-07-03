package com.StudentManagement.StudentProject.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.AnyDiscriminatorImplicitValues;
import org.springframework.stereotype.Component;


// namedquery

//@NamedQuery(name= "StudentModel.getHighestScore()", query="select max(s.totalmarks) from StudentModel s ", resultClass=StudentModel.class)


// namednativequry

@NamedNativeQuery(
        name = "StudentModel.getHighestScore",
        query = "SELECT * FROM student_model ORDER BY totalmarks DESC LIMIT 1",
        resultClass = StudentModel.class
)

@Entity
public class StudentModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Integer id;
    private String name;
    private Integer totalmarks;

    public StudentModel() {}

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getTotalmarks() {
        return totalmarks;
    }

    public void setTotalmarks(Integer totalmarks) {
        this.totalmarks = totalmarks;
    }
}
