package com.example.employeeworkdays;

import com.example.employees.model.HourlyEmployee;
import com.example.employees.model.Manager;
import com.example.employees.model.SalariedEmployee;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class EmployeeworkdaysApplicationTests {

	@Test
	void contextLoads() {
	}

	@Test
	void hourlyEmployeeShouldAccumulateVacation() {
		HourlyEmployee employee = new HourlyEmployee(1L);

		employee.work(130);

		assertEquals(5.0, employee.getVacationDays(), 0.001);
	}

	@Test
	void salariedEmployeeShouldAccumulateVacation() {
		SalariedEmployee employee = new SalariedEmployee(11L);

		employee.work(260);

		assertEquals(15.0, employee.getVacationDays(), 0.001);
	}

	@Test
	void managerShouldAccumulateVacation() {
		Manager manager = new Manager(21L);

		manager.work(260);

		assertEquals(30.0, manager.getVacationDays(), 0.001);
	}

	@Test
	void employeeShouldTakeVacation() {
		HourlyEmployee employee = new HourlyEmployee(1L);

		employee.work(260);
		employee.takeVacation(4);

		assertEquals(6.0, employee.getVacationDays(), 0.001);
	}

	@Test
	void shouldThrowExceptionWhenTakingMoreVacationThanAvailable() {
		HourlyEmployee employee = new HourlyEmployee(1L);

		assertThrows(IllegalArgumentException.class, () -> employee.takeVacation(1));
	}

	@Test
	void shouldThrowExceptionForMoreThan260WorkDays() {
		HourlyEmployee employee = new HourlyEmployee(1L);

		assertThrows(IllegalArgumentException.class, () -> employee.work(300));
	}
}
