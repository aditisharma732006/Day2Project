package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.demo.dto.SalaryRaiseRequest;
import com.example.demo.entity.Employee;
import com.example.demo.service.EmployeeService;

import jakarta.validation.Valid;
import org.springframework.validation.BindingResult;
@Controller
@RequestMapping("/view")
public class EmployeeViewController {

    @Autowired
    private EmployeeService employeeService;

    // HOME PAGE
    @GetMapping("/home")
    public String home() {
        return "home"; // resolves to templates/home.html
    }

    // ---------- CREATE ----------


@GetMapping("/create")
public String showCreateForm(Model model) {
    model.addAttribute("employee", new Employee());
    return "create";
}

@PostMapping("/create")
public String createEmployee(@Valid @ModelAttribute("employee") Employee employee,
                              BindingResult result,
                              Model model) {

    // If any @Pattern/@Min/@Max/@NotBlank check failed, re-show the SAME form
    // instead of proceeding - Thymeleaf will read the errors from BindingResult
    if (result.hasErrors()) {
        return "create";
    }

    employeeService.createEmployee(employee);

    model.addAttribute("message", "Employee created successfully!");
    model.addAttribute("yesUrl", "/view/create");
    model.addAttribute("noUrl", "/view/home");

    return "confirm";
}

    // ---------- DISPLAY ----------

    @GetMapping("/display")
    public String displayAll(Model model) {
        model.addAttribute("employees", employeeService.getAllEmployees());
        return "display";
    }

    // ---------- RAISE SALARY ----------

 // GET - shows the empty form when you click the link / load the page
    @GetMapping("/raise-salary")
    public String showRaiseSalaryForm(Model model) {
        model.addAttribute("salaryRaiseRequest", new SalaryRaiseRequest());
        return "raise-salary";
    }

    // POST - handles the form submission
    @PostMapping("/raise-salary")
    public String raiseSalary(@Valid @ModelAttribute("salaryRaiseRequest") SalaryRaiseRequest request,
                               BindingResult result,
                               Model model) {

        // Step 1: shape validation (blank name, percentage out of range)
        if (result.hasErrors()) {
            return "raise-salary";
        }

        // Step 2: business validation (does this employee actually exist?)
        try {
            employeeService.raiseSalary(request.getName(), request.getPercentage());
        } catch (RuntimeException ex) {
            model.addAttribute("employeeNotFound", ex.getMessage());
            return "raise-salary";
        }

        model.addAttribute("message", "Salary updated successfully!");
        model.addAttribute("yesUrl", "/view/raise-salary");
        model.addAttribute("noUrl", "/view/home");

        return "confirm";
    }
    
    @GetMapping("/exit")
    public String exit() {
        return "exit"; // resolves to templates/exit.html
    }
}