package com.barros.springframework.thymeleafdemo.controllers;

import com.barros.springframework.thymeleafdemo.model.Student;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class StudentController {

    @Value("${countries}")
    private List<String> countries;

    @Value("${languages}")
    private List<String> languages;

    @Value("${systems}")
    private List<String> systems;

    @GetMapping("/studentForm")
    public String showForm(Model model){
        //Create a new Student Object
        Student theStudent = new Student();

        //Add student as a model atribute
        model.addAttribute("student",theStudent);

        //add list of countries to the model

        model.addAttribute("countries",countries);

        //add list of programming languages to the model
        model.addAttribute("languages",languages);

        //add list of systems to the model
        model.addAttribute("systems",systems);

        return "student-form";
    }

    @PostMapping("/processStudentForm")
    public String processForm(@ModelAttribute("student") Student theStudent){

        //log
        System.out.println("theStudent: " + theStudent.getFirstName() + " " + theStudent.getLastName() );
        
        return "student-confirmation";
    }

}
