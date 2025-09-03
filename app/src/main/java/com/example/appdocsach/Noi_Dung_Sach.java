package com.example.appdocsach;

import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Noi_Dung_Sach extends AppCompatActivity {

    ImageButton imgNext,imgReturn,imgReturn1 ;
    TextView txtNoiDung, txtChuongHienTai;
    int chuong = 1;
    int Id = -1;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_noi_dung_sach);

        txtNoiDung = findViewById(R.id.txtNoiDung);
        txtChuongHienTai = findViewById(R.id.chuongHienTai);
        imgNext = findViewById(R.id.ImgNext);

        imgReturn1 = findViewById(R.id.imgLeftTurn);
        imgReturn1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Noi_Dung_Sach.this,Trang_Chu_Sach.class);
                startActivity(intent);
            }
        });


        imgReturn = findViewById(R.id.ImgButton);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Intent intent = getIntent();
        Id = intent.getIntExtra("Id", -1);

        loadChuong(chuong, Id);
        txtChuongHienTai.setText(String.format("Chương %s", chuong));
        imgReturn.setVisibility(View.INVISIBLE);
        imgReturn1.setVisibility(View.VISIBLE); // Hiển thị imgReturn1 khi chương 1

        imgNext.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(chuong != layChuongCuoi(Id)) {
                    chuong++;
                    imgReturn.setVisibility(View.VISIBLE);
                    loadChuong(chuong, Id);
                    txtChuongHienTai.setText(String.format("Chương %s", chuong));

                    imgReturn1.setVisibility(chuong == 1 ? View.VISIBLE : View.GONE);
                }

                if(chuong == layChuongCuoi(Id)) {
                    imgNext.setVisibility(View.INVISIBLE);
                }
                imgReturn1.setVisibility(chuong == 1 ? View.VISIBLE : View.GONE);
            }
        });

        imgReturn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(chuong != 1) {
                    chuong--;
                    imgReturn.setVisibility(View.VISIBLE);
                    loadChuong(chuong, Id);
                    txtChuongHienTai.setText(String.format("Chương %s", chuong));

                    imgReturn1.setVisibility(chuong == 1 ? View.VISIBLE : View.GONE);
                }

                if(chuong == 1) {
                    imgReturn.setVisibility(View.INVISIBLE);
                }

                if(chuong != layChuongCuoi(Id)) {
                    imgNext.setVisibility(View.VISIBLE);
                }
                imgReturn1.setVisibility(chuong == 1 ? View.VISIBLE : View.GONE);
            }
        });


    }

    private void loadChuong(int chuong, int Id) {
        Database database = new Database(Noi_Dung_Sach.this);
        database.createDatabase();
        SQLiteDatabase db = database.openDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM Content WHERE Chuong = ? AND IdSach = ?", new String[]{String.valueOf(chuong), String.valueOf(Id)});


        if(cursor.getCount()==0){
            Toast.makeText(Noi_Dung_Sach.this, "Nothing in here", Toast.LENGTH_SHORT).show();
        }else{
            while (cursor.moveToNext()){
                String Noidung = cursor.getString(1);
                txtNoiDung.setText(Noidung);

            }
        }
        cursor.close();
        db.close();
    }

    private int layChuongCuoi(int Id) {
        int lastChuong = -1;
        Database database = new Database(Noi_Dung_Sach.this);
        database.createDatabase();
        SQLiteDatabase db = null;
        Cursor cursor = null;

        try {
            db = database.openDatabase();
            cursor = db.rawQuery("SELECT Chuong FROM Content WHERE IdSach = ? ORDER BY Chuong DESC LIMIT 1", new String[]{String.valueOf(Id)});
            if (cursor.moveToFirst()) {
                lastChuong = cursor.getInt(cursor.getColumnIndexOrThrow("Chuong")); // Sửa từ "IdSach" thành "Chuong"
            }
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(Noi_Dung_Sach.this, "Lỗi khi lấy chương: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        } finally {
            if (cursor != null && !cursor.isClosed()) {
                cursor.close();
            }
            if (db != null && db.isOpen()) {
                db.close();
            }
        }

        return lastChuong;
    }

}