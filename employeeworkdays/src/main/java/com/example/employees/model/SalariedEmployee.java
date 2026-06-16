package com.example.employees.model;
public class SalariedEmployee extends Employee {
    public SalariedEmployee(Long id){ super(id); }
    protected double yearlyVacationDays(){ return 15.0; }
}