package com.barros.springframework.thymeleafdemo.controllers;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HelloWorldController {

    @RequestMapping("/")
    public String redirect(){
        return "redirect:/studentForm";
    } //Added just for tests. It redirects to the form

    //Controller to show initial form
    @GetMapping("/showform")
    public String showForm(){
        return "helloworld-form";
    }
    //Need a controller method to process te HTML form

    @RequestMapping("/processForm")
    public String processForm(){
        return "helloworld";
    }

    //Need a controller method to read form data and add data to the model

    @RequestMapping("/processformversiontwo")
    public String upperNamming(HttpServletRequest request, Model model){
        //Read request
        String name = request.getParameter("studentName");

        //Convert to upper
        name = name.toUpperCase();

        // Create the message
        String result = "Heyyy " + name;

        // add message to the model
        model.addAttribute("message",result);

        return "helloworld";
    }

    @PostMapping("/processformversionthree")
    public String processFormVersionThree(@RequestParam("studentName") String name, Model model){

        //Convert to upper
        name = name.toUpperCase();

        // Create the message
        String result = "Heyyy from v3!!! " + name;

        // add message to the model
        model.addAttribute("message",result);

        return "helloworld";
    }

}
