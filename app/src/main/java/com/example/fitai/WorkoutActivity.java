package com.example.fitai;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class WorkoutActivity extends AppCompatActivity {

    TextView tvTimer;
    Button btnStop;

    int seconds = 0;
    boolean running = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_workout);

        tvTimer = findViewById(R.id.tvTimer);
        btnStop = findViewById(R.id.btnStop);

        runTimer();

        btnStop.setOnClickListener(v -> {
            running = false;

            Intent intent = new Intent(this, ResultActivity.class);
            intent.putExtra("TIME", seconds);
            startActivity(intent);
        });
    }

    private void runTimer() {
        new Thread(() -> {
            while (running) {
                try { Thread.sleep(1000); } catch (Exception e) {}

                seconds++;

                runOnUiThread(() -> {
                    int mins = seconds / 60;
                    int secs = seconds % 60;
                    tvTimer.setText(mins + ":" + String.format("%02d", secs));
                });
            }
        }).start();
    }
}