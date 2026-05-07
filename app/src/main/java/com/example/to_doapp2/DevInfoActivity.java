package com.example.to_doapp2;

import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class DevInfoActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dev_info);

        // Go back when you press the Exit button.
        Button btnExitDev = findViewById(R.id.btnExitDev);
        btnExitDev.setOnClickListener(v -> finish());
    }
}