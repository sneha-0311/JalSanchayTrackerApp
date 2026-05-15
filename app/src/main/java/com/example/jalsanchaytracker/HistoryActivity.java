package com.example.jalsanchaytracker;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class HistoryActivity extends AppCompatActivity {

    TextView historyText;

    ImageView settingsBtn;

    LinearLayout homeBtn, logsBtn,
            addBtn, reportBtn, tipsBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_history);

        historyText = findViewById(R.id.historyText);

        settingsBtn = findViewById(R.id.settingsBtn);

        homeBtn = findViewById(R.id.homeBtn);

        logsBtn = findViewById(R.id.logsBtn);

        addBtn = findViewById(R.id.addBtn);

        reportBtn = findViewById(R.id.reportBtn);

        tipsBtn = findViewById(R.id.tipsBtn);

        SharedPreferences prefs =
                getSharedPreferences("RainData",
                        MODE_PRIVATE);

        String logs =
                prefs.getString("historyLogs",
                        "No entries yet. Start saving!");

        historyText.setText(logs);

        settingsBtn.setOnClickListener(v -> {

            startActivity(new Intent(
                    HistoryActivity.this,
                    SettingsActivity.class));
        });

        homeBtn.setOnClickListener(v -> {

            startActivity(new Intent(
                    HistoryActivity.this,
                    DashboardActivity.class));
        });

        logsBtn.setOnClickListener(v -> {

            startActivity(new Intent(
                    HistoryActivity.this,
                    HistoryActivity.class));
        });

        addBtn.setOnClickListener(v -> {

            startActivity(new Intent(
                    HistoryActivity.this,
                    RainfallActivity.class));
        });

        reportBtn.setOnClickListener(v -> {

            startActivity(new Intent(
                    HistoryActivity.this,
                    ReportActivity.class));
        });

        tipsBtn.setOnClickListener(v -> {

            startActivity(new Intent(
                    HistoryActivity.this,
                    TipsActivity.class));
        });
    }
}