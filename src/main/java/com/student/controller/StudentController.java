package com.student.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.view.InternalResourceViewResolver;

import com.student.dto.StudentInformation;
import com.student.service.StudentService;

import javax.persistence.EntityManagerFactory;

@Controller
public class StudentController {

    private final EntityManagerFactory entityManagerFactoryBean;
    private final InternalResourceViewResolver internalResourceViewResolver;

    @Autowired
    private StudentService studentService;

    // Constructor Injection
    public StudentController(InternalResourceViewResolver internalResourceViewResolver,
                             EntityManagerFactory entityManagerFactoryBean) {
        this.internalResourceViewResolver = internalResourceViewResolver;
        this.entityManagerFactoryBean = entityManagerFactoryBean;
    }

    @RequestMapping("/indexPage")
    public String indexPage() {
        return "index";
    }

    @RequestMapping("/registrationpage")
    public String studentRegistrationPage() {
        return "StudentRegistration";
    }

    @RequestMapping("/loginPage")
    public String studentLoginPage() {
        return "StudentLogin";
    }

    @RequestMapping("/studentRegistration")
    public String studentRegistration(StudentInformation studentInformation, Model model) {
        String message = studentService.StudentRegistration(studentInformation);
        model.addAttribute("message", message);
        return "StudentLogin"; // After registration, go to login page
    }
   
    @RequestMapping("/studentLogin")
    public String login(@RequestParam String email,
                        @RequestParam String password,
                        Model model) {

        boolean isValid = studentService.StudentLogin(email, password);

        if (isValid) {
            List<StudentInformation> students = studentService.StudentDetails();
            model.addAttribute("students", students);
            return "StudentDetails"; // success page
        } else {
            model.addAttribute("error", "Invalid Email or Password");
            return "<center><h1>Invalid userEmail Or Password</h1></center>"; // same page with error message
        }
    }
}
