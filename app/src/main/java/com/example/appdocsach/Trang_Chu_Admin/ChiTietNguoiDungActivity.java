package com.example.appdocsach.Trang_Chu_Admin;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

import com.example.appdocsach.R;

public class ChiTietNguoiDungActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chi_tiet_nguoi_dung);

        // Lấy thông tin người dùng từ Intent
        int userID = getIntent().getIntExtra("userID", -1);
        String userName = getIntent().getStringExtra("userName");
        String userEmail = getIntent().getStringExtra("userEmail");
        String userPhone = getIntent().getStringExtra("userPhone");
        String userLoaiTaiKhoan = getIntent().getStringExtra("userLoaiTaiKhoan");
        String userHoTen = getIntent().getStringExtra("userHoTen");

        // Ánh xạ các TextView
        TextView tvUserName = findViewById(R.id.tvUserName);
        TextView tvUserEmail = findViewById(R.id.tvUserEmail);
        TextView tvUserPhone = findViewById(R.id.tvUserPhone);
        TextView tvUserLoaiTaiKhoan = findViewById(R.id.tvUserLoaiTaiKhoan);
        TextView tvUserHoTen = findViewById(R.id.tvName);

        // Hiển thị thông tin người dùng
        tvUserName.setText(userName);
        tvUserEmail.setText(userEmail);
        tvUserPhone.setText(userPhone);
        tvUserLoaiTaiKhoan.setText(userLoaiTaiKhoan);
        tvUserHoTen.setText(userHoTen);
    }
}