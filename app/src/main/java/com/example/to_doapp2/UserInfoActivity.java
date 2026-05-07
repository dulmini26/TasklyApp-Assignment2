package com.example.to_doapp2;

import android.app.Dialog;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class UserInfoActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_info);

        // 1. Edit Info button (Show popup)
        android.widget.Button btnEditInfo = findViewById(R.id.btnEditInfo);
        btnEditInfo.setOnClickListener(v -> showEditPopup());

        // 2. Exit button (go back)
        android.widget.Button btnExit = findViewById(R.id.btnExit);
        btnExit.setOnClickListener(v -> {
            finish(); // This will close this screen and return you to where you were before (Home).
        });

        // 3. Sign-out button (go to the login screen)
        android.widget.Button btnSignout = findViewById(R.id.btnSignout);
        btnSignout.setOnClickListener(v -> {
            android.content.Intent intent = new android.content.Intent(UserInfoActivity.this, MainActivity.class);
            startActivity(intent);
            finishAffinity(); // Closes all other screens that are open in the app.
        });

        // 4. About Developer info link (go to Dev Info screen)
        android.widget.TextView tvAboutDev = findViewById(R.id.tvAboutDev);
        tvAboutDev.setOnClickListener(v -> {
            android.content.Intent intent = new android.content.Intent(UserInfoActivity.this, DevInfoActivity.class);
            startActivity(intent);
        });
    }

    // The method that displays the edit popup
    private void showEditPopup() {
        Dialog dialog = new Dialog(this);
        dialog.setContentView(R.layout.dialog_edit_info);

        // Making the background transparent (so the rounded corners of the card are visible)
        dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));

        Button btnCancel = dialog.findViewById(R.id.btnCancelEdit);
        Button btnSave = dialog.findViewById(R.id.btnSaveEdit);

        // The popup closes when you click Cancel.
        btnCancel.setOnClickListener(v -> dialog.dismiss());

        // When I click Save, it appears to be saved and then closes.
        btnSave.setOnClickListener(v -> {
            Toast.makeText(this, "Profile Updated!", Toast.LENGTH_SHORT).show();
            dialog.dismiss();
        });

        dialog.show();
    }
}