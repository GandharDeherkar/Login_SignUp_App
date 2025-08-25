package com.v2v.loginxregister;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    EditText etusername, etpassword, etname;
    Button regi;
    TextView switchToLogin;
    UserDBHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etusername = findViewById(R.id.username);
        etpassword = findViewById(R.id.password);
        etname = findViewById(R.id.name);
        regi = findViewById(R.id.registerbtn);
        switchToLogin = findViewById(R.id.switch_w);

        db = new UserDBHelper(this);

        regi.setOnClickListener(v -> {
            String username = etusername.getText().toString().trim();
            String password = etpassword.getText().toString().trim();
            String name = etname.getText().toString().trim();

            if (password.length() == 8 && !username.isEmpty()) {
                db.registerUser(username, password, name);
                Toast.makeText(this, "Account created successfully!", Toast.LENGTH_SHORT).show();
                startActivity(new Intent(this, Login.class));
                finish();
            } else {
                Toast.makeText(this, "Password must be 8 characters", Toast.LENGTH_SHORT).show();
            }
        });

        switchToLogin.setOnClickListener(v -> {
            startActivity(new Intent(this, Login.class));
        });
    }
}
