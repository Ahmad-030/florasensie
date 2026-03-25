package com.nichenio.florasensie;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class EditPlantActivity extends AppCompatActivity {

    public static final String EXTRA_INDEX = "extra_index";
    public static final String EXTRA_PLANT_NAME = "extra_plant_name";
    public static final String EXTRA_CONDITION = "extra_condition";
    public static final String EXTRA_CARE_ACTION = "extra_care_action";

    private EditText etPlantName, etCondition, etCareAction;
    private int entryIndex;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_plant);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Edit Log");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        etPlantName = findViewById(R.id.etPlantName);
        etCondition = findViewById(R.id.etCondition);
        etCareAction = findViewById(R.id.etCareAction);
        Button btnUpdate = findViewById(R.id.btnUpdate);

        entryIndex = getIntent().getIntExtra(EXTRA_INDEX, -1);
        etPlantName.setText(getIntent().getStringExtra(EXTRA_PLANT_NAME));
        etCondition.setText(getIntent().getStringExtra(EXTRA_CONDITION));
        etCareAction.setText(getIntent().getStringExtra(EXTRA_CARE_ACTION));

        btnUpdate.setOnClickListener(v -> updateLog());
    }

    private void updateLog() {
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

        if (entryIndex >= 0) {
            PrefsHelper.updateEntry(this, entryIndex, plantName, condition, careAction);
            Toast.makeText(this, R.string.log_updated, Toast.LENGTH_SHORT).show();
        }
        finish();
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
