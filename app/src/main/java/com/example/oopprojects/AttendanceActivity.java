package com.example.oopprojects;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import java.util.Map;

/**
 * Attendance Activity
 * Mark and view attendance for all employees or a specific employee
 */
public class AttendanceActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private AttendanceAdapter adapter;
    private TextView tvDate, tvSummary;
    private Button btnBack;
    private EmployeeManager manager;
    private ArrayList<Employee> employeeList;
    private String todayDate;
    private int specificEmployeeId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_attendance);

        manager = EmployeeManager.getInstance();

        // Check if launched for a specific employee
        specificEmployeeId = getIntent().getIntExtra("employee_id", -1);

        // Today's date
        todayDate = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date());
        String displayDate = new SimpleDateFormat("EEEE, dd MMMM yyyy", Locale.getDefault()).format(new Date());

        // Bind views
        tvDate = findViewById(R.id.tvAttendanceDate);
        tvSummary = findViewById(R.id.tvAttendanceSummary);
        recyclerView = findViewById(R.id.recyclerAttendance);
        btnBack = findViewById(R.id.btnAttendanceBack);

        tvDate.setText(displayDate);

        btnBack.setOnClickListener(v -> finish());

        // Build employee list
        if (specificEmployeeId != -1) {
            // Specific employee mode
            employeeList = new ArrayList<>();
            Employee emp = manager.findById(specificEmployeeId);
            if (emp != null) employeeList.add(emp);
        } else {
            // All employees mode
            employeeList = new ArrayList<>(manager.getAllEmployees());
        }

        // Set up RecyclerView
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new AttendanceAdapter(employeeList);
        recyclerView.setAdapter(adapter);

        updateSummary();
    }

    private void updateSummary() {
        int present = manager.getTodayPresent(todayDate);
        int total = manager.getTotalEmployees();
        int absent = total - present;
        tvSummary.setText("Today: " + present + " Present  |  " + absent + " Absent  |  " + total + " Total");
    }

    // ==================== Inner RecyclerView Adapter ====================

    class AttendanceAdapter extends RecyclerView.Adapter<AttendanceAdapter.AttendanceViewHolder> {

        private ArrayList<Employee> employees;

        public AttendanceAdapter(ArrayList<Employee> employees) {
            this.employees = employees;
        }

        @NonNull
        @Override
        public AttendanceViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.item_attendance, parent, false);
            return new AttendanceViewHolder(view);
        }

        @Override
        public void onBindViewHolder(@NonNull AttendanceViewHolder holder, int position) {
            Employee emp = employees.get(position);

            holder.tvName.setText(emp.getName());
            holder.tvDept.setText(emp.getDepartment());
            holder.tvId.setText("ID: " + emp.getEmployeeId());

            String status = emp.getAttendanceStatus(todayDate);
            updateStatusUI(holder, status);

            // Mark Present button
            holder.btnPresent.setOnClickListener(v -> {
                emp.markAttendance(todayDate, "Present");
                updateStatusUI(holder, "Present");
                updateSummary();
                Toast.makeText(AttendanceActivity.this,
                        emp.getName() + " marked Present ", Toast.LENGTH_SHORT).show();
            });

            // Mark Absent button
            holder.btnAbsent.setOnClickListener(v -> {
                emp.markAttendance(todayDate, "Absent");
                updateStatusUI(holder, "Absent");
                updateSummary();
                Toast.makeText(AttendanceActivity.this,
                        emp.getName() + " marked Absent ", Toast.LENGTH_SHORT).show();
            });
        }

        private void updateStatusUI(AttendanceViewHolder holder, String status) {
            holder.tvStatus.setText(status);
            if ("Present".equals(status)) {
                holder.tvStatus.setBackgroundTintList(
                        android.content.res.ColorStateList.valueOf(0xFF2E7D32));
                holder.tvStatus.setTextColor(0xFFFFFFFF);
            } else if ("Absent".equals(status)) {
                holder.tvStatus.setBackgroundTintList(
                        android.content.res.ColorStateList.valueOf(0xFFC62828));
                holder.tvStatus.setTextColor(0xFFFFFFFF);
            } else {
                holder.tvStatus.setBackgroundTintList(
                        android.content.res.ColorStateList.valueOf(0xFF616161));
                holder.tvStatus.setTextColor(0xFFFFFFFF);
            }
        }

        @Override
        public int getItemCount() {
            return employees.size();
        }

        class AttendanceViewHolder extends RecyclerView.ViewHolder {
            TextView tvName, tvDept, tvId, tvStatus;
            Button btnPresent, btnAbsent;

            public AttendanceViewHolder(@NonNull View itemView) {
                super(itemView);
                tvName = itemView.findViewById(R.id.tvAttEmpName);
                tvDept = itemView.findViewById(R.id.tvAttEmpDept);
                tvId = itemView.findViewById(R.id.tvAttEmpId);
                tvStatus = itemView.findViewById(R.id.tvAttStatus);
                btnPresent = itemView.findViewById(R.id.btnMarkPresent);
                btnAbsent = itemView.findViewById(R.id.btnMarkAbsent);
            }
        }
    }
}
