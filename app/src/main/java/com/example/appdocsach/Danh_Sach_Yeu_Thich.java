package com.example.appdocsach;

import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class Danh_Sach_Yeu_Thich extends AppCompatActivity {

    ListView listView1;
    ArrayList<String> ListYeuThich = new ArrayList<>();
    ArrayAdapter<String> adapter;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_danh_sach_yeu_thich);

        listView1 =findViewById(R.id.LvYeuThich);

        Database database = new Database(Danh_Sach_Yeu_Thich.this);
        database.createDatabase();
        SQLiteDatabase db = database.openDatabase();

        SharedPreferences sharedPreferences = getSharedPreferences("luumataikhoan", MODE_PRIVATE);
        int mataikhoan = sharedPreferences.getInt("mataikhoan",0);  // 0 là giá trị mặc định nếu không tìm thấy

        String[] selectionArg = {String.valueOf(mataikhoan)};
        Cursor cursor = db.rawQuery("SELECT * FROM TruyenTranhYeuThich WHERE id_TaiKhoan = ?", selectionArg);

        if(cursor.moveToFirst()){
            do{
                String tenSach = cursor.getString(1);
                ListYeuThich.add(tenSach);
            }while (cursor.moveToNext());
        }

        listView1.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> adapterView, View view, int position, long id) {
                // Hiển thị dialog xác nhận việc xóa
                new AlertDialog.Builder(Danh_Sach_Yeu_Thich.this)
                        .setTitle("Xóa truyện")
                        .setMessage("Bạn có chắc chắn muốn xóa truyện này khỏi danh sách yêu thích?")
                        .setPositiveButton("Xóa", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialogInterface, int which) {
                                // Xóa truyện khỏi database
                                String tenSach = ListYeuThich.get(position);
                                xoaTruyenYeuThich(db, mataikhoan, tenSach);

                                // Xóa truyện khỏi danh sách hiển thị
                                ListYeuThich.remove(position);
                                adapter.notifyDataSetChanged();
                            }
                        })
                        .setNegativeButton("Hủy", null)
                        .show();
                return true;
            }
        });

        adapter = new ArrayAdapter<>(Danh_Sach_Yeu_Thich.this, android.R.layout.simple_list_item_1,ListYeuThich);
        listView1.setAdapter(adapter);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
    private void xoaTruyenYeuThich(SQLiteDatabase db, int maTaiKhoan, String tenSach) {
        // Điều kiện để xóa: tìm bản ghi có mã tài khoản và tên sách tương ứng
        String dieuKien = "id_TaiKhoan = ? AND story_title = ?";  // id_TaiKhoan là mã tài khoản, tenSach là tên sách

        // Các giá trị thay thế cho dấu hỏi (?)
        String[] giaTriThayThe = {String.valueOf(maTaiKhoan), tenSach};

        // Thực hiện lệnh xóa trong bảng TruyenTranhYeuThich
        db.delete("TruyenTranhYeuThich", dieuKien, giaTriThayThe);
    }
}