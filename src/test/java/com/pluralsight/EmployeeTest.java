package com.pluralsight;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EmployeeTest {

    @Test
    void getGrossPay_returnsProductOfHoursWorkedAndPayRate() {
        //arrange: create object and initialize state as needed
        Employee employee = new Employee();
        employee.setHoursWorked(40);
        employee.setPayRate(75);
        double expectedPay = 3000;

        //act: call a method on the object and optionally get the result
        double actualPay = employee.getGrossPay();

        //assert: compare the expected result to the actual result
        assertEquals(expectedPay, actualPay);
    }

    @Test
    void name() {
    }
}