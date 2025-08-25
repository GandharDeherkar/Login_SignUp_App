package com.v2v.loginxregister;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class Login extends AppCompatActivity {
    EditText etuser, etpass;
    Button logi;
    TextView switchToRegister;
    UserDBHelper db;
    SharedPreferences prefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.login);

        etuser = findViewById(R.id.usernamein);
        etpass = findViewById(R.id.passwordin);
        logi = findViewById(R.id.loginBt);
        switchToRegister = findViewById(R.id.RegisterSwitch);
        db = new UserDBHelper(this);
        prefs = getSharedPreferences("loginPrefs", MODE_PRIVATE);

        // Restore saved login
        String savedUser = prefs.getString("username", null);
        if (savedUser != null) {
            startActivity(new Intent(this, Hello.class));
            finish();
        }

        logi.setOnClickListener(v -> {
            String username = etuser.getText().toString().trim();
            String password = etpass.getText().toString().trim();

            String dbPassword = db.getPassword(username);
            if (dbPassword != null && dbPassword.equals(password)) {
                Toast.makeText(this, "Login successful", Toast.LENGTH_SHORT).show();

                Intent intent = new Intent(this, Hello.class);
                intent.putExtra("username", username);
                startActivity(intent);
                finish();
            } else {
                Toast.makeText(this, "Bhai kuch toh gadbad hai", Toast.LENGTH_SHORT).show();
            }
        });

        switchToRegister.setOnClickListener(v -> {
            startActivity(new Intent(this, MainActivity.class));
        });
    }
}
