/*
Name: Lucas Justiniano
Date: 2026-03-05
Assignment: SDC230 Performance Assessment - Classes
Description: Employee class that stores first name, last name, and monthly salary.
Includes constructor, getters, and setters with validation (salary must be >= 1000).
*/

public class Employee {

    private String firstName;
    private String lastName;
    private double monthlySalary;

    public Employee(String firstName, String lastName, double monthlySalary) {

        this.firstName = firstName;
        this.lastName = lastName;

        if (monthlySalary >= 1000) {
            this.monthlySalary = monthlySalary;
        } else {
            this.monthlySalary = 0.0;
        }
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public double getMonthlySalary() {
        return monthlySalary;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setMonthlySalary(double monthlySalary) {
        if (monthlySalary >= 1000) {
            this.monthlySalary = monthlySalary;
        }
    }
}
