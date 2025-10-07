package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {


        private EditText etUsername, etPassword;
        private Button btnLogin;
        private TextView tvForgotPassword;

        @Override
        protected void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            setContentView(R.layout.login);

            // Khởi tạo các view
            initViews();

            // Xử lý sự kiện button Login
            btnLogin.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    handleLogin();
                }
            });

            // Xử lý sự kiện Forgot Password
            tvForgotPassword.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Toast.makeText(MainActivity.this, "Forgot Password clicked", Toast.LENGTH_SHORT).show();
                }
            });
        }

        private void initViews() {
            etUsername = findViewById(R.id.etUsername);
            etPassword = findViewById(R.id.etPassword);
            btnLogin = findViewById(R.id.btnLogin);
            tvForgotPassword = findViewById(R.id.tvForgotPassword);

            // Gán sẵn username mặc định
            etUsername.setText("thuyhuyenn");
        }

        private void handleLogin() {
            String username = etUsername.getText().toString().trim();
            String password = etPassword.getText().toString().trim();

            // Kiểm tra validation
            if (username.isEmpty()) {
                etUsername.setError("Please enter username");
                etUsername.requestFocus();
                return;
            }

            if (password.isEmpty()) {
                etPassword.setError("Please enter password");
                etPassword.requestFocus();
                return;
            }

            // Chuyển sang màn hình Profile và truyền thông tin
            Intent intent = new Intent(MainActivity.this, ProfileActivity.class);
            intent.putExtra("USERNAME", username);
            intent.putExtra("EMAIL", username + "@email.com");
            intent.putExtra("PHONE", "+84 123 456 789");
            intent.putExtra("SKYPE", username.toLowerCase() + "318");
            intent.putExtra("WEB", "www.example.com");
            startActivity(intent);

            // Hiển thị thông báo đăng nhập thành công
            Toast.makeText(this, "Login successful!", Toast.LENGTH_SHORT).show();
        }

        @Override
        public void onBackPressed() {
            // Xác nhận thoát app
            super.onBackPressed();
            finishAffinity();
        }

}