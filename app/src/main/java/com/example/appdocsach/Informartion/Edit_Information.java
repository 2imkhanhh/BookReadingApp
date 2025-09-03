package com.example.appdocsach.Informartion;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.appdocsach.Database;
import com.example.appdocsach.R;

public class Edit_Information extends AppCompatActivity {

    ImageButton btnBack;
    Database db = new Database(this);
    String Name;
    EditText edtHoTen, edtEmail, edtSDT, edtPass;
    TextView txtBietDanh;
    Button btnCapNhat;
    SharedPreferences sharedPreferences;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_edit_information);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        txtBietDanh = findViewById(R.id.txtTenRieng);
        btnCapNhat = findViewById(R.id.btnCapNhat);
        btnBack = findViewById(R.id.btnImgBack);
        edtHoTen = findViewById(R.id.edtName);
        edtEmail = findViewById(R.id.edtEmail);
        edtSDT = findViewById(R.id.edtPhone);
        edtPass = findViewById(R.id.edtPass);
        sharedPreferences = getSharedPreferences("luumataikhoan", MODE_PRIVATE);
        Name = sharedPreferences.getString("UserName",null);
        HienThiIntent();
        CapNhat();
        TroLai();

    }

    private void CapNhat() {
        btnCapNhat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                db.createDatabase();
                String HoTen = edtHoTen.getText().toString();
                String Email = edtEmail.getText().toString();
                String SDT = edtSDT.getText().toString();
                String Pass = edtPass.getText().toString();
                db.UpdateInformationUser(Name,HoTen,Email,SDT,Pass);
                db.closeDatabase();
            }
        });
    }

    private void TroLai() {
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Edit_Information.this,Information_User.class);
                startActivity(intent);
                finish();
            }
        });
    }

    private void HienThiIntent() {
        Intent intent = getIntent();
        Bundle bundle = intent.getBundleExtra("ThongTin");
        String BietDanh = bundle.getString("BietDanh");
        String HoTen = bundle.getString("HoTen");
        String Email = bundle.getString("Email");
        String SDT = bundle.getString("SDT");
        String Pass = bundle.getString("PassWord");
        txtBietDanh.setText(Name);
        edtHoTen.setText(HoTen);
        edtEmail.setText(Email);
        edtSDT.setText(SDT);
        edtPass.setText(Pass);
    }
}