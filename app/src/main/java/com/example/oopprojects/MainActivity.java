package com.example.oopprojects;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/**
 * Main Dashboard Activity
 * Shows stats overview and navigation buttons
 */
public class MainActivity extends AppCompatActivity {

    private EmployeeManager manager;
    private TextView tvTotalEmployees, tvDepartments, tvTodayPresent, tvTodayDate;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        manager = EmployeeManager.getInstance();

        // Bind views
        tvTotalEmployees = findViewById(R.id.tvTotalEmployees);
        tvDepartments = findViewById(R.id.tvDepartments);
        tvTodayPresent = findViewById(R.id.tvTodayPresent);
        tvTodayDate = findViewById(R.id.tvTodayDate);

        // Navigation cards
        LinearLayout cardAdd = findViewById(R.id.cardAddEmployee);
        LinearLayout cardView = findViewById(R.id.cardViewEmployees);
        LinearLayout cardAttendance = findViewById(R.id.cardAttendance);

        // Set today's date
        String today = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date());
        String displayDate = new SimpleDateFormat("EEEE, dd MMMM yyyy", Locale.getDefault()).format(new Date());
        tvTodayDate.setText(displayDate);

        // Navigate to Add Employee
        cardAdd.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AddEmployeeActivity.class);
            startActivity(intent);
        });

        // Navigate to Employee List
        cardView.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, EmployeeListActivity.class);
            startActivity(intent);
        });

        // Navigate to Attendance
        cardAttendance.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AttendanceActivity.class);
            startActivity(intent);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Refresh dashboard stats every time we return
        updateStats();
    }

    private void updateStats() {
        String today = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date());
        tvTotalEmployees.setText(String.valueOf(manager.getTotalEmployees()));
        tvDepartments.setText(String.valueOf(manager.getDepartments().size()));
        tvTodayPresent.setText(String.valueOf(manager.getTodayPresent(today)));
    }
}