package com.example.employees.service;

import com.example.employees.model.*;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class EmployeeService {
    private final Map<Long, Employee> employees = new HashMap<>();

    @PostConstruct
    public void init(){
        long id=1;
        for(int i=0;i<10;i++) employees.put(id,new HourlyEmployee(id++));
        for(int i=0;i<10;i++) employees.put(id,new SalariedEmployee(id++));
        for(int i=0;i<10;i++) employees.put(id,new Manager(id++));
    }

    public Collection<Employee> getAll(){
        return employees.values();
    }

    public Employee work(Long id,int days){
        Employee e=employees.get(id); e.work(days);
        return e;
    }

    public Employee vacation(Long id,double days){
        Employee e=employees.get(id);
        e.takeVacation(days);
        return e;
    }
}