package com.example.appdocsach.Trang_Chu;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.appdocsach.Dang_Nhap.Dang_Nhap;
import com.example.appdocsach.Informartion.Information_User;
import com.example.appdocsach.R;
import com.example.appdocsach.Trang_Chu_Sach;

public class Trang_Chu extends AppCompatActivity {

    ImageView imgView;
    CardView cardView;
    TextView txtTaiKhoan,txtDangxuat;
    FrameLayout frameLayout;
    LinearLayout TruyenHai,tieuThuyet,TruyenKinhDi,TruyenCoTich;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_trang_chu);

        // Kết nối các View với mã
        frameLayout = findViewById(R.id.trangChuQuanLy);
        txtDangxuat = findViewById(R.id.txtDangXuat);
        txtTaiKhoan = findViewById(R.id.txtTaiKhoan);
        cardView = findViewById(R.id.txtLuaChon);
        imgView = findViewById(R.id.imgAvatar);
        tieuThuyet = findViewById(R.id.tieuThuyet);
        TruyenHai = findViewById(R.id.TruyenHai);
        TruyenKinhDi = findViewById(R.id.TruyenKinhDi);
        TruyenCoTich = findViewById(R.id.TruyenCoTich);

        txtTaiKhoan.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Trang_Chu.this, Information_User.class);
                startActivity(intent);
            }
        });

        TruyenHai.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Trang_Chu.this, Trang_Chu_Sach.class);
//                // Nếu bạn cần truyền thể loại qua, có thể thêm như sau
                intent.putExtra("theLoai", "Truyện Hài");
                startActivity(intent);
            }
        });

        TruyenKinhDi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Trang_Chu.this, Trang_Chu_Sach.class);
//                // Nếu bạn cần truyền thể loại qua, có thể thêm như sau
                intent.putExtra("theLoai", "Truyện Kinh Dị");
                startActivity(intent);
            }
        });

        TruyenCoTich.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Trang_Chu.this, Trang_Chu_Sach.class);
//                // Nếu bạn cần truyền thể loại qua, có thể thêm như sau
                intent.putExtra("theLoai", "Truyện Cổ Tích");
                startActivity(intent);
            }
        });


        // Khi ấn vào linearLayout, chuyển đến màn hình Sach_Main với thể loại "Sách"
        tieuThuyet.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // Khi click vào thể loại, chuyển sang một Activity khác
                Intent intent = new Intent(Trang_Chu.this, Trang_Chu_Sach.class);
//                // Nếu bạn cần truyền thể loại qua, có thể thêm như sau
                intent.putExtra("theLoai", "Tiểu Thuyết");
                startActivity(intent);
            }
        });

        // Khi ấn vào frameLayout, ẩn CardView
        frameLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                cardView.setVisibility(View.GONE);
            }
        });

        // Khi ấn vào imgView, hiển thị CardView
        imgView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                cardView.setVisibility(View.VISIBLE);
            }
        });

        // Xử lý đăng xuất
        txtDangxuat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // Tạo AlertDialog xác nhận
                AlertDialog alertDialog = new AlertDialog.Builder(Trang_Chu.this)
                        .setTitle("Đăng xuất")
                        .setMessage("Bạn có muốn đăng xuất không?")
                        .setCancelable(false) // Không cho phép đóng bằng cách bấm ngoài dialog
                        .setPositiveButton("Có", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialogInterface, int i) {
                                // Xử lý đăng xuất, ví dụ: quay lại màn hình đăng nhập
                                Intent intent = new Intent(Trang_Chu.this, Dang_Nhap.class);
                                startActivity(intent);
                                finish(); // Đóng activity hiện tại
                            }
                        })
                        .setNegativeButton("Không", null) // Không làm gì nếu chọn "Không"
                        .show();
            }
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.trangChuQuanLy), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}