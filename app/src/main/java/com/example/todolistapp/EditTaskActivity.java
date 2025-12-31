package com.example.todolistapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class EditTaskActivity extends AppCompatActivity {

    EditText titleEd, descEd;
    Button btnUpdate;
    DBHelper dbHelper;
    int taskId;
    String date;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_task);

        // ربط العناصر بالواجهة
        titleEd = findViewById(R.id.edit_title);
        descEd = findViewById(R.id.edit_desc);
        btnUpdate = findViewById(R.id.btn_update);
        dbHelper = new DBHelper(this);

        // استقبال البيانات القديمة عشان نعدلها
        Intent intent = getIntent();
        taskId = intent.getIntExtra("id", -1);
        titleEd.setText(intent.getStringExtra("title"));
        descEd.setText(intent.getStringExtra("desc"));
        date = intent.getStringExtra("date");

        // زر التحديث
        btnUpdate.setOnClickListener(v -> {
            String newTitle = titleEd.getText().toString();
            String newDesc = descEd.getText().toString();

            if(newTitle.isEmpty()){
                Toast.makeText(this, "Title required", Toast.LENGTH_SHORT).show();
            } else {
                // حفظ التعديلات في قاعدة البيانات
                dbHelper.updateTask(new Task(taskId, newTitle, newDesc, date));
                Toast.makeText(this, "Task Updated", Toast.LENGTH_SHORT).show();

                // العودة للصفحة الرئيسية
                Intent mainIntent = new Intent(EditTaskActivity.this, MainActivity.class);
                mainIntent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(mainIntent);
                finish();
            }
        });
    }
}