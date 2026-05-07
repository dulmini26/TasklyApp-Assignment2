package com.example.to_doapp2;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1. Identifying the boxes and the two buttons
        android.widget.EditText etUsername = findViewById(R.id.etUsername);
        android.widget.EditText etPassword = findViewById(R.id.etPassword);
        android.widget.Button btnLogin = findViewById(R.id.btnLogin);
        android.widget.Button btnSignup = findViewById(R.id.btnSignup);

        // 2. What happens when you click the Login button?
        btnLogin.setOnClickListener(v -> {
            String enteredUser = etUsername.getText().toString().trim();
            String enteredPass = etPassword.getText().toString().trim();

            // Retrieves details from SharedPreferences (where we saved when we registered)
            android.content.SharedPreferences prefs = getSharedPreferences("TasklyPrefs", MODE_PRIVATE);
            // If there is no previously saved name, it will be taken as "" (empty).
            String registeredUser = prefs.getString("saved_username", "");
            String registeredPass = prefs.getString("saved_password", "");

            // If nothing is typed
            if (enteredUser.isEmpty() || enteredPass.isEmpty()) {
                android.widget.Toast.makeText(MainActivity.this, "Please enter both username and password!", android.widget.Toast.LENGTH_SHORT).show();
            }
            // Check if the entered name and password are the same as the saved ones.
            else if (enteredUser.equals(registeredUser) && enteredPass.equals(registeredPass)) {
                // If OK, go to HomeActivity.
                android.widget.Toast.makeText(MainActivity.this, "Login Successful!", android.widget.Toast.LENGTH_SHORT).show();
                android.content.Intent intent = new android.content.Intent(MainActivity.this, HomeActivity.class);
                startActivity(intent);
                finish(); // Stop coming back to login when you come back.
            }
            else {
                // If incorrect, an error will be displayed.
                android.widget.Toast.makeText(MainActivity.this, "Invalid Username or Password!", android.widget.Toast.LENGTH_SHORT).show();
            }
        });

        // 3. Click the Sign-up button below to go to the registration screen.
        if (btnSignup != null) {
            btnSignup.setOnClickListener(v -> {
                android.content.Intent intent = new android.content.Intent(MainActivity.this, SignupActivity.class);
                startActivity(intent);
            });
        }
    }
}