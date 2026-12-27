package com.jayeshgujar.oops.inheritance;

// Parent class
class Employee {

    String name;
    int id;

    void setEmployeeDetails(String name, int id) {
        this.name = name;
        this.id = id;
    }

    void displayEmployeeDetails() {
        System.out.println("Employee Name: " + name);
        System.out.println("Employee ID: " + id);
    }
}

// Child class
class Developer extends Employee {

    int devId;

    void setDeveloperId(int devId) {
        this.devId = devId;
    }

    void showDetails() {
        System.out.println("Developer ID: " + devId);
    }
}

// Main class
public class Inheritance {

    public static void main(String[] args) {

        // Object creation
        Developer dev = new Developer();

        // Assign values
        dev.setEmployeeDetails("Jayesh", 103);
        dev.setDeveloperId(101);

        // Display values
        dev.displayEmployeeDetails();
        dev.showDetails();
    }
}
