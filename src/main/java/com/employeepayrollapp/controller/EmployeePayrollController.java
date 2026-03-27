package com.employeepayrollapp.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmployeePayrollController {

    @GetMapping("/employeepayrollservice")
    public String getMessage() {
        return "Hello from Employee Payroll Service";
    }
}