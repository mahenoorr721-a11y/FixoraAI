package com.example.fixoraai;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class splashscreen extends AppCompatActivity {

    Button getStarted;
    TextView login;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        getStarted = findViewById(R.id.getStarted);
        login = findViewById(R.id.login);

        getStarted.setOnClickListener(v -> {
            Intent intent = new Intent(
                    splashscreen.this,
                    OnboardingActivity.class
            );
            startActivity(intent);
        });

        login.setOnClickListener(v -> {
            // Open Login Activity here
        });
    }
}
