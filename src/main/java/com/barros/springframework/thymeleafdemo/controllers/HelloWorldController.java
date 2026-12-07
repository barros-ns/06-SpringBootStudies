package com.barros.springframework.thymeleafdemo.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class HelloWorldController {

    @RequestMapping("/")
    public String redirect(){
        return "redirect:/showform";
    } //Added just for tests. It redirects to the form

    //Controller to show initial form
    @RequestMapping("/showform")
    public String showForm(){
        return "helloworld-form";
    }
    //Need a controller method to process te HTML form

    @RequestMapping("/processForm")
    public String processForm(){
        return "helloworld";
    }


}
