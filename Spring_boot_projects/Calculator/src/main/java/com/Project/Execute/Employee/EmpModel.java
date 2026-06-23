package com.Project.Execute.Employee;

import org.springframework.stereotype.Component;

@Component
public class EmpModel {
    private int id;
    private String name;

    public EmpModel(){}

    public EmpModel(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}
