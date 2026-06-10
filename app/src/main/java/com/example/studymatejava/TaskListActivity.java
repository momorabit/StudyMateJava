package com.example.studymatejava;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class TaskListActivity extends AppCompatActivity {

    ListView listViewTasks;
    Button btnAddNewTask;
    DBHelper dbHelper;
    ArrayList<String> taskList;
    ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_task_list);

        // Connect XML views with Java
        listViewTasks = findViewById(R.id.listViewTasks);
        btnAddNewTask = findViewById(R.id.btnAddNewTask);

        // Create database helper object
        dbHelper = new DBHelper(this);

        // Open Add Task screen
        btnAddNewTask.setOnClickListener(v -> {
            Intent intent = new Intent(TaskListActivity.this, AddTaskActivity.class);
            startActivity(intent);
        });

        // Show tasks when screen opens
        loadTasks();
    }

    // This method loads tasks from SQLite and displays them in ListView
    private void loadTasks() {
        taskList = dbHelper.getAllTasks();

        if (taskList.isEmpty()) {
            Toast.makeText(this, "No tasks found", Toast.LENGTH_SHORT).show();
        }

        adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                taskList
        );

        listViewTasks.setAdapter(adapter);
    }

    @Override
    protected void onResume() {
        super.onResume();

        // Refresh task list when returning to this screen
        loadTasks();
    }
}