package com.example.jalsanchaytracker;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class DashboardActivity extends AppCompatActivity {

    TextView totalWaterText, dailyGainText,
            monthlyAvgText, tankPercentText;

    View waterLevelView;

    LinearLayout addRainBtn, analyticsBtn,
            settingsBtn;

    // BOTTOM NAVIGATION

    LinearLayout homeBtn, logsBtn,
            addBtn, reportNavBtn, tipsBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_dashboard);

        // TEXT IDS

        totalWaterText = findViewById(R.id.totalWaterText);

        dailyGainText = findViewById(R.id.dailyGainText);

        monthlyAvgText = findViewById(R.id.monthlyAvgText);

        tankPercentText = findViewById(R.id.tankPercentText);

        waterLevelView = findViewById(R.id.waterLevelView);

        // TOP BUTTONS

        addRainBtn = findViewById(R.id.addRainBtn);

        analyticsBtn = findViewById(R.id.analyticsBtn);

        settingsBtn = findViewById(R.id.settingsBtn);

        // BOTTOM NAVIGATION

        homeBtn = findViewById(R.id.homeBtn);

        logsBtn = findViewById(R.id.logsBtn);

        addBtn = findViewById(R.id.addBtn);

        reportNavBtn = findViewById(R.id.reportNavBtn);

        tipsBtn = findViewById(R.id.tipsBtn);

        // LOAD SAVED DATA

        SharedPreferences prefs =
                getSharedPreferences("RainData", MODE_PRIVATE);

        int totalWater =
                prefs.getInt("totalWater", 0);

        int tankPercent =
                prefs.getInt("tankPercent", 0);

        // SET TEXT

        totalWaterText.setText(totalWater + " L");

        dailyGainText.setText("+" + totalWater + " L");

        monthlyAvgText.setText(totalWater + " L");

        tankPercentText.setText(tankPercent + "%");

        // WATER LEVEL HEIGHT

        ViewGroup.LayoutParams params =
                waterLevelView.getLayoutParams();

        params.height = tankPercent * 4;

        waterLevelView.setLayoutParams(params);

        // SETTINGS PAGE

        settingsBtn.setOnClickListener(v -> {

            startActivity(new Intent(
                    DashboardActivity.this,
                    SettingsActivity.class));

        });

        // ADD RAINFALL CARD

        addRainBtn.setOnClickListener(v -> {

            startActivity(new Intent(
                    DashboardActivity.this,
                    RainfallActivity.class));

        });

        // ANALYTICS CARD

        analyticsBtn.setOnClickListener(v -> {

            startActivity(new Intent(
                    DashboardActivity.this,
                    ReportActivity.class));

        });

        // HOME

        homeBtn.setOnClickListener(v -> {

            startActivity(new Intent(
                    DashboardActivity.this,
                    DashboardActivity.class));

        });

        // LOGS

        logsBtn.setOnClickListener(v -> {

            startActivity(new Intent(
                    DashboardActivity.this,
                    HistoryActivity.class));

        });

        // ADD BUTTON

        addBtn.setOnClickListener(v -> {

            startActivity(new Intent(
                    DashboardActivity.this,
                    RainfallActivity.class));

        });

        // REPORT BUTTON

        reportNavBtn.setOnClickListener(v -> {

            startActivity(new Intent(
                    DashboardActivity.this,
                    ReportActivity.class));

        });

        // TIPS BUTTON

        tipsBtn.setOnClickListener(v -> {

            startActivity(new Intent(
                    DashboardActivity.this,
                    TipsActivity.class));

        });

    }
}