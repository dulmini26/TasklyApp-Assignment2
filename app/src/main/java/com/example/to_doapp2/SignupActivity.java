package com.example.to_doapp2;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class SignupActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup);

        // 1. Identifying the boxes and the Register button
        android.widget.EditText etUsername = findViewById(R.id.etSignupUsername);
        android.widget.EditText etEmail = findViewById(R.id.etSignupEmail);
        android.widget.EditText etPassword = findViewById(R.id.etSignupPassword);
        android.widget.EditText etConfirm = findViewById(R.id.etSignupConfirm);
        android.widget.Button btnRegister = findViewById(R.id.btnRegister);

        // 2. What happens when you click the Register button?
        btnRegister.setOnClickListener(v -> {
            String user = etUsername.getText().toString().trim();
            String email = etEmail.getText().toString().trim();
            String pass = etPassword.getText().toString().trim();
            String confPass = etConfirm.getText().toString().trim();

            // Checking for empty cells
            if (user.isEmpty() || email.isEmpty() || pass.isEmpty() || confPass.isEmpty()) {
                android.widget.Toast.makeText(SignupActivity.this, "Please fill all fields!", android.widget.Toast.LENGTH_SHORT).show();
                return;
            }

            // Checking if two passwords are the same
            if (!pass.equals(confPass)) {
                android.widget.Toast.makeText(SignupActivity.this, "Passwords do not match!", android.widget.Toast.LENGTH_SHORT).show();
                return;
            }

            // If everything is OK, save it in SharedPreferences.
            android.content.SharedPreferences prefs = getSharedPreferences("TasklyPrefs", MODE_PRIVATE);
            android.content.SharedPreferences.Editor editor = prefs.edit();
            editor.putString("saved_username", user);
            editor.putString("saved_password", pass);
            editor.apply();

            android.widget.Toast.makeText(SignupActivity.this, "Registration Successful!", android.widget.Toast.LENGTH_SHORT).show();

            // After saving, go to the login screen.
            android.content.Intent intent = new android.content.Intent(SignupActivity.this, MainActivity.class);
            startActivity(intent);
            finish();
        });

        // 3. Clicking the "Login" link below will take you to the Login screen.
        android.widget.TextView tvLoginLink = findViewById(R.id.tvLoginLink);
        tvLoginLink.setOnClickListener(v -> {
            android.content.Intent intent = new android.content.Intent(SignupActivity.this, MainActivity.class);
            startActivity(intent);
            finish();
        });
    }
}