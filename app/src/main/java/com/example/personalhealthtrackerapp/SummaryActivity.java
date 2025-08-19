package com.example.personalhealthtrackerapp;

import android.content.Intent;
import android.os.Bundle;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.style.StyleSpan;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import android.util.Base64;

public class SummaryActivity extends AppCompatActivity {
    TextView nameTextView, exerciseTextView, durationTextView, caloriesBurnedTextView, mealTextView, caloriesConsumedTextView, waterIntakeTextView;
    Button editButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_summary);

        nameTextView = findViewById(R.id.nameTextView);
        exerciseTextView = findViewById(R.id.exerciseTextView);
        durationTextView = findViewById(R.id.durationTextView);
        caloriesBurnedTextView = findViewById(R.id.caloriesBurnedTextView);
        mealTextView = findViewById(R.id.mealTextView);
        caloriesConsumedTextView = findViewById(R.id.caloriesConsumedTextView);
        waterIntakeTextView = findViewById(R.id.waterIntakeTextView);
        editButton = findViewById(R.id.editButton);

        // Retrieved encrypted data passed from DietTrackingActivity
        Intent intent = getIntent();
        String encryptedName = intent.getStringExtra("name");
        String exerciseType = intent.getStringExtra("exerciseType");
        String duration = intent.getStringExtra("duration");
        String caloriesBurned = intent.getStringExtra("caloriesBurned");
        String meal = intent.getStringExtra("meal");
        String caloriesConsumed = intent.getStringExtra("caloriesConsumed");
        String waterIntake = intent.getStringExtra("waterIntake");

        // Decrypted data using Base64
        String name = new String(Base64.decode(encryptedName, Base64.DEFAULT));

        // If any value is null, use default message "Not Available"
        duration = (duration != null) ? duration : "Not Available";
        caloriesBurned = (caloriesBurned != null) ? caloriesBurned : "Not Available";
        caloriesConsumed = (caloriesConsumed != null) ? caloriesConsumed : "Not Available";
        waterIntake = (waterIntake != null) ? waterIntake : "Not Available";

        nameTextView.setText(formatSummaryText("Name: ", name));
        exerciseTextView.setText(formatSummaryText("Exercise: ", exerciseType));
        durationTextView.setText(formatSummaryText("Duration: ", duration));
        caloriesBurnedTextView.setText(formatSummaryText("Calories Burned: ", caloriesBurned));
        mealTextView.setText(formatSummaryText("Meal: ", meal));
        caloriesConsumedTextView.setText(formatSummaryText("Calories Consumed: ", caloriesConsumed));
        waterIntakeTextView.setText(formatSummaryText("Water Intake: ", waterIntake));

        editButton.setOnClickListener(v -> {
            Intent editIntent = new Intent(SummaryActivity.this, UserProfileActivity.class);
            startActivity(editIntent);
        });
    }

    private SpannableString formatSummaryText(String label, String value) {
        String fullText = label + value;
        SpannableString spannableString = new SpannableString(fullText);
        spannableString.setSpan(new StyleSpan(android.graphics.Typeface.BOLD), 0, label.length(), Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
        return spannableString;
    }
}
