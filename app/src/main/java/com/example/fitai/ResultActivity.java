package com.example.fitai;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ResultActivity extends AppCompatActivity {

    TextView tvResult, tvAdvice;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        tvResult = findViewById(R.id.tvResult);
        tvAdvice = findViewById(R.id.tvAdvice);

        int time = getIntent().getIntExtra("TIME", 0);
        int calories = time * 5;

        tvResult.setText("Time: " + time + " sec");
        tvAdvice.setText("Calories: " + calories);
    }
}