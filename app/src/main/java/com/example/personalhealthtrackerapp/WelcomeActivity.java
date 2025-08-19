package com.example.personalhealthtrackerapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class WelcomeActivity extends AppCompatActivity {
    Button goToUserProfileButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_welcome);

        goToUserProfileButton = findViewById(R.id.goToUserProfileButton);

        // Navigate to UserProfileActivity when clicked
        goToUserProfileButton.setOnClickListener(v -> {
            Intent intent = new Intent(WelcomeActivity.this, com.example.personalhealthtrackerapp.UserProfileActivity.class);
            startActivity(intent);
        });
    }
}
