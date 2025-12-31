package com.example.todolistapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class AddTaskActivity extends AppCompatActivity {

    EditText titleInput, descInput;
    Button saveBtn;
    DBHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_task);

        titleInput = findViewById(R.id.add_title);
        descInput = findViewById(R.id.add_desc);
        saveBtn = findViewById(R.id.btn_save);
        dbHelper = new DBHelper(this);

        saveBtn.setOnClickListener(v -> {
            String title = titleInput.getText().toString();
            String desc = descInput.getText().toString();
            String date = new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault()).format(new Date());

            if (title.isEmpty()) {
                Toast.makeText(this, "Please enter a title", Toast.LENGTH_SHORT).show();
            } else {
                dbHelper.addTask(new Task(title, desc, date));
                Toast.makeText(this, "Task Added!", Toast.LENGTH_SHORT).show();
                finish(); // إغلاق الصفحة والعودة
            }
        });
    }
}