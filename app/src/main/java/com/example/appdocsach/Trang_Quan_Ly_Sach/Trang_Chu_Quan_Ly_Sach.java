package com.example.appdocsach.Trang_Quan_Ly_Sach;

import android.app.AlertDialog;
import android.content.Intent;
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

import com.example.appdocsach.Dang_Nhap.Dang_Ky;
import com.example.appdocsach.Database;
import com.example.appdocsach.R;
import com.example.appdocsach.Sach;
import com.example.appdocsach.Sach_Adapter;
import com.example.appdocsach.Trang_Chu.Trang_Chu;
import com.example.appdocsach.Trang_Chu_Admin.Trang_Chu_Admin;

import java.util.ArrayList;

public class Trang_Chu_Quan_Ly_Sach extends AppCompatActivity {

    private ImageView btnThemSanPham;
    private ListView lvSanPham;
    private Sach_Adapter sachAdapter;
    private ArrayList<Sach> sachList = new ArrayList<>();
    private SQLiteDatabase db;
    ImageView imgButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_trang_chu_quan_ly_sach);

        // Khởi tạo cơ sở dữ liệu
        Database database = new Database(this);
        database.createDatabase();
        db = database.openDatabase();

        imgButton = findViewById(R.id.imgBooks);
//        imgButton.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                Toast.makeText(Trang_Chu_Quan_Ly_Sach.this, "Bạn đã ấn vào đây", Toast.LENGTH_SHORT).show();
//                LoadDS();
//            }
//        });
        lvSanPham = findViewById(R.id.lvSanPham);
        sachAdapter = new Sach_Adapter(R.layout.sach_custom, sachList, this);
        lvSanPham.setAdapter(sachAdapter);

        loadProducts(); // Tải sản phẩm từ cơ sở dữ liệu

        btnThemSanPham = findViewById(R.id.btnThemSanPham);
        btnThemSanPham.setOnClickListener(view -> startActivity(new Intent(Trang_Chu_Quan_Ly_Sach.this, Them_Sach.class)));

        setupListViewListeners();

        // Điều chỉnh cho window insets
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void loadProducts() {
        try (Cursor cursor = db.rawQuery("SELECT * FROM TruyenTranh", null)) {
            if (cursor.getCount() == 0) {
                Toast.makeText(this, "Không có dữ liệu", Toast.LENGTH_SHORT).show();
                return;
            }
            while (cursor.moveToNext()) {
                int id = cursor.getInt(0);
                byte[] image = cursor.getBlob(1);
                String title = cursor.getString(2);
                String genre = cursor.getString(3);
                String author = cursor.getString(4);
                sachList.add(new Sach(id, image, title, genre, author));
            }
            sachAdapter.notifyDataSetChanged(); // Cập nhật danh sách
        }


    }
    private void LoadDS(){
        sachList.clear();
        try (Cursor cursor = db.rawQuery("SELECT * FROM TruyenTranh", null)) {
            if (cursor.getCount() == 0) {
                Toast.makeText(this, "Không có dữ liệu", Toast.LENGTH_SHORT).show();
                return;
            }
            while (cursor.moveToNext()) {
                int id = cursor.getInt(0);
                byte[] image = cursor.getBlob(1);
                String title = cursor.getString(2);
                String genre = cursor.getString(3);
                String author = cursor.getString(4);
                sachList.add(new Sach(id, image, title, genre, author));
            }
        }
        sachAdapter = new Sach_Adapter(R.layout.sach_custom, sachList, this);
        lvSanPham.setAdapter(sachAdapter);

    }

    private void setupListViewListeners() {
        lvSanPham.setOnItemLongClickListener((adapterView, view, position, id) -> {
            Sach sachDuocChon = (Sach) adapterView.getItemAtPosition(position);
            if (sachDuocChon != null) {
                confirmDelete(sachDuocChon);
            } else {
                Toast.makeText(Trang_Chu_Quan_Ly_Sach.this, "Chọn một sản phẩm để xóa", Toast.LENGTH_SHORT).show();
            }
            return true;
        });

        lvSanPham.setOnItemClickListener((adapterView, view, position, id) -> {
            Sach sachDuocChon = (Sach) adapterView.getItemAtPosition(position);
            if (sachDuocChon != null) {
                Intent intent = new Intent(Trang_Chu_Quan_Ly_Sach.this, Sua_Sach.class);
                intent.putExtra("BOOK_ID", sachDuocChon.getId()); // Đảm bảo ID được truyền
                intent.putExtra("BOOK_TITLE", sachDuocChon.getTenSach());
                intent.putExtra("AUTHOR", sachDuocChon.getTenTacGia());
                intent.putExtra("CATEGORY", sachDuocChon.getTheLoai());
                intent.putExtra("IMAGE_URI", sachDuocChon.getImageUri()); // Nếu cần thiết
                startActivityForResult(intent, 4); // Sử dụng startActivityForResult nếu cần lấy dữ liệu trả về
            } else {
                Toast.makeText(Trang_Chu_Quan_Ly_Sach.this, "Không tìm thấy sản phẩm", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void confirmDelete(Sach sachDuocChon) {
        new AlertDialog.Builder(this)
                .setTitle("Xác nhận xóa")
                .setMessage("Bạn có chắc muốn xóa sản phẩm này không?")
                .setPositiveButton("Xóa", (dialog, which) -> deleteProduct(sachDuocChon))
                .setNegativeButton("Hủy", null)
                .show();
    }

    private void deleteProduct(Sach sachDuocChon) {
        int result = db.delete("TruyenTranh", "ID = ?", new String[]{String.valueOf(sachDuocChon.getId())});
        if (result > 0) {
            Toast.makeText(this, "Xóa thành công", Toast.LENGTH_SHORT).show();
            refreshProductList();
        } else {
            Toast.makeText(this, "Xóa thất bại", Toast.LENGTH_SHORT).show();
        }
    }

    private void refreshProductList() {
        sachList.clear(); // Xóa danh sách hiện tại
        loadProducts(); // Tải lại sản phẩm từ cơ sở dữ liệu
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (db != null && db.isOpen()) {
            db.close(); // Đảm bảo cơ sở dữ liệu được đóng khi hoạt động bị hủy
        }
    }
}