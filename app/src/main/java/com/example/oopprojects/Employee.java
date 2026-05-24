package com.example.oopprojects;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * Employee class using OOP concepts:
 * - Encapsulation: private fields with getters/setters
 * - Serializable: allows passing between Activities
 */
public class Employee implements Serializable {

    // Private fields (Encapsulation)
    private int employeeId;
    private String name;
    private String department;
    private String email;
    private String phone;
    private String position;

    // Attendance: key = date string (e.g. "2024-05-24"), value = "Present" / "Absent"
    private Map<String, String> attendanceRecord;

    // Constructor
    public Employee(int employeeId, String name, String department, String email, String phone, String position) {
        this.employeeId = employeeId;
        this.name = name;
        this.department = department;
        this.email = email;
        this.phone = phone;
        this.position = position;
        this.attendanceRecord = new HashMap<>();
    }

    //  Getters

    public int getEmployeeId() {
        return employeeId;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public String getPosition() {
        return position;
    }

    public Map<String, String> getAttendanceRecord() {
        return attendanceRecord;
    }

    // Setters

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    //  Attendance Methods

    /**
     * Mark attendance for a specific date
     * @param date  Date string in format "YYYY-MM-DD"
     * @param status "Present" or "Absent"
     */
    public void markAttendance(String date, String status) {
        attendanceRecord.put(date, status);
    }

    // get attendance status for a specific data
    public String getAttendanceStatus(String date) {
        return attendanceRecord.getOrDefault(date, "Not Marked");
    }

    // count total present days
    public int getTotalPresent() {
        int count = 0;
        for (String status : attendanceRecord.values()) {
            if ("Present".equals(status)) count++;
        }
        return count;
    }

    // count total absent days
    public int getTotalAbsent() {
        int count = 0;
        for (String status : attendanceRecord.values()) {
            if ("Absent".equals(status)) count++;
        }
        return count;
    }

    // get total days marked
    public int getTotalDaysMarked() {
        return attendanceRecord.size();
    }

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + employeeId +
                ", name='" + name + '\'' +
                ", department='" + department + '\'' +
                ", position='" + position + '\'' +
                '}';
    }
}
