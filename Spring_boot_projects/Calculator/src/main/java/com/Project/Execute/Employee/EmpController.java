package com.Project.Execute.Employee;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;

@RestController
@RequestMapping("/employee")
public class EmpController {

    @Autowired
    EmpService employee;

    @GetMapping("/alldetails")
    public ArrayList<EmpModel> details(){
        return employee.emp;
    }

    @GetMapping("/persondetails/{id}")
    public ArrayList<EmpModel> details(@PathVariable int id){
        return employee.display(id);
    }

}
