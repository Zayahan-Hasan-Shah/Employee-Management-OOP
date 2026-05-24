package com.example.oopprojects;

import java.util.ArrayList;
import java.util.List;

/**
 * EmployeeManager class using OOP concepts:
 * - Singleton Pattern: only one instance manages all employees
 * - Manages an ArrayList of Employee objects
 * - CRUD operations: Create, Read, Update, Delete
 */
public class EmployeeManager {

    // Singleton instance
    private static EmployeeManager instance;

    // List of employees (using ArrayList)
    private ArrayList<Employee> employeeList;

    // Auto-increment ID counter
    private int nextId;

    // Private constructor (Singleton)
    private EmployeeManager() {
        employeeList = new ArrayList<>();
        nextId = 1001;
        loadSampleData();
    }


    // Get the single instance of EmployeeManager

    public static EmployeeManager getInstance() {
        if (instance == null) {
            instance = new EmployeeManager();
        }
        return instance;
    }

    // ==================== CRUD Operations ====================


    // Add a new employee

    public void addEmployee(String name, String department, String email, String phone, String position) {
        Employee emp = new Employee(nextId++, name, department, email, phone, position);
        employeeList.add(emp);
    }


    // Get all employees

    public ArrayList<Employee> getAllEmployees() {
        return employeeList;
    }

    // Find employee by ID
    public Employee findById(int id) {
        for (Employee emp : employeeList) {
            if (emp.getEmployeeId() == id) {
                return emp;
            }
        }
        return null;
    }

    // Find employee by list position (index)
    public Employee findByIndex(int index) {
        if (index >= 0 && index < employeeList.size()) {
            return employeeList.get(index);
        }
        return null;
    }

    // Update Employee by Id
    public boolean updateEmployee(int id, String name, String department, String email, String phone, String position) {
        Employee emp = findById(id);
        if (emp != null) {
            emp.setName(name);
            emp.setDepartment(department);
            emp.setEmail(email);
            emp.setPhone(phone);
            emp.setPosition(position);
            return true;
        }
        return false;
    }

    // Delete Employee By id
    public boolean deleteEmployee(int id) {
        Employee toRemove = findById(id);
        if (toRemove != null) {
            employeeList.remove(toRemove);
            return true;
        }
        return false;
    }

    // Search Employee by name or dept
    public ArrayList<Employee> searchEmployees(String query) {
        ArrayList<Employee> results = new ArrayList<>();
        String lowerQuery = query.toLowerCase();
        for (Employee emp : employeeList) {
            if (emp.getName().toLowerCase().contains(lowerQuery) ||
                    emp.getDepartment().toLowerCase().contains(lowerQuery) ||
                    emp.getPosition().toLowerCase().contains(lowerQuery)) {
                results.add(emp);
            }
        }
        return results;
    }

    // total no of employees
    public int getTotalEmployees() {
        return employeeList.size();
    }

    // total present today across all employee
    public int getTodayPresent(String todayDate) {
        int count = 0;
        for (Employee emp : employeeList) {
            if ("Present".equals(emp.getAttendanceStatus(todayDate))) {
                count++;
            }
        }
        return count;
    }

    // get dept list
    public ArrayList<String> getDepartments() {
        ArrayList<String> departments = new ArrayList<>();
        for (Employee emp : employeeList) {
            if (!departments.contains(emp.getDepartment())) {
                departments.add(emp.getDepartment());
            }
        }
        return departments;
    }

    //  Sample Data

    // sample data
    private void loadSampleData() {
        addEmployee("Ahmed Ali", "Software Engineering", "ahmed.ali@company.com", "+92-300-1234567", "Senior Developer");
        addEmployee("Sara Khan", "Human Resources", "sara.khan@company.com", "+92-321-9876543", "HR Manager");
        addEmployee("Usman Tariq", "Finance", "usman.tariq@company.com", "+92-333-4567890", "Accountant");
        addEmployee("Fatima Malik", "Software Engineering", "fatima.malik@company.com", "+92-311-2345678", "Junior Developer");
        addEmployee("Bilal Hassan", "Marketing", "bilal.hassan@company.com", "+92-345-6789012", "Marketing Lead");
    }
}
