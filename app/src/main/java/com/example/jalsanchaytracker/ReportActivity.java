package com.example.jalsanchaytracker;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.LinearLayout;

import androidx.appcompat.app.AppCompatActivity;

public class ReportActivity extends AppCompatActivity {

    ImageView settingsBtn;

    LinearLayout homeBtn, logsBtn,
            addBtn, reportBtn, tipsBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_report);

        settingsBtn = findViewById(R.id.settingsBtn);

        homeBtn = findViewById(R.id.homeBtn);
        logsBtn = findViewById(R.id.logsBtn);
        addBtn = findViewById(R.id.addBtn);
        reportBtn = findViewById(R.id.reportBtn);
        tipsBtn = findViewById(R.id.tipsBtn);

        // SETTINGS

        settingsBtn.setOnClickListener(v -> {

            startActivity(new Intent(
                    ReportActivity.this,
                    SettingsActivity.class));

        });

        // HOME

        homeBtn.setOnClickListener(v -> {

            startActivity(new Intent(
                    ReportActivity.this,
                    DashboardActivity.class));

        });

        // LOGS

        logsBtn.setOnClickListener(v -> {

            startActivity(new Intent(
                    ReportActivity.this,
                    HistoryActivity.class));

        });

        // ADD

        addBtn.setOnClickListener(v -> {

            startActivity(new Intent(
                    ReportActivity.this,
                    RainfallActivity.class));

        });

        // REPORT

        reportBtn.setOnClickListener(v -> {

        });

        // TIPS

        tipsBtn.setOnClickListener(v -> {

            startActivity(new Intent(
                    ReportActivity.this,
                    TipsActivity.class));

        });
    }
}
