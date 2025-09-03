package com.example.appdocsach.Trang_Chu_Admin;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.PopupMenu;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.appdocsach.Database;
import com.example.appdocsach.R;

public class SuaDuLieuNguoiDung extends AppCompatActivity {

    private TextView edtRole;
    private EditText edtUserName, edtEmail, edtHoTen, edtSdt;
    private Button btnSave;
    private Database database;
    private User user;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sua_du_lieu_nguoi_dung);


        edtUserName = findViewById(R.id.edtUserName);
        edtEmail = findViewById(R.id.edtEmail);
        edtHoTen = findViewById(R.id.edtHoTen);
        edtSdt = findViewById(R.id.edtSdt);
        edtRole = findViewById(R.id.edtRole);
        btnSave = findViewById(R.id.btnSave);

        database = new Database(this);

        //lấy đối tượng User từ Intent
        user = (User) getIntent().getSerializableExtra("USER_DATA");

        // Hiển thị thông tin người dùng
        edtUserName.setText(user.getName());
        edtEmail.setText(user.getEmail());
        edtHoTen.setText(user.getHoTen());
        edtSdt.setText(user.getSdt());
        edtRole.setText(user.getLoaiTaiKhoan());

        btnSave.setOnClickListener(v -> saveUserData());

        edtRole.setOnClickListener(v -> {
            PopupMenu popupMenu = new PopupMenu(this, edtRole);
            popupMenu.getMenu().add("user");
            popupMenu.getMenu().add("Admin");

            popupMenu.setOnMenuItemClickListener(item -> {
                edtRole.setText(item.getTitle());
                return true;
            });

            popupMenu.show();
        });
    }

    private void saveUserData() {
        String newUserName = edtUserName.getText().toString();
        String newEmail = edtEmail.getText().toString();
        String newHoTen = edtHoTen.getText().toString();
        String newSdt = edtSdt.getText().toString();
        String newRole = edtRole.getText().toString();

        if (!newEmail.endsWith("@gmail.com")) {
            Toast.makeText(this, "Email phải có đuôi @gmail.com", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!newSdt.matches("\\d+")) {
            Toast.makeText(this, "Số điện thoại không hợp lệ", Toast.LENGTH_SHORT).show();
            return;
        }

        SQLiteDatabase db = database.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("Name", newUserName);
        values.put("Email", newEmail);
        values.put("HoTen", newHoTen);
        values.put("SDT", newSdt);
        values.put("LoaiTaiKhoan", newRole);

        db.update("Account", values, "ID = ?", new String[]{String.valueOf(user.getId())});
        db.close();

        Toast.makeText(this, "Thông tin đã được cập nhật", Toast.LENGTH_SHORT).show();
        finish();
    }

}