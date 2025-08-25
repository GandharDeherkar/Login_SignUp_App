package com.v2v.loginxregister;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class Hello extends AppCompatActivity {
    TextView welcomeMsg;
    SharedPreferences prefs;
    Button btnLogout;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.hello);

        welcomeMsg = findViewById(R.id.welcomeText);
     Button btnLogout = findViewById(R.id.btnLogout);
        prefs = getSharedPreferences("loginPrefs", MODE_PRIVATE);


        btnLogout.setOnClickListener(v -> {
            prefs.edit().clear().apply();
            // Clear SharedPreferences
            SharedPreferences sharedPreferences = getSharedPreferences("MyPrefs", MODE_PRIVATE);
            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.clear();
            editor.apply();

            // Navigate back to Login screen
            Intent intent = new Intent(Hello.this, Login.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        });

        String username = getIntent().getStringExtra("username");
        welcomeMsg.setText("Hello, " + username + "!");
    }
}
