package com.geeks.nuskaiym_sabitalieva_hw23;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;

public class ResultActivity extends AppCompatActivity {

    private TextView resultText;
    private ImageView heartIcon;
    private MaterialButton nextButton;
    private Spinner categorySpinner;
    private boolean isHeartSelected = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        String result = getIntent().getStringExtra("result");
        if (result == null) {
            result = "0";
        }

        resultText = findViewById(R.id.result_text);
        heartIcon = findViewById(R.id.heart_icon);
        nextButton = findViewById(R.id.next_button);
        categorySpinner = findViewById(R.id.category_spinner);

        resultText.setText(result);

        heartIcon.setOnClickListener(v -> toggleHeart());

        nextButton.setOnClickListener(v -> finishAllActivities());

        setupSpinner();
    }

    private void toggleHeart() {
        isHeartSelected = !isHeartSelected;
        if (isHeartSelected) {
            heartIcon.setColorFilter(getResources().getColor(android.R.color.holo_red_light));
        } else {
            heartIcon.setColorFilter(getResources().getColor(android.R.color.white));
        }
    }

    private void finishAllActivities() {
        Intent intent = new Intent(this, MainActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
        startActivity(intent);
        finish();
    }

    private void setupSpinner() {
        String[] categories = {"Type", "Entertainment", "Sports"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, 
            android.R.layout.simple_spinner_item, categories);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        categorySpinner.setAdapter(adapter);
    }
}
