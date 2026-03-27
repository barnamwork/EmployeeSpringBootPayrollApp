package com.employeepayrollapp.controller;

import com.employeepayrollapp.model.Employee;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/employeepayrollservice")
public class EmployeePayrollController {

    private Map<Integer, Employee> data = new HashMap<>();
    private int counter = 1;

    @GetMapping("/")
    public String home() {
        return "Employee Payroll Service Running";
    }

    @GetMapping("/get/{id}")
    public Employee get(@PathVariable int id) {
        return data.get(id);
    }

    @PostMapping("/create")
    public Employee create(@RequestBody Employee emp) {
        emp.setId(counter);
        data.put(counter, emp);
        counter++;
        return emp;
    }

    @PutMapping("/update")
    public Employee update(@RequestBody Employee emp) {
        data.put(emp.getId(), emp);
        return emp;
    }

    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable int id) {
        data.remove(id);
        return "Deleted id " + id;
    }

}