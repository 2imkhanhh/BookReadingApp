package com.example.appdocsach.Trang_Chu_Admin;

import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.appdocsach.Database;
import com.example.appdocsach.R;

import java.util.ArrayList;
import java.util.List;

public class QuanLyNguoiDung extends AppCompatActivity {

    private ListView lvUsers;
    private UserAdapter userAdapter;
    private ArrayList<User> userList;
    private Database database;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quan_ly_nguoi_dung);

        lvUsers = findViewById(R.id.lvUsers);
        database = new Database(this);
        database.createDatabase(); // Sao chép CSDL từ assets

        // Lấy dữ liệu người dùng từ cơ sở dữ liệu
        userList = new ArrayList<>(getUsersFromDatabase());

        // Tạo adapter và hiển thị danh sách người dùng trong ListView
        userAdapter = new UserAdapter(this, R.layout.activity_list_view_quan_ly_nguoi_dung, userList);
        lvUsers.setAdapter(userAdapter);
    }

    // Lấy dữ liệu người dùng từ cơ sở dữ liệu
    private List<User> getUsersFromDatabase() {
        List<User> userList = new ArrayList<>();
        SQLiteDatabase db = database.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT ID, Name, PassWord, Email, LoaiTaiKhoan, HoTen, SDT FROM Account", null);

        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(0);
                String name = cursor.getString(1);
                String password = cursor.getString(2);
                String email = cursor.getString(3);
                String loaiTaiKhoan = cursor.getString(4);
                String hoTen = cursor.getString(5);
                String sdt = cursor.getString(6);

                User user = new User(id, name, password, email, loaiTaiKhoan, hoTen, sdt);
                userList.add(user);
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return userList;
    }

    //truyền đối tượng User từ Activity này sang Activity khác
    public void onEditButtonClick(int userId) {
        User selectedUser = null;
        for (User user : userList) {
            if (user.getId() == userId) {
                selectedUser = user;
                break;
            }
        }
        if (selectedUser != null) {
            Intent intent = new Intent(this, SuaDuLieuNguoiDung.class);
            intent.putExtra("USER_DATA", selectedUser); // truyền User sang Activity SuaDuLieuNguoiDung
            startActivity(intent);
        }
    }
}