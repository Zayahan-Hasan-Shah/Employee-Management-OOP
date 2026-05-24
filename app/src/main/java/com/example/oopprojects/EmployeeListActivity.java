package com.example.oopprojects;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.textfield.TextInputEditText;

import java.util.ArrayList;

/**
 * Employee List Activity
 * Shows all employees in a RecyclerView with search functionality
 */
public class EmployeeListActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private EmployeeAdapter adapter;
    private TextInputEditText etSearch;
    private TextView tvNoResults;
    private EmployeeManager manager;
    private ArrayList<Employee> displayList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_employee_list);

        manager = EmployeeManager.getInstance();

        // Bind views
        recyclerView = findViewById(R.id.recyclerView);
        etSearch = findViewById(R.id.etSearch);
        tvNoResults = findViewById(R.id.tvNoResults);

        // Set up RecyclerView
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        displayList = new ArrayList<>(manager.getAllEmployees());
        adapter = new EmployeeAdapter(displayList);
        recyclerView.setAdapter(adapter);

        // Back button
        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        // Add employee button
        findViewById(R.id.btnAddNew).setOnClickListener(v -> {
            Intent intent = new Intent(EmployeeListActivity.this, AddEmployeeActivity.class);
            startActivity(intent);
        });

        // Search functionality
        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterEmployees(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        updateNoResultsVisibility();
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Refresh list on return
        String query = etSearch.getText() != null ? etSearch.getText().toString() : "";
        filterEmployees(query);
    }

    private void filterEmployees(String query) {
        displayList.clear();
        if (query.isEmpty()) {
            displayList.addAll(manager.getAllEmployees());
        } else {
            displayList.addAll(manager.searchEmployees(query));
        }
        adapter.notifyDataSetChanged();
        updateNoResultsVisibility();
    }

    private void updateNoResultsVisibility() {
        if (displayList.isEmpty()) {
            tvNoResults.setVisibility(View.VISIBLE);
            recyclerView.setVisibility(View.GONE);
        } else {
            tvNoResults.setVisibility(View.GONE);
            recyclerView.setVisibility(View.VISIBLE);
        }
    }

    // Inner RecyclerView Adapter

    class EmployeeAdapter extends RecyclerView.Adapter<EmployeeAdapter.EmployeeViewHolder> {

        private ArrayList<Employee> employees;

        public EmployeeAdapter(ArrayList<Employee> employees) {
            this.employees = employees;
        }

        @NonNull
        @Override
        public EmployeeViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.item_employee, parent, false);
            return new EmployeeViewHolder(view);
        }

        @Override
        public void onBindViewHolder(@NonNull EmployeeViewHolder holder, int position) {
            Employee emp = employees.get(position);

            holder.tvName.setText(emp.getName());
            holder.tvId.setText("ID: " + emp.getEmployeeId());
            holder.tvDepartment.setText(emp.getDepartment());
            holder.tvPosition.setText(emp.getPosition());

            // Set initials avatar
            String initials = getInitials(emp.getName());
            holder.tvAvatar.setText(initials);

            // Set avatar background color based on position
            int[] colors = {
                    0xFF1565C0, 0xFF2E7D32, 0xFF6A1B9A,
                    0xFFE65100, 0xFF00695C, 0xFFC62828
            };
            holder.tvAvatar.setBackgroundTintList(
                    android.content.res.ColorStateList.valueOf(colors[position % colors.length])
            );

            // Click to view details
            holder.itemView.setOnClickListener(v -> {
                Intent intent = new Intent(EmployeeListActivity.this, EmployeeDetailActivity.class);
                intent.putExtra("employee_id", emp.getEmployeeId());
                startActivity(intent);
            });
        }

        @Override
        public int getItemCount() {
            return employees.size();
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

        class EmployeeViewHolder extends RecyclerView.ViewHolder {
            TextView tvName, tvId, tvDepartment, tvPosition, tvAvatar;

            public EmployeeViewHolder(@NonNull View itemView) {
                super(itemView);
                tvName = itemView.findViewById(R.id.tvEmpName);
                tvId = itemView.findViewById(R.id.tvEmpId);
                tvDepartment = itemView.findViewById(R.id.tvEmpDepartment);
                tvPosition = itemView.findViewById(R.id.tvEmpPosition);
                tvAvatar = itemView.findViewById(R.id.tvAvatar);
            }
        }
    }
}
