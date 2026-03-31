package com.example.fitai;

import android.content.Intent;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText etWeight, etCalories;
    Button btnSave, btnStart;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etWeight = findViewById(R.id.etWeight);
        etCalories = findViewById(R.id.etCalories);
        btnSave = findViewById(R.id.btnSave);
        btnStart = findViewById(R.id.btnStartWorkout);

        // Save data
        btnSave.setOnClickListener(v -> {
            String weight = etWeight.getText().toString();
            String calories = etCalories.getText().toString();

            if (weight.isEmpty() || calories.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Saved!", Toast.LENGTH_SHORT).show();
            }
        });

        // Start workout
        btnStart.setOnClickListener(v -> {
            startActivity(new Intent(this, WorkoutActivity.class));
        });
    }
}