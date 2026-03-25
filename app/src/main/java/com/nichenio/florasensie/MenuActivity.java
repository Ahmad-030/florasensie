package com.nichenio.florasensie;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MenuActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);

        Button btnLogPlant = findViewById(R.id.btnLogPlant);
        Button btnHistory = findViewById(R.id.btnHistory);
        Button btnTips = findViewById(R.id.btnTips);
        Button btnAbout = findViewById(R.id.btnAbout);

        btnLogPlant.setOnClickListener(v ->
                startActivity(new Intent(this, LogPlantActivity.class)));

        btnHistory.setOnClickListener(v ->
                startActivity(new Intent(this, HistoryActivity.class)));

        btnTips.setOnClickListener(v ->
                startActivity(new Intent(this, TipsActivity.class)));

        btnAbout.setOnClickListener(v ->
                startActivity(new Intent(this, AboutActivity.class)));
    }
}
