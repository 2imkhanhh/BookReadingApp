package com.example.appdocsach.Dang_Nhap;

import android.content.Intent;
import android.app.AlertDialog;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.appdocsach.Database;
import com.example.appdocsach.R;
import com.example.appdocsach.Sach;
import com.example.appdocsach.Sach_Adapter;
import com.example.appdocsach.Trang_Chu.Trang_Chu;
import com.example.appdocsach.Trang_Chu_Admin.Trang_Chu_Admin;
import com.example.appdocsach.Trang_Quan_Ly_Sach.Sua_Sach;

import java.util.ArrayList;

public class Dang_Nhap extends AppCompatActivity {
    Button btnđn,btnĐk;
    EditText edtĐN,edtMK;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_dang_nhap);

        btnĐk = findViewById(R.id.btnĐangKy);
        btnđn = findViewById(R.id.btnLogin);
        edtĐN = findViewById(R.id.edtLogin1);
        edtMK = findViewById(R.id.edtPassword);



        Database database = new Database(Dang_Nhap.this);
        database.createDatabase();
        SQLiteDatabase db = database.openDatabase();



        btnĐk.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Dang_Nhap.this, Dang_Ky.class);
                startActivity(intent);
            }
        });

        btnđn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String Username = edtĐN.getText().toString().trim();
                String Password = edtMK.getText().toString().trim();
                if(!Username.isEmpty() && !Password.isEmpty()){
                    Cursor databaseUser = db.rawQuery("SELECT * FROM Account WHERE Name = ? AND PassWord = ?", new String[]{Username, Password});
                    if(databaseUser.moveToFirst()){
                        String TenDangNhap = databaseUser.getString(1);
                        String UserName = databaseUser.getString(2);
                        int maTaiKhoan = databaseUser.getInt(0);
                        String LoaiTaiKhoan = databaseUser.getString(4);

                        SharedPreferences sharedPreferences = getSharedPreferences("luumataikhoan", MODE_PRIVATE);
                        SharedPreferences.Editor editor = sharedPreferences.edit();
                        editor.putString("UserName",TenDangNhap);
                        editor.putInt("mataikhoan", maTaiKhoan);
                        editor.apply();  // Lưu giá trị

                        if(LoaiTaiKhoan.equals("Admin")) {
                            Toast.makeText(Dang_Nhap.this, "Đăng nhập thành công với quyền Admin", Toast.LENGTH_SHORT).show();
                            // Chuyển hướng tới màn hình admin
                            Intent intent = new Intent(Dang_Nhap.this, Trang_Chu_Admin.class);
                            startActivity(intent);
                        } else {
                            Toast.makeText(Dang_Nhap.this, "Đăng nhập thành công", Toast.LENGTH_SHORT).show();
                            // Chuyển hướng tới màn hình user
                            Intent intent = new Intent(Dang_Nhap.this, Trang_Chu.class);
                            startActivity(intent);
                        }
                    } else {
                        Toast.makeText(Dang_Nhap.this, "Đăng nhập thất bại", Toast.LENGTH_SHORT).show();
                    }
                    databaseUser.close();
                } else {
                    Toast.makeText(Dang_Nhap.this, "Vui lòng nhập dữ liệu vào User và Password", Toast.LENGTH_SHORT).show();
                }
            }
        });
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}
