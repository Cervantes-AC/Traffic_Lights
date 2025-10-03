package com.example.trafficlights;

import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private View leftLight, rightLight;
    private Button btnStart, btnStop, btnManual;

    private Handler handler = new Handler();
    private boolean isRunning = false;
    private boolean reversed = false;

    // Manual cycle state tracker
    private int manualState = 0;
    // 0 = Green/Red, 1 = Yellow/Yellow (after green),
    // 2 = Red/Green, 3 = Yellow/Yellow (after red)

    private final Runnable trafficRunnable = new Runnable() {
        @Override
        public void run() {
            if (!isRunning) return;

            // Yellow phase
            leftLight.setBackgroundColor(Color.YELLOW);
            rightLight.setBackgroundColor(Color.YELLOW);

            handler.postDelayed(() -> {
                if (!isRunning) return;


                if (!reversed) {
                    leftLight.setBackgroundColor(Color.RED);
                    rightLight.setBackgroundColor(Color.GREEN);
                } else {
                    leftLight.setBackgroundColor(Color.GREEN);
                    rightLight.setBackgroundColor(Color.RED);
                }
                reversed = !reversed;

                // Next cycle after 4 sec
                handler.postDelayed(trafficRunnable, 2000);

            }, 1000); // Yellow lasts for 1 seconds
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        leftLight = findViewById(R.id.leftLight);
        rightLight = findViewById(R.id.rightLight);
        btnStart = findViewById(R.id.btnStart);
        btnStop = findViewById(R.id.btnStop);
        btnManual = findViewById(R.id.btnManual);

        leftLight.setBackgroundColor(Color.GREEN);
        rightLight.setBackgroundColor(Color.RED);
        btnStart.setOnClickListener(v -> startTrafficLight());
        btnStop.setOnClickListener(v -> stopTrafficLight());

        btnManual.setOnClickListener(v -> {
            switch (manualState) {
                case 0:
                    leftLight.setBackgroundColor(Color.YELLOW);
                    rightLight.setBackgroundColor(Color.YELLOW);
                    manualState = 1;
                    break;

                case 1:
                    leftLight.setBackgroundColor(Color.RED);
                    rightLight.setBackgroundColor(Color.GREEN);
                    manualState = 2;
                    break;

                case 2:
                    leftLight.setBackgroundColor(Color.YELLOW);
                    rightLight.setBackgroundColor(Color.YELLOW);
                    manualState = 3;
                    break;

                case 3:
                default:
                    leftLight.setBackgroundColor(Color.GREEN);
                    rightLight.setBackgroundColor(Color.RED);
                    manualState = 0;
                    break;
            }
        });
    }

    private void startTrafficLight() {
        if (!isRunning) {
            isRunning = true;
            reversed = false;
            handler.postDelayed(trafficRunnable, 2000); // Start after 2 seconds
        }
    }

    private void stopTrafficLight() {
        isRunning = false;
        handler.removeCallbacks(trafficRunnable);

        leftLight.setBackgroundColor(Color.GREEN);
        rightLight.setBackgroundColor(Color.RED);
        manualState = 0;
    }
}
