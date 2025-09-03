package com.example.appdocsach.Dang_Nhap;

import android.content.ContentValues;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.icu.util.Calendar;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.appdocsach.Database;
import com.example.appdocsach.R;
import com.example.appdocsach.Trang_Quan_Ly_Sach.Trang_Chu_Quan_Ly_Sach;

import java.text.SimpleDateFormat;

public class Dang_Ky extends AppCompatActivity {

    Button btnXacNhan,btnQuayLai;
    EditText edtDKY,edtMK,edtEmail;
    TextView txtTime;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_dang_ky);

        edtDKY = findViewById(R.id.edtdkytk);
        edtMK = findViewById(R.id.edtdkymk);
        edtEmail = findViewById(R.id.edtEmail);
        btnXacNhan = findViewById(R.id.btnXacnhan);
        btnQuayLai = findViewById(R.id.btnQuayLai);
        txtTime = findViewById(R.id.txtTime);


        Calendar calendar = Calendar.getInstance();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd/MM/YYYY");
        txtTime.setText(simpleDateFormat.format(calendar.getTime()));

        Database database = new Database(Dang_Ky.this);
        database.createDatabase();
        SQLiteDatabase db = database.openDatabase();


        btnXacNhan.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String username = edtDKY.getText().toString().trim();
                String password = edtMK.getText().toString().trim();
                String email = edtEmail.getText().toString().trim();
                if(!username.isEmpty() && !password.isEmpty() && !email.isEmpty()){
                    if(!isValidEmail(email)){
                        Toast.makeText(Dang_Ky.this, "Email ko hợp lệ", Toast.LENGTH_SHORT).show();
                        Toast.makeText(Dang_Ky.this, "Vui lòng nhập lại email", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    String[] selectionArg = { username , email};
                    Cursor databaseUser = db.rawQuery("SELECT * FROM Account WHERE Name = ? OR Email = ?",selectionArg);
                    if (databaseUser.getCount() > 0) {
                        // Kiểm tra xem lỗi là do trùng tên tài khoản hay email
                        if (databaseUser.moveToFirst()) {
                            String Username = databaseUser.getString(1);
                            String Email = databaseUser.getString(3);
                            if (Username.equals(username)) {
                                Toast.makeText(Dang_Ky.this, "Tài khoản này đã bị trùng", Toast.LENGTH_SHORT).show();
                            } else if (Email.equals(email)) {
                                Toast.makeText(Dang_Ky.this, "Email đã tồn tại, vui lòng chọn email khác", Toast.LENGTH_SHORT).show();
                            }
                        }
                    } else {
                        try {
                            ContentValues cv = new ContentValues();
                            cv.put("Name", username);
                            cv.put("PassWord", password);
                            cv.put("Email", email);
                            cv.put("LoaiTaiKhoan","user");
                            cv.put("HoTen","null");
                            cv.put("SDT","null");
                            long result =  db.insert("Account",null,cv);
                            Toast.makeText(Dang_Ky.this, "Đã thêm thành công", Toast.LENGTH_SHORT).show();
                            finish();
                        } catch (Exception e) {
                            Toast.makeText(Dang_Ky.this, "" + e.getMessage(), Toast.LENGTH_LONG).show();
                            e.printStackTrace();  // In lỗi ra log để dễ dàng theo dõi
                        }
                    }
                    database.close();
                    databaseUser.close();
                }
                else {
                    Toast.makeText(Dang_Ky.this, "Vui lòng điền vào tất cả các trường", Toast.LENGTH_SHORT).show();
                }
            }
        });

        btnQuayLai.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Dang_Ky.this, Trang_Chu_Quan_Ly_Sach.class);
                startActivity(intent);
            }
        });
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
    private boolean isValidEmail(String email){
        String emailPattern = "[a-zA-Z0-9._-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{3,}";
        return email.matches(emailPattern);
    }
}