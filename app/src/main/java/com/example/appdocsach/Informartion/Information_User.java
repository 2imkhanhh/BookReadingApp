package com.example.appdocsach.Informartion;

import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.appdocsach.Database;
import com.example.appdocsach.R;

public class Information_User extends AppCompatActivity {

    ImageButton btnImgBack;
    Button btnEditUser;
    String argUserName;
    TextView txtHoTen, txtEmail, txtSDT, txtPass,txtBietDanh;
    SharedPreferences sharedPreferences;
    Database db = new Database(Information_User.this);
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_information_user);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        txtBietDanh = findViewById(R.id.txtTenRieng);
        btnImgBack = findViewById(R.id.btnImgBack);
        btnEditUser = findViewById(R.id.btnEditUser);
        txtHoTen = findViewById(R.id.txtName);
        txtEmail = findViewById(R.id.txtEmail);
        txtSDT = findViewById(R.id.txtPhone);
        txtPass = findViewById(R.id.txtPass);
        sharedPreferences = getSharedPreferences("luumataikhoan", MODE_PRIVATE);
        argUserName = sharedPreferences.getString("UserName",null);
        Log.d("UsrName dang nhap",argUserName!=null ?argUserName:"Không nhận dữ liệu");
        quaylai();
        SuaTT();
        ShowAll();



    }

    private void ShowAll() {
        Database db = new Database(Information_User.this);
        SQLiteDatabase database = db.getReadableDatabase();

        // Kiểm tra xem argUserName có giá trị hợp lệ không
        if (argUserName == null || argUserName.isEmpty()) {
            Log.d("ShowAll", "Tên người dùng không hợp lệ");
            return; // Kết thúc phương thức nếu tên người dùng không hợp lệ
        }

        Cursor c = database.rawQuery("SELECT * FROM Account WHERE Name = ?", new String[]{argUserName});

        // In tên cột
        for (int i = 0; i < c.getColumnCount(); i++) {
            Log.d("Column " + i, c.getColumnName(i));
        }

        if (c.moveToFirst()) {
            String HoTen = c.getString(5);
            String Email = c.getString(3);
            String SDT = c.getString(6);
            String Pass = c.getString(2);
            String TenRieng = c.getString(1);

            // Ghi log với kiểm tra null
            Log.d("Tên riêng", TenRieng != null ? TenRieng : "null");
            Log.d("Tên là", HoTen != null ? HoTen : "null");
            Log.d("Email", Email != null ? Email : "null");
            Log.d("SDT", SDT != null ? SDT : "null");
            Log.d("Mật khẩu", Pass != null ? Pass : "null");

            // Cập nhật TextView
            txtBietDanh.setText(TenRieng != null ? TenRieng:"chưa có tên");
            txtHoTen.setText(HoTen != null ? HoTen : "Chưa có tên");
            txtEmail.setText(Email != null ? Email : "Chưa có email");
            txtSDT.setText(SDT != null ? SDT : "Chưa có số điện thoại");
            txtPass.setText(Pass != null ? Pass : "Chưa có mật khẩu");
        } else {
            Log.d("ShowAll", "Không tìm thấy dữ liệu cho tên người dùng: " + argUserName);
        }

        c.close();
    }


    private void SuaTT() {
        btnEditUser.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Information_User.this,Edit_Information.class);
                Bundle bundle = new Bundle();
                bundle.putString("BietDanh", txtBietDanh.getText().toString());
                bundle.putString("HoTen", txtHoTen.getText().toString());
                bundle.putString("Email", txtEmail.getText().toString());
                bundle.putString("SDT", txtSDT.getText().toString());
                bundle.putString("PassWord", txtPass.getText().toString());
                intent.putExtra("ThongTin",bundle);
                startActivity(intent);
            }
        });

    }

    private void quaylai() {
        btnImgBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });
    }
}