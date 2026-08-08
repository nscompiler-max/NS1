package com.example.Ns.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    @GetMapping({"/", "/index", "/index.html"})
    public String home() {
        return "forward:/index.html";
    }

    @GetMapping({"/login", "/login.html", "/pages/login.html"})
    public String login() {
        return "forward:/pages/login.html";
    }

    @GetMapping({"/dashboard", "/dashboard.html"})
    public String dashboard() {
        return "forward:/pages/dashboard.html";
    }

    @GetMapping({"/ide", "/ide.html"})
    public String ide() {
        return "forward:/pages/ide.html";
    }

    @GetMapping({"/assessment", "/assessment.html"})
    public String assessment() {
        return "forward:/pages/assessment.html";
    }

    @GetMapping({"/modules/admin", "/modules/admin.html"})
    public String adminModule() {
        return "forward:/pages/modules/admin.html";
    }

    @GetMapping({"/modules/manager", "/modules/manager.html"})
    public String managerModule() {
        return "forward:/pages/modules/manager.html";
    }

    @GetMapping({"/modules/employee", "/modules/employee.html"})
    public String employeeModule() {
        return "forward:/pages/modules/employee.html";
    }

    @GetMapping({"/learning/java", "/learning/java.html"})
    public String javaLearning() {
        return "forward:/pages/java-learning.html";
    }

    @GetMapping({"/learning/python", "/learning/python.html"})
    public String pythonLearning() {
        return "forward:/pages/python-learning.html";
    }

    @GetMapping({"/modules/frontend", "/modules/frontend.html"})
    public String frontendModule() {
        return "forward:/pages/modules/frontend.html";
    }

    @GetMapping({"/modules/cloud", "/modules/cloud.html"})
    public String cloudModule() {
        return "forward:/pages/modules/cloud.html";
    }

    @GetMapping({"/modules/python", "/modules/python.html"})
    public String pythonModule() {
        return "forward:/pages/modules/python.html";
    }

    @GetMapping({"/modules/java", "/modules/java.html"})
    public String javaModule() {
        return "forward:/pages/modules/java.html";
    }

    @GetMapping({"/modules/data-analyst", "/modules/data-analyst.html"})
    public String dataAnalystModule() {
        return "forward:/pages/modules/data-analyst.html";
    }

    @GetMapping({"/modules/devops", "/modules/devops.html"})
    public String devopsModule() {
        return "forward:/pages/modules/devops.html";
    }

    @GetMapping({"/modules/embedded", "/modules/embedded.html"})
    public String embeddedModule() {
        return "forward:/pages/modules/embedded.html";
    }

    @GetMapping({"/modules/vlsi", "/modules/vlsi.html"})
    public String vlsiModule() {
        return "forward:/pages/modules/vlsi.html";
    }

    @GetMapping({"/modules/pcb", "/modules/pcb.html"})
    public String pcbModule() {
        return "forward:/pages/modules/pcb.html";
    }

    @GetMapping({"/modules/mern-stack", "/modules/mern-stack.html"})
    public String mernStackModule() {
        return "forward:/pages/modules/mern-stack.html";
    }
}
