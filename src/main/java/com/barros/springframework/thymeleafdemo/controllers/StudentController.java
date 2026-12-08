package com.barros.springframework.thymeleafdemo.controllers;

import com.barros.springframework.thymeleafdemo.model.Student;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class StudentController {

    @GetMapping("/studentForm")
    public String showForm(Model model){
        //Create a new Student Object
        Student theStudent = new Student();

        //Add student as a model atribute
        model.addAttribute("student",theStudent);

        return "student-form";
    }

    @PostMapping("/processStudentForm")
    public String processForm(@ModelAttribute("student") Student theStudent){

        //log
        System.out.println("theStudent: " + theStudent.getFirstName() + " " + theStudent.getLastName() );
        
        return "student-confirmation";
    }

}
