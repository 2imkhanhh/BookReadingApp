package com.example.appdocsach.Trang_Chu_Admin;

import android.content.Intent;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;


import com.example.appdocsach.Dang_Nhap.Dang_Nhap;
import com.example.appdocsach.R;
import com.example.appdocsach.Trang_Chu_Sach;
import com.example.appdocsach.Trang_Quan_Ly_Sach.Trang_Chu_Quan_Ly_Sach;


public class Trang_Chu_Admin extends AppCompatActivity {

    private ConstraintLayout clQuanLySach, clQuanLyNguoiDung, clThongKe, clDangXuat;
    private ImageView imageViewQuanLySach, imageViewQuanLyNguoiDung, imageViewThongKe, imageViewDangXuat;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_trang_chu_admin);


        // Lấy tham chiếu đến các phần tử
        clQuanLySach = findViewById(R.id.clQuanLySach);
        clQuanLyNguoiDung = findViewById(R.id.clQuanLyNguoiDung);
        clThongKe = findViewById(R.id.clThongKe);
        clDangXuat = findViewById(R.id.clDangXuat);

        imageViewQuanLySach = findViewById(R.id.imageViewQuanLySach);
        imageViewQuanLyNguoiDung = findViewById(R.id.imageViewQuanLyNguoiDung);
        imageViewThongKe = findViewById(R.id.imageViewThongKe);
        imageViewDangXuat = findViewById(R.id.imageViewDangXuat);

        addTouchEffect(clQuanLySach);
        addTouchEffect(clQuanLyNguoiDung);
        addTouchEffect(clThongKe);

        addTouchEffect(clDangXuat);

        //chuyển sang màn hình quản lý sách
        imageViewQuanLySach.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Trang_Chu_Admin.this, Trang_Chu_Quan_Ly_Sach.class);
                startActivity(intent);
            }
        });

        //chuyển sang màn hình quản lý người dùng
        imageViewQuanLyNguoiDung.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Trang_Chu_Admin.this, QuanLyNguoiDung.class);
                startActivity(intent);
            }
        });

        //đăng xuất ra màn hình đăng nhập
        imageViewDangXuat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Trang_Chu_Admin.this, Dang_Nhap.class );
                startActivity(intent);
            }
        });
    }

    private void addTouchEffect(View view) {
        view.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View v, MotionEvent event) {
                switch (event.getAction()) {
                    case MotionEvent.ACTION_DOWN:
                        // Khi nhấn vào
                        v.animate().scaleX(1.1f).scaleY(1.1f).setDuration(200).start();
                        break;
                    case MotionEvent.ACTION_UP:
                    case MotionEvent.ACTION_CANCEL:
                        // Khi thả ra
                        v.animate().scaleX(1.0f).scaleY(1.0f).setDuration(200).start();
                        break;
                }
                return true;
            }
        });
    }
}