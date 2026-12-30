package com.drzeeshan.userlogin;


import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

/**
 * Register new user and save into SQLite DB. After success returns to MainActivity.
 */
public class RegisterActivity extends AppCompatActivity {

    EditText etName, etFather, etRoll, etEmail, etDept, etPassword;
    Button btnRegister;
    DBHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        db = new DBHelper(this);

        etName = findViewById(R.id.etName);
        etFather = findViewById(R.id.etFather);
        etRoll = findViewById(R.id.etRoll);
        etEmail = findViewById(R.id.etRegEmail);
        etDept = findViewById(R.id.etDept);
        etPassword = findViewById(R.id.etRegPassword);
        btnRegister = findViewById(R.id.btnDoRegister);

        btnRegister.setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            String father = etFather.getText().toString().trim();
            String roll = etRoll.getText().toString().trim();
            String email = etEmail.getText().toString().trim();
            String dept = etDept.getText().toString().trim();
            String pass = etPassword.getText().toString().trim();

            if (name.isEmpty() || email.isEmpty() || pass.isEmpty()) {
                Toast.makeText(RegisterActivity.this, "Please fill required fields", Toast.LENGTH_SHORT).show();
                return;
            }

            if (db.checkEmailExists(email)) {
                Toast.makeText(RegisterActivity.this, "Email already registered", Toast.LENGTH_SHORT).show();
                return;
            }

            boolean inserted = db.addUser(name, father, roll, email, dept, pass);
            if (inserted) {
                Toast.makeText(this, "User registered successfully", Toast.LENGTH_LONG).show();
                // Go back to login
                startActivity(new Intent(RegisterActivity.this, MainActivity.class));
                finish();
            } else {
                Toast.makeText(this, "Registration failed. Try again.", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
