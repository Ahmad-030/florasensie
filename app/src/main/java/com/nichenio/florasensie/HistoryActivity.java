package com.nichenio.florasensie;

import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import java.util.List;

public class HistoryActivity extends AppCompatActivity {

    private LinearLayout llHistoryContainer;
    private TextView tvNoHistory;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_history);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("History");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        llHistoryContainer = findViewById(R.id.llHistoryContainer);
        tvNoHistory = findViewById(R.id.tvNoHistory);
        Button btnClearAll = findViewById(R.id.btnClearAll);

        btnClearAll.setOnClickListener(v -> confirmClearAll());

        loadHistory();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadHistory();
    }

    private void loadHistory() {
        llHistoryContainer.removeAllViews();
        List<String[]> history = PrefsHelper.getHistory(this);

        if (history.isEmpty()) {
            tvNoHistory.setVisibility(android.view.View.VISIBLE);
            return;
        }
        tvNoHistory.setVisibility(android.view.View.GONE);

        for (int i = 0; i < history.size(); i++) {
            final int index = i;
            String[] entry = history.get(i);
            String plantName = entry.length > 0 ? entry[0] : "";
            String condition = entry.length > 1 ? entry[1] : "";
            String careAction = entry.length > 2 ? entry[2] : "";
            String timestamp = entry.length > 3 ? entry[3] : "";

            // Card container
            LinearLayout card = new LinearLayout(this);
            card.setOrientation(LinearLayout.VERTICAL);
            card.setBackgroundColor(Color.WHITE);
            LinearLayout.LayoutParams cardParams = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT);
            cardParams.setMargins(0, 0, 0, 16);
            card.setLayoutParams(cardParams);
            card.setPadding(20, 16, 20, 16);

            // Plant name
            TextView tvName = new TextView(this);
            tvName.setText("🌿 " + plantName);
            tvName.setTextSize(16f);
            tvName.setTypeface(null, Typeface.BOLD);
            tvName.setTextColor(Color.parseColor("#2E7D32"));
            tvName.setPadding(0, 0, 0, 6);
            card.addView(tvName);

            // Condition
            TextView tvCondition = new TextView(this);
            tvCondition.setText("Condition: " + condition);
            tvCondition.setTextSize(14f);
            tvCondition.setTextColor(Color.parseColor("#1B2E1C"));
            tvCondition.setPadding(0, 0, 0, 4);
            card.addView(tvCondition);

            // Care action
            TextView tvCare = new TextView(this);
            tvCare.setText("Care: " + careAction);
            tvCare.setTextSize(14f);
            tvCare.setTextColor(Color.parseColor("#1B2E1C"));
            tvCare.setPadding(0, 0, 0, 4);
            card.addView(tvCare);

            // Timestamp
            if (!timestamp.isEmpty()) {
                TextView tvTime = new TextView(this);
                tvTime.setText(timestamp);
                tvTime.setTextSize(12f);
                tvTime.setTextColor(Color.parseColor("#4A6741"));
                tvTime.setPadding(0, 0, 0, 8);
                card.addView(tvTime);
            }

            // Button row
            LinearLayout btnRow = new LinearLayout(this);
            btnRow.setOrientation(LinearLayout.HORIZONTAL);
            btnRow.setGravity(Gravity.END);

            Button btnEdit = new Button(this);
            btnEdit.setText("Edit");
            btnEdit.setTextSize(13f);
            btnEdit.setBackgroundTintList(android.content.res.ColorStateList.valueOf(Color.parseColor("#2E7D32")));
            btnEdit.setTextColor(Color.WHITE);
            LinearLayout.LayoutParams editParams = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.WRAP_CONTENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT);
            editParams.setMargins(0, 0, 12, 0);
            btnEdit.setLayoutParams(editParams);

            Button btnDelete = new Button(this);
            btnDelete.setText("Delete");
            btnDelete.setTextSize(13f);
            btnDelete.setBackgroundTintList(android.content.res.ColorStateList.valueOf(Color.parseColor("#C62828")));
            btnDelete.setTextColor(Color.WHITE);

            btnEdit.setOnClickListener(v -> {
                Intent intent = new Intent(HistoryActivity.this, EditPlantActivity.class);
                intent.putExtra(EditPlantActivity.EXTRA_INDEX, index);
                intent.putExtra(EditPlantActivity.EXTRA_PLANT_NAME, plantName);
                intent.putExtra(EditPlantActivity.EXTRA_CONDITION, condition);
                intent.putExtra(EditPlantActivity.EXTRA_CARE_ACTION, careAction);
                startActivity(intent);
            });

            btnDelete.setOnClickListener(v -> {
                new AlertDialog.Builder(this)
                        .setTitle("Delete Log")
                        .setMessage("Delete this plant log?")
                        .setPositiveButton("Delete", (dialog, which) -> {
                            PrefsHelper.deleteEntry(this, index);
                            Toast.makeText(this, R.string.log_deleted, Toast.LENGTH_SHORT).show();
                            loadHistory();
                        })
                        .setNegativeButton("Cancel", null)
                        .show();
            });

            btnRow.addView(btnEdit);
            btnRow.addView(btnDelete);
            card.addView(btnRow);

            llHistoryContainer.addView(card);
        }
    }

    private void confirmClearAll() {
        new AlertDialog.Builder(this)
                .setTitle("Clear All History")
                .setMessage("Are you sure you want to delete all plant logs?")
                .setPositiveButton("Clear All", (dialog, which) -> {
                    PrefsHelper.clearHistory(this);
                    Toast.makeText(this, R.string.history_cleared, Toast.LENGTH_SHORT).show();
                    loadHistory();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
