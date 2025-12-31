package com.example.todolistapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class TaskDetailsActivity extends AppCompatActivity {

    TextView titleTxt, descTxt, dateTxt;
    Button btnEdit, btnDelete;
    DBHelper dbHelper;
    int taskId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_task_details);

        titleTxt = findViewById(R.id.detail_title);
        descTxt = findViewById(R.id.detail_desc);
        dateTxt = findViewById(R.id.detail_date);
        btnEdit = findViewById(R.id.btn_edit_action);
        btnDelete = findViewById(R.id.btn_delete_action);
        dbHelper = new DBHelper(this);

        // استقبال البيانات
        Intent intent = getIntent();
        taskId = intent.getIntExtra("id", -1);
        titleTxt.setText(intent.getStringExtra("title"));
        descTxt.setText(intent.getStringExtra("desc"));
        dateTxt.setText(intent.getStringExtra("date"));

        btnDelete.setOnClickListener(v -> {
            dbHelper.deleteTask(taskId);
            Toast.makeText(this, "Task Deleted", Toast.LENGTH_SHORT).show();
            finish();
        });

        btnEdit.setOnClickListener(v -> {
            Intent editIntent = new Intent(this, EditTaskActivity.class);
            editIntent.putExtra("id", taskId);
            editIntent.putExtra("title", titleTxt.getText().toString());
            editIntent.putExtra("desc", descTxt.getText().toString());
            editIntent.putExtra("date", dateTxt.getText().toString());
            startActivity(editIntent);
            finish();
        });
    }
}