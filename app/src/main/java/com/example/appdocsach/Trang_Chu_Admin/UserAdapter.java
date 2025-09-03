package com.example.appdocsach.Trang_Chu_Admin;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import android.widget.ArrayAdapter;

import com.example.appdocsach.Database;
import com.example.appdocsach.R;

import java.util.List;

public class UserAdapter extends ArrayAdapter<User> {

    private Context context;
    private int resource;
    private List<User> userList;

    public UserAdapter(@NonNull Context context, int resource, @NonNull List<User> userList) {
        super(context, resource, userList);
        this.context = context;
        this.resource = resource;
        this.userList = userList;
    }

    @NonNull
    @Override
    public View getView(final int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        if (convertView == null) {
            LayoutInflater inflater = LayoutInflater.from(context);
            convertView = inflater.inflate(resource, parent, false);
        }

        // Ánh xạ các TextView và Button
        TextView tvUsername = convertView.findViewById(R.id.tvUsername);
        Button btnView = convertView.findViewById(R.id.btnView);
        Button btnEdit = convertView.findViewById(R.id.btnEdit);
        Button btnDelete = convertView.findViewById(R.id.btnDelete);


        // Lấy thông tin người dùng tại vị trí "position"
        final User user = userList.get(position);
        tvUsername.setText(user.getName());

        // Xử lý sự kiện nhấn nút "Xem"
        btnView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(context, ChiTietNguoiDungActivity.class);
                intent.putExtra("userID", user.getId());
                intent.putExtra("userName", user.getName());
                intent.putExtra("userEmail", user.getEmail());
                intent.putExtra("userLoaiTaiKhoan", user.getLoaiTaiKhoan());
                intent.putExtra("userHoTen", user.getHoTen());
                intent.putExtra("userPhone", user.getSdt());
                context.startActivity(intent);
            }
        });

        //Sửa dữ liệu người dùng
        btnEdit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Gọi hàm onEditButtonClick trong QuanLyNguoiDung
                if (context instanceof QuanLyNguoiDung) {
                    ((QuanLyNguoiDung) context).onEditButtonClick(user.getId());
                }
            }
        });

        // Xử lý sự kiện nhấn nút "Xoá"
        btnDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Tạo hộp thoại xác nhận
                new AlertDialog.Builder(context)
                        .setTitle("Xác nhận xoá")
                        .setMessage("Bạn có chắc chắn muốn xoá người dùng này không?")
                        .setPositiveButton("Xoá", new DialogInterface.OnClickListener() {
                            public void onClick(DialogInterface dialog, int which) {
                                // Nếu người dùng nhấn nút "Xoá", thực hiện thao tác xoá người dùng
                                Database database = new Database(context);
                                database.deleteUser(user.getId());
                                userList.remove(position);
                                notifyDataSetChanged();
                                Toast.makeText(context, "Xoá người dùng thành công", Toast.LENGTH_SHORT).show();
                            }
                        })
                        .setNegativeButton("Huỷ", null) // Nếu người dùng nhấn "Huỷ", đóng hộp thoại
                        .show();

            }
        });

        return convertView;
    }
}
