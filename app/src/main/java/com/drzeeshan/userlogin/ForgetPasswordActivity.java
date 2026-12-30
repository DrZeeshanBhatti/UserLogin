package com.drzeeshan.userlogin;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AlertDialog;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

/**
 * Verify email exists, then allow user to change password.
 */
public class ForgetPasswordActivity extends AppCompatActivity {

    EditText etEmail, etNewPassword;
    Button btnVerify, btnUpdate;
    DBHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forget_password);

        db = new DBHelper(this);

        etEmail = findViewById(R.id.etForgetEmail);
        etNewPassword = findViewById(R.id.etNewPassword);
        btnVerify = findViewById(R.id.btnVerify);
        btnUpdate = findViewById(R.id.btnUpdatePassword);

        // Initially hide new password + update button
        etNewPassword.setVisibility(View.GONE);
        btnUpdate.setVisibility(View.GONE);

        btnVerify.setOnClickListener(v -> {
            String email = etEmail.getText().toString().trim();
            if (email.isEmpty()) {
                Toast.makeText(this, "Enter email", Toast.LENGTH_SHORT).show();
                return;
            }

            boolean exists = db.checkEmailExists(email);
            if (exists) {
                // Show fields to set new password
                etNewPassword.setVisibility(View.VISIBLE);
                btnUpdate.setVisibility(View.VISIBLE);
                Toast.makeText(this, "Email verified. Enter new password.", Toast.LENGTH_SHORT).show();
            } else {
                new AlertDialog.Builder(this)
                        .setTitle("Not found")
                        .setMessage("This email is not registered.")
                        .setPositiveButton("OK", null)
                        .show();
            }
        });

        btnUpdate.setOnClickListener(v -> {
            String email = etEmail.getText().toString().trim();
            String newPass = etNewPassword.getText().toString().trim();

            if (newPass.isEmpty()) {
                Toast.makeText(this, "Enter new password", Toast.LENGTH_SHORT).show();
                return;
            }

            boolean updated = db.updatePassword(email, newPass);
            if (updated) {
                Toast.makeText(this, "Password updated. Please login.", Toast.LENGTH_LONG).show();
                finish(); // Return to login screen
            } else {
                Toast.makeText(this, "Update failed. Try again.", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
