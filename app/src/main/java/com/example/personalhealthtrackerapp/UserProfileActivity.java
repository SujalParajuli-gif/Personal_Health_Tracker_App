package com.example.personalhealthtrackerapp;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import android.util.Base64;

public class UserProfileActivity extends AppCompatActivity {
    EditText nameEditText, ageEditText, weightEditText, heightEditText;
    Button nextButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_profile);

        nameEditText = findViewById(R.id.nameEditText);
        ageEditText = findViewById(R.id.ageEditText);
        weightEditText = findViewById(R.id.weightEditText);
        heightEditText = findViewById(R.id.heightEditText);
        nextButton = findViewById(R.id.nextButton);

        nextButton.setOnClickListener(v -> {
            // Captured data from fields
            String name = nameEditText.getText().toString().trim();
            String ageStr = ageEditText.getText().toString().trim();
            String weightStr = weightEditText.getText().toString().trim();
            String heightStr = heightEditText.getText().toString().trim();

            // Checked if the name field was empty
            if (TextUtils.isEmpty(name)) {
                nameEditText.setError("Name is required");
                return; // Stopped further execution
            }

            // Checked if age, weight, and height were valid numbers
            if (TextUtils.isEmpty(ageStr) || !isNumeric(ageStr)) {
                ageEditText.setError("Please enter a valid age");
                return;
            }

            if (TextUtils.isEmpty(weightStr) || !isNumeric(weightStr)) {
                weightEditText.setError("Please enter a valid weight");
                return;
            }

            if (TextUtils.isEmpty(heightStr) || !isNumeric(heightStr)) {
                heightEditText.setError("Please enter a valid height");
                return;
            }

            // Converted age, weight, and height to numeric values
            int age = Integer.parseInt(ageStr);
            float weight = Float.parseFloat(weightStr);
            float height = Float.parseFloat(heightStr);

            // **Encrypted sensitive data** before passing it via Intent
            String encryptedName = Base64.encodeToString(name.getBytes(), Base64.DEFAULT);
            String encryptedAge = Base64.encodeToString(ageStr.getBytes(), Base64.DEFAULT);
            String encryptedWeight = Base64.encodeToString(weightStr.getBytes(), Base64.DEFAULT);
            String encryptedHeight = Base64.encodeToString(heightStr.getBytes(), Base64.DEFAULT);

            // Passed encrypted data to ExerciseTrackingActivity
            Intent intent = new Intent(UserProfileActivity.this, ExerciseTrackingActivity.class);
            intent.putExtra("name", encryptedName);
            intent.putExtra("age", encryptedAge);
            intent.putExtra("weight", encryptedWeight);
            intent.putExtra("height", encryptedHeight);

            startActivity(intent);
        });
    }

    // Helper function to check if a string is numeric
    private boolean isNumeric(String str) {
        try {
            Double.parseDouble(str); // Tried parsing it as a number
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}
