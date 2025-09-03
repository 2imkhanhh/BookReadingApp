package com.example.appdocsach.Trang_Quan_Ly_Sach;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.content.Intent;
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

import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;

public class Them_Sach extends AppCompatActivity {

    private EditText editText, editText1, edtTacGia;
    private Button btnAdd;
    private ImageView btnBack, imgAnhSach, btnHinhAnh;
    private Database database;
    private SQLiteDatabase db;
//    Byte[] anh;
    private Uri imageUri;

    private ActivityResultLauncher<Intent> selectImageLauncher;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.them_sach);

        // Khởi tạo cơ sở dữ liệu
        database = new Database(Them_Sach.this);
        database.createDatabase();
        db = database.openDatabase();

        // Ánh xạ các View
        editText = findViewById(R.id.editText);
        editText1 = findViewById(R.id.editText2);
        edtTacGia = findViewById(R.id.editTacGia);
        btnAdd = findViewById(R.id.btnAdd);
        btnHinhAnh = findViewById(R.id.btnFolder);
        imgAnhSach = findViewById(R.id.imgAnhSach);
        btnBack = findViewById(R.id.btnBack);

        // Thiết lập sự kiện cho nút quay lại
        btnBack.setOnClickListener(view -> finish()); // Quay lại Activity trước

        // Khởi tạo ActivityResultLauncher để chọn ảnh
        selectImageLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                        imageUri = result.getData().getData();
                        imgAnhSach.setImageURI(imageUri);
                    }
                });

        // Thiết lập sự kiện cho nút thêm sách
        btnAdd.setOnClickListener(v -> addBook());

        // Thiết lập sự kiện cho nút chọn hình ảnh
        btnHinhAnh.setOnClickListener(v -> openGallery());
    }

    private void openGallery() {
        // Kiểm tra quyền truy cập
        if (ContextCompat.checkSelfPermission(this, android.Manifest.permission.READ_EXTERNAL_STORAGE)
                != PermissionChecker.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, new String[]{android.Manifest.permission.READ_EXTERNAL_STORAGE}, 100);
        } else {
            Intent intent = new Intent(Intent.ACTION_PICK);
            intent.setType("image/*");
            selectImageLauncher.launch(intent); // Sử dụng ActivityResultLauncher
        }
    }

    private void addBook() {
        String name = editText.getText().toString().trim();
        String tacGia = edtTacGia.getText().toString().trim();
        String theloai = editText1.getText().toString().trim();

        // Kiểm tra thông tin đầu vào
        if (name.isEmpty() || theloai.isEmpty()) {
            Toast.makeText(this, "Vui lòng nhập đầy đủ thông tin.", Toast.LENGTH_SHORT).show();
            return;
        }

        if (db == null) {
            Toast.makeText(this, "Cơ sở dữ liệu chưa được mở.", Toast.LENGTH_SHORT).show();
            return;
        }

        ContentValues values = new ContentValues();
        values.put("BookTitle", name);
        values.put("TenTacGia", tacGia);
        values.put("TheLoaiSach", theloai);

        // Chỉ thêm ImageUri nếu nó không null
        if (imageUri != null) {
            values.put("Image", imageUri.toString());
        }

        long newRowId = db.insert("TruyenTranh", null, values);
        if (newRowId != -1) {
            Toast.makeText(this, "Thêm sách thành công!", Toast.LENGTH_SHORT).show();
            clearInputs(); // Gọi phương thức để xóa thông tin
        } else {
            Toast.makeText(this, "Thêm sách thất bại.", Toast.LENGTH_SHORT).show();
        }
    }

//    @Override
//    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
//        super.onActivityResult(requestCode, resultCode, data);
//        if(requestCode == 2 && resultCode == RESULT_OK && data != null) {
//            Bitmap bitmap = (Bitmap) data.getExtras().get("data");
//            imgAnhSach.setImageBitmap(bitmap);
//            anh = getBytesFromBitmap(bitmap);
//        }
//
//        if(requestCode == 3 && resultCode == RESULT_OK && data != null) {
//            Uri uri = data.getData();
//            try {
//                InputStream inputStream = getContentResolver().openInputStream(uri);
//                Bitmap bitmap = BitmapFactory.decodeStream(inputStream);
//                imgAnhSach.setImageBitmap(bitmap);
//                anh = getBytesFromBitmap(bitmap);
//            } catch (FileNotFoundException e) {
//                throw new RuntimeException(e);
//            }
//
//        }
//    }

    // Chuyen bitmap thanh byte
//    public byte[] getBytesFromBitmap(Bitmap bitmap) {
//        ByteArrayOutputStream stream = new ByteArrayOutputStream();
//        bitmap.compress(Bitmap.CompressFormat.JPEG, 100, stream);
//        return stream.toByteArray();
//    }

    private void clearInputs() {
        editText.setText("");
        edtTacGia.setText("");
        editText1.setText("");
        imgAnhSach.setImageURI(null); // Xóa ảnh đã chọn
        imageUri = null; // Đặt lại Uri
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == 100) {
            if (grantResults.length > 0 && grantResults[0] == PermissionChecker.PERMISSION_GRANTED) {
                openGallery();
            } else {
                Toast.makeText(this, "Quyền truy cập bộ nhớ bị từ chối.", Toast.LENGTH_SHORT).show();
            }
        }
    }
}
