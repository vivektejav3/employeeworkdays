package com.example.employees.model;
public class HourlyEmployee extends Employee {
    public HourlyEmployee(Long id){ super(id); }
    protected double yearlyVacationDays(){ return 10.0; }
}