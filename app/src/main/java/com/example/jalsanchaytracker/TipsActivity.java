package com.example.jalsanchaytracker;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.LinearLayout;

import androidx.appcompat.app.AppCompatActivity;

public class TipsActivity extends AppCompatActivity {

    ImageView settingsBtn;

    LinearLayout homeBtn, logsBtn,
            addBtn, reportBtn, tipsBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_tips);

        settingsBtn = findViewById(R.id.settingsBtn);

        homeBtn = findViewById(R.id.homeBtn);

        logsBtn = findViewById(R.id.logsBtn);

        addBtn = findViewById(R.id.addBtn);

        reportBtn = findViewById(R.id.reportBtn);

        tipsBtn = findViewById(R.id.tipsBtn);

        settingsBtn.setOnClickListener(v -> {

            startActivity(new Intent(
                    TipsActivity.this,
                    SettingsActivity.class));
        });

        homeBtn.setOnClickListener(v -> {

            startActivity(new Intent(
                    TipsActivity.this,
                    DashboardActivity.class));
        });

        logsBtn.setOnClickListener(v -> {

            startActivity(new Intent(
                    TipsActivity.this,
                    HistoryActivity.class));
        });

        addBtn.setOnClickListener(v -> {

            startActivity(new Intent(
                    TipsActivity.this,
                    RainfallActivity.class));
        });

        reportBtn.setOnClickListener(v -> {

            startActivity(new Intent(
                    TipsActivity.this,
                    ReportActivity.class));
        });

        tipsBtn.setOnClickListener(v -> {

            startActivity(new Intent(
                    TipsActivity.this,
                    TipsActivity.class));
        });
    }
}