package com.example.passwordstrengthchecker;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    EditText passwordInput;
    TextView strengthText;
    ImageView emojiView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        passwordInput = findViewById(R.id.passwordInput);
        strengthText = findViewById(R.id.strengthText);
        emojiView = findViewById(R.id.emojiView);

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
            emojiView.setImageResource(0); // remove image
            return;
        }

        if (password.length() < 6) {
            strengthText.setText("Weak Password");
            strengthText.setTextColor(getResources().getColor(android.R.color.holo_red_dark));
            emojiView.setImageResource(R.drawable.thumbs_down); // put image in drawable
        } else if (password.matches("(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z]).{6,}")) {
            strengthText.setText("Strong Password");
            strengthText.setTextColor(getResources().getColor(android.R.color.holo_green_dark));
            emojiView.setImageResource(R.drawable.thumbs_up); // put image in drawable
        } else {
            strengthText.setText("Moderate Password");
            strengthText.setTextColor(getResources().getColor(android.R.color.holo_orange_dark));
            emojiView.setImageResource(R.drawable.peace); // optional middle emoji
        }
    }
}