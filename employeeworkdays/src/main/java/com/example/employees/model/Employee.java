package com.example.employees.model;

public abstract class Employee {
    private final Long id;
    protected double vacationDays = 0.0;

    public Employee(Long id) { this.id = id; }

    public Long getId() { return id; }
    public double getVacationDays() { return vacationDays; }

    protected abstract double yearlyVacationDays();

    public void work(int days) {
        if(days < 0 || days > 260) throw new IllegalArgumentException("Days must be 0-260");
        vacationDays += (yearlyVacationDays() / 260.0) * days; //  vacation proportionally based on days worked
    }

    public void takeVacation(double days) {
        if(days < 0 || days > vacationDays)
            throw new IllegalArgumentException("Insufficient vacation balance");
        vacationDays -= days; // Reduce available vacation balance
    }
}