package com.example.oopprojects;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;

/**
 * Employee Detail Activity
 * Displays employee info + allows Update and Delete
 */
public class EmployeeDetailActivity extends AppCompatActivity {

    private TextView tvEmpId, tvAttendanceSummary, tvAvatarLarge;
    private TextInputEditText etName, etEmail, etPhone;
    private AutoCompleteTextView acDepartment, acPosition;
    private Button btnUpdate, btnDelete, btnBack, btnAttendance;

    private EmployeeManager manager;
    private Employee currentEmployee;

    private String[] departments = {
            "Software Engineering", "Human Resources", "Finance",
            "Marketing", "Operations", "Sales", "IT Support", "Management"
    };

    private String[] positions = {
            "Manager", "Senior Developer", "Junior Developer", "HR Manager",
            "Accountant", "Marketing Lead", "Sales Executive", "IT Specialist",
            "Team Lead", "Intern", "Director", "Analyst"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_employee_detail);

        manager = EmployeeManager.getInstance();

        // Get employee ID from intent
        int employeeId = getIntent().getIntExtra("employee_id", -1);
        currentEmployee = manager.findById(employeeId);

        if (currentEmployee == null) {
            Toast.makeText(this, "Employee not found!", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        // Bind views
        tvEmpId = findViewById(R.id.tvEmpIdDetail);
        tvAttendanceSummary = findViewById(R.id.tvAttendanceSummary);
        tvAvatarLarge = findViewById(R.id.tvAvatarLarge);
        etName = findViewById(R.id.etDetailName);
        etEmail = findViewById(R.id.etDetailEmail);
        etPhone = findViewById(R.id.etDetailPhone);
        acDepartment = findViewById(R.id.acDetailDepartment);
        acPosition = findViewById(R.id.acDetailPosition);
        btnUpdate = findViewById(R.id.btnUpdate);
        btnDelete = findViewById(R.id.btnDelete);
        btnBack = findViewById(R.id.btnDetailBack);
        btnAttendance = findViewById(R.id.btnViewAttendance);

        // Set up dropdowns
        ArrayAdapter<String> deptAdapter = new ArrayAdapter<>(this,
                android.R.layout.simple_dropdown_item_1line, departments);
        acDepartment.setAdapter(deptAdapter);

        ArrayAdapter<String> posAdapter = new ArrayAdapter<>(this,
                android.R.layout.simple_dropdown_item_1line, positions);
        acPosition.setAdapter(posAdapter);

        // Populate fields
        populateFields();

        // Update employee
        btnUpdate.setOnClickListener(v -> updateEmployee());

        // Delete employee
        btnDelete.setOnClickListener(v -> confirmDelete());

        // Back
        btnBack.setOnClickListener(v -> finish());

        // View Attendance
        btnAttendance.setOnClickListener(v -> {
            Intent intent = new Intent(EmployeeDetailActivity.this, AttendanceActivity.class);
            intent.putExtra("employee_id", currentEmployee.getEmployeeId());
            startActivity(intent);
        });
    }

    private void populateFields() {
        tvEmpId.setText("Employee ID: #" + currentEmployee.getEmployeeId());
        etName.setText(currentEmployee.getName());
        etEmail.setText(currentEmployee.getEmail());
        etPhone.setText(currentEmployee.getPhone());
        acDepartment.setText(currentEmployee.getDepartment(), false);
        acPosition.setText(currentEmployee.getPosition(), false);

        // Set large avatar initials
        String initials = getInitials(currentEmployee.getName());
        tvAvatarLarge.setText(initials);

        // Attendance summary
        int present = currentEmployee.getTotalPresent();
        int absent = currentEmployee.getTotalAbsent();
        int total = currentEmployee.getTotalDaysMarked();
        tvAttendanceSummary.setText("📅 Attendance: " + present + " Present | " + absent + " Absent | " + total + " Days Marked");
    }

    private void updateEmployee() {
        String name = etName.getText() != null ? etName.getText().toString().trim() : "";
        String email = etEmail.getText() != null ? etEmail.getText().toString().trim() : "";
        String phone = etPhone.getText() != null ? etPhone.getText().toString().trim() : "";
        String department = acDepartment.getText().toString().trim();
        String position = acPosition.getText().toString().trim();

        if (TextUtils.isEmpty(name)) {
            etName.setError("Name is required");
            etName.requestFocus();
            return;
        }
        if (TextUtils.isEmpty(department)) {
            acDepartment.setError("Department is required");
            return;
        }
        if (TextUtils.isEmpty(position)) {
            acPosition.setError("Position is required");
            return;
        }

        boolean success = manager.updateEmployee(currentEmployee.getEmployeeId(), name, department, email, phone, position);
        if (success) {
            Toast.makeText(this, "✅ Employee updated successfully!", Toast.LENGTH_SHORT).show();
            populateFields(); // Refresh display
        } else {
            Toast.makeText(this, "❌ Update failed!", Toast.LENGTH_SHORT).show();
        }
    }

    private void confirmDelete() {
        new AlertDialog.Builder(this)
                .setTitle("Delete Employee")
                .setMessage("Are you sure you want to delete " + currentEmployee.getName() + "?\n\nThis action cannot be undone.")
                .setPositiveButton("Delete", (dialog, which) -> {
                    boolean success = manager.deleteEmployee(currentEmployee.getEmployeeId());
                    if (success) {
                        Toast.makeText(this, "🗑️ Employee deleted!", Toast.LENGTH_SHORT).show();
                        finish();
                    } else {
                        Toast.makeText(this, "❌ Delete failed!", Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    private String getInitials(String name) {
        String[] parts = name.trim().split("\\s+");
        if (parts.length >= 2) {
            return String.valueOf(parts[0].charAt(0)).toUpperCase() +
                    String.valueOf(parts[1].charAt(0)).toUpperCase();
        } else if (parts.length == 1 && !parts[0].isEmpty()) {
            return String.valueOf(parts[0].charAt(0)).toUpperCase();
        }
        return "?";
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (currentEmployee != null) {
            populateFields();
        }
    }
}
