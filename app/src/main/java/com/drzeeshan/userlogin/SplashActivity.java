package com.drzeeshan.userlogin;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import androidx.appcompat.app.AppCompatActivity;
import android.widget.ImageView;
import android.widget.TextView;

/**
 * Simple splash screen that shows logo and app name for 2 seconds then opens MainActivity.
 */
public class SplashActivity extends AppCompatActivity {

    private final int SPLASH_DELAY = 2000; // 2000ms = 2 seconds

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        // You can set logo here if you want programmatically.
        new Handler().postDelayed(() -> {
            startActivity(new Intent(SplashActivity.this, MainActivity.class));
            finish(); // close splash so user can't go back to it
        }, SPLASH_DELAY);
    }
}
