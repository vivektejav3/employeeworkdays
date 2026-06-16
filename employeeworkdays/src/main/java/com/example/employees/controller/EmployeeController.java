package com.example.employees.controller;

import com.example.employees.model.Employee;
import com.example.employees.service.EmployeeService;
import org.springframework.web.bind.annotation.*;
import java.util.Collection;

@RestController
@RequestMapping("/employees")
public class EmployeeController {
    private final EmployeeService service;

    public EmployeeController(EmployeeService service){ this.service = service; }

    //Get all the employees
    @GetMapping
    public Collection<Employee> all(){ return service.getAll(); }

    //endpoint for employees work
    @PostMapping("/{id}/work")
    public Employee work(@PathVariable Long id,@RequestParam int days){
        return service.work(id,days);
    }

    //endpoint for employees vacation
    @PostMapping("/{id}/vacation")
    public Employee vacation(@PathVariable Long id,@RequestParam double days){
        return service.vacation(id,days);
    }
}