package com.example.jalsanchaytracker;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class SettingsActivity extends AppCompatActivity {

    EditText roofAreaInput, tankCapacityInput, runoffInput;
    Button saveBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        roofAreaInput = findViewById(R.id.roofAreaInput);
        tankCapacityInput = findViewById(R.id.tankCapacityInput);
        runoffInput = findViewById(R.id.runoffInput);
        saveBtn = findViewById(R.id.saveBtn);

        SharedPreferences prefs = getSharedPreferences("RainData", MODE_PRIVATE);

        roofAreaInput.setText(
                String.valueOf(prefs.getFloat("roofArea", 100))
        );

        tankCapacityInput.setText(
                String.valueOf(prefs.getInt("tankCapacity", 10000))
        );

        runoffInput.setText(
                String.valueOf(prefs.getFloat("runoff", 0.85f))
        );

        saveBtn.setOnClickListener(v -> {

            String roofStr = roofAreaInput.getText().toString();
            String tankStr = tankCapacityInput.getText().toString();
            String runoffStr = runoffInput.getText().toString();

            if (roofStr.isEmpty() ||
                    tankStr.isEmpty() ||
                    runoffStr.isEmpty()) {

                Toast.makeText(
                        SettingsActivity.this,
                        "Please fill all fields",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            float roofArea = Float.parseFloat(roofStr);
            int tankCapacity = Integer.parseInt(tankStr);
            float runoff = Float.parseFloat(runoffStr);

            prefs.edit()
                    .putFloat("roofArea", roofArea)
                    .putInt("tankCapacity", tankCapacity)
                    .putFloat("runoff", runoff)
                    .apply();

            Toast.makeText(
                    SettingsActivity.this,
                    "Configuration Saved",
                    Toast.LENGTH_SHORT
            ).show();

            startActivity(new Intent(
                    SettingsActivity.this,
                    DashboardActivity.class
            ));

            finish();
        });
    }
}