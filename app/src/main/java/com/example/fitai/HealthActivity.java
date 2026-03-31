package com.example.fitai;

import android.content.Intent;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class HealthActivity extends AppCompatActivity {

    EditText etHeight, etWeight;
    Button btnCalculate;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_health);

        etHeight = findViewById(R.id.etHeight);
        etWeight = findViewById(R.id.etWeight);
        btnCalculate = findViewById(R.id.btnCalculate);

        btnCalculate.setOnClickListener(v -> {
            double height = Double.parseDouble(etHeight.getText().toString()) / 100;
            double weight = Double.parseDouble(etWeight.getText().toString());

            double bmi = weight / (height * height);

            Intent intent = new Intent(this, ResultActivity.class);
            intent.putExtra("BMI", bmi);
            startActivity(intent);
        });
    }
}