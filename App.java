/*
Name: Lucas Justiniano
Date: 2026-03-05
Assignment: SDC230 Performance Assessment - Classes
Description: Main application that creates Employee objects and displays employee information.
*/

public class App {

    public static void main(String[] args) {

        System.out.println("Lucas Justiniano - Week 1 PA Classes");
        System.out.println();

        Employee emp1 = new Employee("John", "Jones", 500);
        Employee emp2 = new Employee("Jane", "Jamison", 2500);

        System.out.println("Initial information for each employee");

        printEmployee(emp1);
        System.out.println();
        printEmployee(emp2);
        System.out.println();

        emp1.setLastName("Smith");
        emp2.setFirstName("Janey");

        emp1.setMonthlySalary(1500);
        emp2.setMonthlySalary(2750);

        System.out.println("Updated information for each employee");

        printEmployee(emp1);
        System.out.println();
        printEmployee(emp2);
    }

    public static void printEmployee(Employee e) {
        System.out.println("Name: " + e.getFirstName() + " " + e.getLastName());
        System.out.printf("Monthly Salary: $%.2f%n", e.getMonthlySalary());
    }
}
