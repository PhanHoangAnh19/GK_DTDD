package com.example.hoanganh;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class WelcomeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_wellcome);

        String email = getIntent().getStringExtra("email");
        TextView tv = findViewById(R.id.tvWelcome);
        tv.setText("Chào mừng " + (email == null ? "" : email) + "!");

        Button btnLogout = findViewById(R.id.btnLogout);
        btnLogout.setOnClickListener(v -> finish()); // quay lại Login
    }
}
