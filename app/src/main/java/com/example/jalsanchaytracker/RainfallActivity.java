package com.example.jalsanchaytracker;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class RainfallActivity extends AppCompatActivity {

    SeekBar rainfallSeekBar;
    TextView rainfallValue;
    EditText manualInput;
    Button confirmBtn, cancelBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_rainfall);

        rainfallSeekBar = findViewById(R.id.rainfallSeekBar);
        rainfallValue = findViewById(R.id.rainfallValue);
        manualInput = findViewById(R.id.manualInput);
        confirmBtn = findViewById(R.id.confirmBtn);
        cancelBtn = findViewById(R.id.cancelBtn);

        rainfallSeekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                rainfallValue.setText(progress + " mm");
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
            }
        });

        confirmBtn.setOnClickListener(v -> {

            int rainfall;

            if (!manualInput.getText().toString().isEmpty()) {
                rainfall = Integer.parseInt(manualInput.getText().toString());
            } else {
                rainfall = rainfallSeekBar.getProgress();
            }

            SharedPreferences prefs =
                    getSharedPreferences("RainData", MODE_PRIVATE);

            float roofArea = prefs.getFloat("roofArea", 100);

            float runoff = prefs.getFloat("runoff", 0.85f);

            int tankCapacity = prefs.getInt("tankCapacity", 10000);

            int oldTotal = prefs.getInt("totalWater", 0);

            double calculatedWater =
                    roofArea * rainfall * 0.0929 * runoff;

            int addedWater = (int) calculatedWater;

            int newTotal = oldTotal + addedWater;

            int tankLevel =
                    (newTotal * 100) / tankCapacity;

            if (tankLevel > 100) {
                tankLevel = 100;
            }

            String oldLogs = prefs.getString("historyLogs", "");

            String currentDate = new SimpleDateFormat(
                    "dd MMM yyyy - hh:mm a",
                    Locale.getDefault()
            ).format(new Date());

            String newEntry =
                    "Date: " + currentDate +
                            "\nRainfall Added: " + rainfall + " mm" +
                            "\nTotal Water: " + newTotal + " L" +
                            "\nTank Level: " + tankLevel + "%" +
                            "\n----------------------\n\n";

            String updatedLogs = newEntry + oldLogs;

            prefs.edit()
                    .putInt("totalWater", newTotal)
                    .putInt("tankLevel", tankLevel)
                    .putString("historyLogs", updatedLogs)
                    .apply();

            startActivity(new Intent(
                    RainfallActivity.this,
                    DashboardActivity.class
            ));

            finish();
        });

        cancelBtn.setOnClickListener(v -> finish());
    }
}