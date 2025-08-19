package com.example.personalhealthtrackerapp;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;
import android.util.Base64;

public class ExerciseTrackingActivity extends AppCompatActivity {
    EditText exerciseTypeEditText, durationEditText, caloriesBurnedEditText;
    Button nextButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_exercise_tracking);

        exerciseTypeEditText = findViewById(R.id.exerciseTypeEditText);
        durationEditText = findViewById(R.id.durationEditText);
        caloriesBurnedEditText = findViewById(R.id.caloriesBurnedEditText);
        nextButton = findViewById(R.id.nextButton);

        // Retrieved encrypted data passed from UserProfileActivity
        Intent intent = getIntent();
        String encryptedName = intent.getStringExtra("name");
        String encryptedAge = intent.getStringExtra("age");
        String encryptedWeight = intent.getStringExtra("weight");
        String encryptedHeight = intent.getStringExtra("height");

        // Decrypted data using Base64
        String name = new String(Base64.decode(encryptedName, Base64.DEFAULT));
        String age = new String(Base64.decode(encryptedAge, Base64.DEFAULT));
        String weight = new String(Base64.decode(encryptedWeight, Base64.DEFAULT));
        String height = new String(Base64.decode(encryptedHeight, Base64.DEFAULT));

        nextButton.setOnClickListener(v -> {
            // Captured exercise data from fields
            String exerciseType = exerciseTypeEditText.getText().toString().trim();
            String durationStr = durationEditText.getText().toString().trim();
            String caloriesBurnedStr = caloriesBurnedEditText.getText().toString().trim();

            // Checked if exercise type was empty
            if (TextUtils.isEmpty(exerciseType)) {
                exerciseTypeEditText.setError("Exercise Type is required");
                return;
            }

            // Checked if duration and calories burned were valid numbers
            if (TextUtils.isEmpty(durationStr) || !isNumeric(durationStr)) {
                durationEditText.setError("Please enter a valid duration");
                return;
            }

            if (TextUtils.isEmpty(caloriesBurnedStr) || !isNumeric(caloriesBurnedStr)) {
                caloriesBurnedEditText.setError("Please enter valid calories burned");
                return;
            }

            // Converted duration and calories burned to numeric values
            int duration = Integer.parseInt(durationStr);
            int caloriesBurned = Integer.parseInt(caloriesBurnedStr);

            // Passed encrypted data to DietTrackingActivity
            Intent nextIntent = new Intent(ExerciseTrackingActivity.this, DietTrackingActivity.class);
            nextIntent.putExtra("name", encryptedName);  // Sent encrypted data
            nextIntent.putExtra("age", encryptedAge);
            nextIntent.putExtra("weight", encryptedWeight);
            nextIntent.putExtra("height", encryptedHeight);
            nextIntent.putExtra("exerciseType", exerciseType);
            nextIntent.putExtra("duration", String.valueOf(duration));
            nextIntent.putExtra("caloriesBurned", String.valueOf(caloriesBurned));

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
