package com.example.passwordstrengthchecker;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    EditText passwordInput;
    TextView strengthText;
    ImageView emojiView;
    ProgressBar strengthBar;
    EditText usernameField;
    ImageView logoImage;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        passwordInput = findViewById(R.id.passwordInput);
        strengthText = findViewById(R.id.strengthText);
        emojiView = findViewById(R.id.emojiView);
        strengthBar = findViewById(R.id.strengthBar);
        usernameField = findViewById(R.id.usernameField);
        logoImage = findViewById(R.id.logoImage);

        // Optionally set logo programmatically
        logoImage.setImageResource(R.drawable.app_logo);

        // Set demo username (even though field is disabled)
        usernameField.setText("demo_user");

        passwordInput.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                checkPasswordStrength(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

    }


    private void checkPasswordStrength(String password) {
        if (password.isEmpty()) {
            strengthText.setText("Enter a password");
            emojiView.setImageResource(0);
            strengthBar.setProgress(0);
            return;
        }

        int strength = 0;

        if (password.length() >= 6) strength += 25;
        if (password.matches(".*[a-z].*")) strength += 15;
        if (password.matches(".*[A-Z].*")) strength += 20;
        if (password.matches(".*[0-9].*")) strength += 20;
        if (password.matches(".*[@#$%^&+=!].*")) strength += 20;

        strengthBar.setProgress(strength);

        if (strength < 50) {
            strengthText.setText("Weak Password");
            strengthText.setTextColor(getResources().getColor(android.R.color.holo_red_dark));
            emojiView.setImageResource(R.drawable.thumbs_down);
        } else if (strength < 80) {
            strengthText.setText("Moderate Password");
            strengthText.setTextColor(getResources().getColor(android.R.color.holo_orange_dark));
            emojiView.setImageResource(R.drawable.peace);
        } else {
            strengthText.setText("Strong Password");
            strengthText.setTextColor(getResources().getColor(android.R.color.holo_green_dark));
            emojiView.setImageResource(R.drawable.thumbs_up);
        }
    }
}