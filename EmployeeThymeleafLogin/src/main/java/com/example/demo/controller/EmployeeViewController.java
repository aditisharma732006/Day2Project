package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import com.example.demo.dto.SalaryRaiseRequest;
import com.example.demo.entity.Employee;
import com.example.demo.service.EmployeeService;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@Controller
@RequestMapping("/view")
public class EmployeeViewController {

    @Autowired
    private EmployeeService employeeService;

    // Small helper - checks if someone is logged in
    private boolean isLoggedIn(HttpSession session) {
        return session.getAttribute("loggedInUser") != null;
    }

    // HOME PAGE
    @GetMapping("/home")
    public String home(HttpSession session) {
        if (!isLoggedIn(session)) return "redirect:/login";
        return "home";
    }

    // ---------- CREATE ----------

    @GetMapping("/create")
    public String showCreateForm(Model model, HttpSession session) {
        if (!isLoggedIn(session)) return "redirect:/login";
        model.addAttribute("employee", new Employee());
        return "create";
    }

    @PostMapping("/create")
    public String createEmployee(@Valid @ModelAttribute("employee") Employee employee,
                                  BindingResult result,
                                  Model model,
                                  HttpSession session) {
        if (!isLoggedIn(session)) return "redirect:/login";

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
    public String displayAll(Model model, HttpSession session) {
        if (!isLoggedIn(session)) return "redirect:/login";
        model.addAttribute("employees", employeeService.getAllEmployees());
        return "display";
    }

    // ---------- RAISE SALARY ----------

    @GetMapping("/raise-salary")
    public String showRaiseSalaryForm(Model model, HttpSession session) {
        if (!isLoggedIn(session)) return "redirect:/login";
        model.addAttribute("salaryRaiseRequest", new SalaryRaiseRequest());
        return "raise-salary";
    }

    @PostMapping("/raise-salary")
    public String raiseSalary(@Valid @ModelAttribute("salaryRaiseRequest") SalaryRaiseRequest request,
                               BindingResult result,
                               Model model,
                               HttpSession session) {
        if (!isLoggedIn(session)) return "redirect:/login";

        if (result.hasErrors()) {
            return "raise-salary";
        }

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

    // EXIT
    @GetMapping("/exit")
    public String exit(HttpSession session) {
        if (!isLoggedIn(session)) return "redirect:/login";
        return "exit";
    }
}