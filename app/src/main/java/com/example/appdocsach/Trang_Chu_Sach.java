package com.example.appdocsach;

import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.appdocsach.Trang_Chu.Trang_Chu;

import java.util.ArrayList;

public class Trang_Chu_Sach extends AppCompatActivity {

    ListView listView;
    ImageView imgView;
    ImageButton imgReturn;
    ArrayAdapter<Sach> sachAdapter;
    ArrayList<Sach> sachList = new ArrayList<>();
    EditText edtSearch;
    TextView txtYeuThich;
    String theLoai;
    @Override

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_trang_chu_sach);

        listView = findViewById(R.id.lvSach);
        edtSearch = findViewById(R.id.edtSearch);
        imgView = findViewById(R.id.imgView);
        imgReturn = findViewById(R.id.imgReturn);

        Database database = new Database(Trang_Chu_Sach.this);
        database.createDatabase();
        SQLiteDatabase db = database.openDatabase();

        Intent intent = getIntent();
        theLoai = intent.getStringExtra("theLoai");
        Cursor cursor = db.rawQuery("Select * from TruyenTranh where TheLoaiSach = ?",new String[]{theLoai});
        if(cursor.getCount()==0){
            Toast.makeText(this, "Khong co du lieu", Toast.LENGTH_SHORT).show();
        }else{
            while (cursor.moveToNext()){
                int Id = cursor.getInt(0);
                byte[] Hinhanh1 = cursor.getBlob(1);
                String Ten = cursor.getString(2);
                String TenTacGia = cursor.getString(4);
                String MoTa = cursor.getString(3);
                sachList.add(new Sach(Id,Hinhanh1,Ten,TenTacGia ,MoTa));
            }
        }
        sachAdapter = new Sach_Adapter(R.layout.sach_custom,sachList,Trang_Chu_Sach.this);
        listView.setAdapter(sachAdapter);

        cursor.close();
        db.close();


        imgReturn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Toast.makeText(Trang_Chu_Sach.this, "Bạn da an vao day", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(Trang_Chu_Sach.this, Trang_Chu.class);
                startActivity(intent);
            }
        });

        imgView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent1 = new Intent(Trang_Chu_Sach.this,Danh_Sach_Yeu_Thich.class);
                startActivity(intent1);
            }
        });

        // Tìm kiếm trong danh sách sách khi người dùng nhập từ khóa
        edtSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {
            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                String keyword = edtSearch.getText().toString().trim();
                if (!keyword.isEmpty()) {
                    SQLiteDatabase db = database.getReadableDatabase();
                    Cursor cursor = db.rawQuery(
                            "SELECT * FROM TruyenTranh WHERE BookTitle LIKE ?", new String[]{"%" + keyword + "%"});
                    ArrayList<Sach> searchResult = new ArrayList<>();
                    if (cursor.moveToFirst()) {
                        do {
                            int Id = cursor.getInt(0);
                            byte[] Hinhanh1 = cursor.getBlob(1);
                            String Ten = cursor.getString(2);
                            String TenTacGia = cursor.getString(4);
                            String MoTa = cursor.getString(3);
                            searchResult.add(new Sach(Id, Hinhanh1, Ten,TenTacGia, MoTa ));
                        } while (cursor.moveToNext());
                    }
                    cursor.close();
                    sachAdapter = new Sach_Adapter(R.layout.sach_custom, searchResult, Trang_Chu_Sach.this);
                    listView.setAdapter(sachAdapter);
                } else {
                    // Nếu không có từ khóa, hiển thị lại danh sách ban đầu
                    sachAdapter = new Sach_Adapter(R.layout.sach_custom, sachList, Trang_Chu_Sach.this);
                    listView.setAdapter(sachAdapter);
                }
            }

            @Override
            public void afterTextChanged(Editable editable) {
            }
        });


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                Sach sach = sachList.get(i);
                Intent intent = new Intent(Trang_Chu_Sach.this, Noi_Dung_Sach.class);
                intent.putExtra("Id", sach.getId());
                startActivity(intent);
            }
        });
    }
}