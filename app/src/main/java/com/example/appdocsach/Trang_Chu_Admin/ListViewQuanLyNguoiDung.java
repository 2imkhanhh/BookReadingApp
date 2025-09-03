package com.example.appdocsach.Trang_Chu_Admin;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.appdocsach.R;

public class ListViewQuanLyNguoiDung extends AppCompatActivity {
    Button btnView, btnDelete, btnEdit;
    ListView lvUsers;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_list_view_quan_ly_nguoi_dung);

        btnView = findViewById(R.id.btnView);
        btnDelete = findViewById(R.id.btnDelete);


        btnEdit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(ListViewQuanLyNguoiDung.this, SuaDuLieuNguoiDung.class);
                startActivity(intent);
            }
        });
    }
}