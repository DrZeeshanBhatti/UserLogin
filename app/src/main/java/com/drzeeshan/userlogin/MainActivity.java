package com.drzeeshan.userlogin;


import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

/**
 * Login screen. Username is Email field (you can adjust to use roll or username).
 */
public class MainActivity extends AppCompatActivity {

    EditText etEmail, etPassword;
    Button btnLogin, btnRegister;
    TextView tvForget;
    DBHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        db = new DBHelper(this);

        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        btnRegister = findViewById(R.id.btnRegister);
        tvForget = findViewById(R.id.tvForget);

        // Login button click
        btnLogin.setOnClickListener(v -> {
            String email = etEmail.getText().toString().trim();
            String pass = etPassword.getText().toString().trim();

            if (email.isEmpty() || pass.isEmpty()) {
                Toast.makeText(MainActivity.this, "Enter email and password", Toast.LENGTH_SHORT).show();
                return;
            }

            boolean valid = db.validateUser(email, pass);
            if (valid) {
                // Open HomeActivity and pass email to fetch name
                Intent intent = new Intent(MainActivity.this, HomeActivity.class);
                intent.putExtra("email", email);
                startActivity(intent);
                finish();
            } else {
                new AlertDialog.Builder(MainActivity.this)
                        .setTitle("Login Failed")
                        .setMessage("Invalid email or password. Please try again.")
                        .setPositiveButton("OK", null)
                        .show();
            }
        });

        // Register button opens RegisterActivity
        btnRegister.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, RegisterActivity.class));
        });

        // Forget password text click
        tvForget.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, ForgetPasswordActivity.class));
        });
    }
}
