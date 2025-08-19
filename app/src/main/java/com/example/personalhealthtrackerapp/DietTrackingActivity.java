package com.example.personalhealthtrackerapp;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;
import android.util.Base64;

public class DietTrackingActivity extends AppCompatActivity {
    EditText mealEditText, caloriesConsumedEditText, waterIntakeEditText;
    Button nextButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_diet_tracking);

        mealEditText = findViewById(R.id.mealEditText);
        caloriesConsumedEditText = findViewById(R.id.caloriesConsumedEditText);
        waterIntakeEditText = findViewById(R.id.waterIntakeEditText);
        nextButton = findViewById(R.id.nextButton);

        // Retrieved encrypted data passed from ExerciseTrackingActivity
        Intent intent = getIntent();
        String encryptedName = intent.getStringExtra("name");
        String encryptedAge = intent.getStringExtra("age");
        String encryptedWeight = intent.getStringExtra("weight");
        String encryptedHeight = intent.getStringExtra("height");
        String exerciseType = intent.getStringExtra("exerciseType");
        String duration = intent.getStringExtra("duration");
        String caloriesBurned = intent.getStringExtra("caloriesBurned");

        // Decrypted data using Base64
        String name = new String(Base64.decode(encryptedName, Base64.DEFAULT));
        String age = new String(Base64.decode(encryptedAge, Base64.DEFAULT));
        String weight = new String(Base64.decode(encryptedWeight, Base64.DEFAULT));
        String height = new String(Base64.decode(encryptedHeight, Base64.DEFAULT));

        nextButton.setOnClickListener(v -> {
            // Captured diet data from fields
            String meal = mealEditText.getText().toString().trim();
            String caloriesConsumedStr = caloriesConsumedEditText.getText().toString().trim();
            String waterIntakeStr = waterIntakeEditText.getText().toString().trim();

            // Checked if meal, calories consumed, and water intake were valid numbers
            if (TextUtils.isEmpty(meal)) {
                mealEditText.setError("Meal is required");
                return;
            }

            if (TextUtils.isEmpty(caloriesConsumedStr) || !isNumeric(caloriesConsumedStr)) {
                caloriesConsumedEditText.setError("Please enter valid calories consumed");
                return;
            }

            if (TextUtils.isEmpty(waterIntakeStr) || !isNumeric(waterIntakeStr)) {
                waterIntakeEditText.setError("Please enter valid water intake");
                return;
            }

            // Converted calories consumed and water intake to numeric values
            int caloriesConsumed = Integer.parseInt(caloriesConsumedStr);
            int waterIntake = Integer.parseInt(waterIntakeStr);

            // Passed encrypted data to SummaryActivity
            Intent nextIntent = new Intent(DietTrackingActivity.this, SummaryActivity.class);
            nextIntent.putExtra("name", encryptedName);  // Sent encrypted data
            nextIntent.putExtra("age", encryptedAge);
            nextIntent.putExtra("weight", encryptedWeight);
            nextIntent.putExtra("height", encryptedHeight);
            nextIntent.putExtra("exerciseType", exerciseType);
            nextIntent.putExtra("duration", duration);
            nextIntent.putExtra("caloriesBurned", caloriesBurned);
            nextIntent.putExtra("meal", meal);
            nextIntent.putExtra("caloriesConsumed", String.valueOf(caloriesConsumed));
            nextIntent.putExtra("waterIntake", String.valueOf(waterIntake));

            startActivity(nextIntent);
        });
    }

    // Helper function to check if a string is numeric
    private boolean isNumeric(String str) {
        try {
            Integer.parseInt(str); // Tried parsing it as an integer
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}
