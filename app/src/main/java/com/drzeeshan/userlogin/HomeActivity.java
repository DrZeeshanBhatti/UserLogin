package com.drzeeshan.userlogin;


import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import android.widget.Button;
import android.widget.TextView;

/**
 * Simple home screen showing welcome message and logout.
 */
public class HomeActivity extends AppCompatActivity {

    TextView tvWelcome;
    Button btnLogout;
    DBHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        tvWelcome = findViewById(R.id.tvWelcome);
        btnLogout = findViewById(R.id.btnLogout);
        db = new DBHelper(this);

        // Get email passed from login
        String email = getIntent().getStringExtra("email");
        String name = (email == null) ? "Student" : db.getNameByEmail(email);
        tvWelcome.setText("Welcome, " + name);

        btnLogout.setOnClickListener(v -> {
            // Return to login
            startActivity(new Intent(HomeActivity.this, MainActivity.class));
            finish();
        });
    }
}
