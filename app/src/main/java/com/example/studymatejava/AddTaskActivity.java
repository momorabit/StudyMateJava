package com.example.studymatejava;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class AddTaskActivity extends AppCompatActivity {

    EditText edtTitle, edtCourse, edtDate, edtNote;
    Button btnSaveTask;
    DBHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_task);

        // Connect XML views with Java
        edtTitle = findViewById(R.id.edtTitle);
        edtCourse = findViewById(R.id.edtCourse);
        edtDate = findViewById(R.id.edtDate);
        edtNote = findViewById(R.id.edtNote);
        btnSaveTask = findViewById(R.id.btnSaveTask);

        // Create database helper object
        dbHelper = new DBHelper(this);

        // Save task when button is clicked
        btnSaveTask.setOnClickListener(v -> {
            String title = edtTitle.getText().toString().trim();
            String course = edtCourse.getText().toString().trim();
            String date = edtDate.getText().toString().trim();
            String note = edtNote.getText().toString().trim();

            if (title.isEmpty() || course.isEmpty() || date.isEmpty()) {
                Toast.makeText(this, "Please fill title, course and date", Toast.LENGTH_SHORT).show();
            } else {
                boolean inserted = dbHelper.insertTask(title, course, date, note);

                if (inserted) {
                    Toast.makeText(this, "Task saved successfully", Toast.LENGTH_SHORT).show();

                    Intent intent = new Intent(AddTaskActivity.this, TaskListActivity.class);
                    startActivity(intent);
                    finish();
                } else {
                    Toast.makeText(this, "Error: task not saved", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}