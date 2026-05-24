package com.example.oopprojects;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;

/**
 * Add Employee Activity
 * Collects employee data and stores it using EmployeeManager
 */
public class AddEmployeeActivity extends AppCompatActivity {

    private TextInputEditText etName, etEmail, etPhone;
    private AutoCompleteTextView acDepartment, acPosition;
    private Button btnSave, btnCancel;
    private EmployeeManager manager;

    // Available departments and positions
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
        setContentView(R.layout.activity_add_employee);

        manager = EmployeeManager.getInstance();

        // Bind views
        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        etPhone = findViewById(R.id.etPhone);
        acDepartment = findViewById(R.id.acDepartment);
        acPosition = findViewById(R.id.acPosition);
        btnSave = findViewById(R.id.btnSave);
        btnCancel = findViewById(R.id.btnCancel);

        // Set up department dropdown
        ArrayAdapter<String> deptAdapter = new ArrayAdapter<>(this,
                android.R.layout.simple_dropdown_item_1line, departments);
        acDepartment.setAdapter(deptAdapter);

        // Set up position dropdown
        ArrayAdapter<String> posAdapter = new ArrayAdapter<>(this,
                android.R.layout.simple_dropdown_item_1line, positions);
        acPosition.setAdapter(posAdapter);

        // Save button
        btnSave.setOnClickListener(v -> saveEmployee());

        // Cancel button
        btnCancel.setOnClickListener(v -> finish());
    }

    private void saveEmployee() {
        String name = etName.getText() != null ? etName.getText().toString().trim() : "";
        String email = etEmail.getText() != null ? etEmail.getText().toString().trim() : "";
        String phone = etPhone.getText() != null ? etPhone.getText().toString().trim() : "";
        String department = acDepartment.getText().toString().trim();
        String position = acPosition.getText().toString().trim();

        // Validate inputs
        if (TextUtils.isEmpty(name)) {
            etName.setError("Name is required");
            etName.requestFocus();
            return;
        }
        if (TextUtils.isEmpty(department)) {
            acDepartment.setError("Department is required");
            acDepartment.requestFocus();
            return;
        }
        if (TextUtils.isEmpty(position)) {
            acPosition.setError("Position is required");
            acPosition.requestFocus();
            return;
        }

        // Add employee via EmployeeManager
        manager.addEmployee(name, department, email, phone, position);

        Toast.makeText(this, " Employee \"" + name + "\" added successfully!", Toast.LENGTH_SHORT).show();
        finish();
    }
}
