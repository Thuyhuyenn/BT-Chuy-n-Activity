package com.example.myapplication;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;
public class ProfileActivity extends AppCompatActivity {

        private ImageView btnBack, btnSetting;
        private TextView tvProfileName, tvEmail, tvPhone, tvSkype, tvWeb;
        private TextView tvFriends, tvFollowers;

        @Override
        protected void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            setContentView(R.layout.profile);

            // Khởi tạo các view
            initViews();

            // Nhận dữ liệu từ LoginActivity
            receiveDataFromIntent();

            // Xử lý nút Back - Quay lại màn hình trước
            getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
                @Override
                public void handleOnBackPressed() {
                    finish();
                }
            });

            // Xử lý sự kiện button Back
            btnBack.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    finish();
                }
            });

            // Xử lý sự kiện button Setting - Quay về màn hình Login
            btnSetting.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    // Quay về LoginActivity và clear stack
                    Intent intent = new Intent(ProfileActivity.this, MainActivity.class);
                    intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                    startActivity(intent);
                    finish();
                }
            });
        }

        private void initViews() {
            btnBack = findViewById(R.id.btnBack);
            btnSetting = findViewById(R.id.btnSetting);
            tvProfileName = findViewById(R.id.tvProfileName);
            tvEmail = findViewById(R.id.tvEmail);
            tvPhone = findViewById(R.id.tvPhone);
            tvSkype = findViewById(R.id.tvSkype);
            tvWeb = findViewById(R.id.tvWeb);
            tvFriends = findViewById(R.id.tvFriends);
            tvFollowers = findViewById(R.id.tvFollowers);
        }

        private void receiveDataFromIntent() {
            Intent intent = getIntent();
            if (intent != null) {
                String username = intent.getStringExtra("USERNAME");
                String email = intent.getStringExtra("EMAIL");
                String phone = intent.getStringExtra("PHONE");
                String skype = intent.getStringExtra("SKYPE");
                String web = intent.getStringExtra("WEB");

                // Hiển thị thông tin lên giao diện
                if (username != null) {
                    tvProfileName.setText(username);
                }
                if (email != null) {
                    tvEmail.setText(email);
                }
                if (phone != null) {
                    tvPhone.setText(phone);
                }
                if (skype != null) {
                    tvSkype.setText(skype);
                }
                if (web != null) {
                    tvWeb.setText(web);
                }

                // Tạo số ngẫu nhiên cho Friends và Followers (demo)
                int friends = 100 + (int)(Math.random() * 200);
                int followers = 200 + (int)(Math.random() * 300);
                tvFriends.setText(String.valueOf(friends));
                tvFollowers.setText(String.valueOf(followers));
            }
        }
    }