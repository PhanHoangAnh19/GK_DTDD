package com.example.hoanganh;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    private EditText edtEmail, edtPassword;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        edtEmail = findViewById(R.id.edtEmail);
        edtPassword = findViewById(R.id.edtPassword);
        Button btnLogin = findViewById(R.id.btnLogin);

        btnLogin.setOnClickListener(v -> {
            String email = edtEmail.getText().toString().trim();
            String pass  = edtPassword.getText().toString();

            // validate đơn giản
            if (TextUtils.isEmpty(email)) { edtEmail.setError("Nhập email"); return; }
            if (TextUtils.isEmpty(pass))  { edtPassword.setError("Nhập password"); return; }

            // chuyển màn hình + gửi dữ liệu
            Intent i = new Intent(LoginActivity.this, WelcomeActivity.class);
            i.putExtra("email", email);
            // clear back stack để nút Back không quay về login (tùy chọn)
            // i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(i);
        });
    }
}
