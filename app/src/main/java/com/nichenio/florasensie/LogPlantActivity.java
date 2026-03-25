package com.nichenio.florasensie;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class LogPlantActivity extends AppCompatActivity {

    private EditText etPlantName, etCondition, etCareAction;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_log_plant);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Log Plant");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        etPlantName = findViewById(R.id.etPlantName);
        etCondition = findViewById(R.id.etCondition);
        etCareAction = findViewById(R.id.etCareAction);
        Button btnSave = findViewById(R.id.btnSave);

        btnSave.setOnClickListener(v -> saveLog());
    }

    private void saveLog() {
        String plantName = etPlantName.getText().toString().trim();
        String condition = etCondition.getText().toString().trim();
        String careAction = etCareAction.getText().toString().trim();

        if (TextUtils.isEmpty(plantName)) {
            etPlantName.setError("Plant name is required");
            return;
        }
        if (TextUtils.isEmpty(condition)) {
            etCondition.setError("Condition is required");
            return;
        }
        if (TextUtils.isEmpty(careAction)) {
            etCareAction.setError("Care action is required");
            return;
        }

        PrefsHelper.saveEntry(this, plantName, condition, careAction);
        Toast.makeText(this, R.string.log_saved, Toast.LENGTH_SHORT).show();
        finish();
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
