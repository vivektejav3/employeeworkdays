package com.example.employees.model;
public class Manager extends SalariedEmployee {
    public Manager(Long id){ super(id); }
    @Override
    protected double yearlyVacationDays(){ return 30.0; }
}