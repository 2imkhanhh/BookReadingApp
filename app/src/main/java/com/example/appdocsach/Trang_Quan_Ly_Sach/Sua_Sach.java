package com.example.appdocsach.Trang_Quan_Ly_Sach;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import android.os.Bundle;
import android.content.Intent;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.content.PermissionChecker;

import com.example.appdocsach.Database;
import com.example.appdocsach.R;

public class Sua_Sach extends AppCompatActivity {

    private EditText edtTenSach, edtTacGia, edtTheLoai;
    private Button btnSuaThongTin;
    private ImageView imgAnhSach, btnFolder, btnBack;
    private SQLiteDatabase db;
    private Uri imageUri;
    private int bookId;

    private ActivityResultLauncher<Intent> selectImageLauncher;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sua_sach);

        // Khởi tạo cơ sở dữ liệu
        db = new Database(this).openDatabase();

        initViews();
        setupListeners();
        loadBookData();
        initImagePicker();
    }

    private void initViews() {
        edtTenSach = findViewById(R.id.edtTenSach);
        edtTacGia = findViewById(R.id.edtTacGia);
        edtTheLoai = findViewById(R.id.edtTheLoai);
        btnSuaThongTin = findViewById(R.id.btnSuaThongTin);
        imgAnhSach = findViewById(R.id.imgAnhSach);
        btnFolder = findViewById(R.id.btnFolder);
        btnBack = findViewById(R.id.btnBack);
    }

    private void setupListeners() {
        btnFolder.setOnClickListener(v -> openGallery());
        btnBack.setOnClickListener(v -> finish()); // Sử dụng finish để quay lại Activity trước
        btnSuaThongTin.setOnClickListener(v -> updateBook());
    }

    private void loadBookData() {
        Intent intent = getIntent();
        bookId = intent.getIntExtra("BOOK_ID", -1);

        if (bookId != -1) {
            edtTenSach.setText(intent.getStringExtra("BOOK_TITLE"));
            edtTacGia.setText(intent.getStringExtra("AUTHOR"));
            edtTheLoai.setText(intent.getStringExtra("CATEGORY"));
            String imageUriString = intent.getStringExtra("IMAGE_URI");
            if (imageUriString != null) {
                imageUri = Uri.parse(imageUriString);
                imgAnhSach.setImageURI(imageUri);
            }
        } else {
            Toast.makeText(this, "Không tìm thấy thông tin sách.", Toast.LENGTH_SHORT).show();
            finish(); // Quay lại nếu không tìm thấy thông tin sách
        }
    }

    private void initImagePicker() {
        selectImageLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                        imageUri = result.getData().getData();
                        imgAnhSach.setImageURI(imageUri);
                    }
                });
    }

    private void openGallery() {
        if (ContextCompat.checkSelfPermission(this, android.Manifest.permission.READ_EXTERNAL_STORAGE)
                != PermissionChecker.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, new String[]{android.Manifest.permission.READ_EXTERNAL_STORAGE}, 100);
        } else {
            Intent intent = new Intent(Intent.ACTION_PICK);
            intent.setType("image/*");
            selectImageLauncher.launch(intent);
        }
    }

    private void updateBook() {
        String title = edtTenSach.getText().toString().trim();
        String author = edtTacGia.getText().toString().trim();
        String category = edtTheLoai.getText().toString().trim();

        if (title.isEmpty() || category.isEmpty()) {
            Toast.makeText(this, "Vui lòng nhập đầy đủ thông tin.", Toast.LENGTH_SHORT).show();
            return;
        }

        ContentValues values = new ContentValues();
        values.put("BookTitle", title);
        values.put("TenTacGia", author);
        values.put("TheLoaiSach", category);

        // Lưu trữ URI của ảnh
        if (imageUri != null) {
            values.put("Image", imageUri.toString());
        }

        Log.d("UpdateBook", "Updating book: " + values.toString());
        Log.d("UpdateBook", "Book ID: " + bookId);

        int rowsAffected = db.update("TruyenTranh", values, "ID=?", new String[]{String.valueOf(bookId)});

        Log.d("UpdateBook", "Rows affected: " + rowsAffected);

        if (rowsAffected > 0) {
            Toast.makeText(this, "Cập nhật sách thành công!", Toast.LENGTH_SHORT).show();
            finish();
        } else {
            Toast.makeText(this, "Cập nhật sách thất bại.", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == 100) { // Mã yêu cầu quyền đọc bộ nhớ
            if (grantResults.length > 0 && grantResults[0] == PermissionChecker.PERMISSION_GRANTED) {
                openGallery();
            } else {
                Toast.makeText(this, "Quyền truy cập bộ nhớ bị từ chối.", Toast.LENGTH_SHORT).show();
            }
        }
    }
}
