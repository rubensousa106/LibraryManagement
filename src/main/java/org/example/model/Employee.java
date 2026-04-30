package org.example.model;

public class Employee extends Person {

    private String role;

    public Employee(String id, String name, String role) {
        super(id, name);
        this.role = role;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getDescription() {
        return "Employee: " + getName() + " (" + role + ")";
    }
}
