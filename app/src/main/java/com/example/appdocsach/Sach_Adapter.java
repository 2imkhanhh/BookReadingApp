package com.example.appdocsach;
import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.ArrayList;

public class Sach_Adapter extends ArrayAdapter<Sach> {
    private Activity context;
    private int layout;
    private ArrayList<Sach> sachList;
    private Database database;




    public Sach_Adapter(int layout, ArrayList<Sach> sachList, Activity context) {
        super(context, layout,sachList);
        this.layout = layout;
        this.sachList = sachList;
        this.context = context;
        this.database=new Database(context);
    }


    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        if (convertView == null) {
            LayoutInflater layoutInflater = context.getLayoutInflater();
            convertView = layoutInflater.inflate(layout, null);
        }
        Sach sach = sachList.get(position);

        Log.d("SachAdapter", "Tên sách: " + sach.getTenSach());
        Log.d("SachAdapter", "Thể loại (MoTa): " + sach.getTheLoai());
        Log.d("SachAdapter", "Tên tác giả: " + sach.getTenTacGia());

        TextView tvTieuDeSach = convertView.findViewById(R.id.txttieudesach);
        TextView tvTieuDeTheLoai = convertView.findViewById(R.id.txttieudetheloai);
        ImageView imageView = convertView.findViewById(R.id.img1);
        TextView tvYeuThich = convertView.findViewById(R.id.txtLike);
        TextView txtTacGia = convertView.findViewById(R.id.txtTenTacGia);



        byte[] anhDanhGia = sach.getImage();
        Bitmap anhSachBitMap = BitmapFactory.decodeByteArray(anhDanhGia,0,anhDanhGia.length);
        tvTieuDeSach.setText(sach.getTenSach());
        tvTieuDeTheLoai.setText(sach.getTheLoai());
        imageView.setImageBitmap(anhSachBitMap);
        txtTacGia.setText(sach.getTenTacGia());

        return  convertView;

    }

}



