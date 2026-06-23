package com.Project.Execute.Calculator;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cal")
public class CalculatorController {
    @Autowired
    CalculatorService cal;


    //http://localhost:8080/cal/op/10/10?operation=sum

    @GetMapping("/op/{num1}/{num2}")
    public int Operation(@PathVariable("num1") int num1, @PathVariable("num2") int num2, @RequestParam("operation") String operation){
         return  cal.calci(num1,num2,operation);
    }

}
