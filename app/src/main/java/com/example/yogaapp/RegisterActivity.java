package com.example.yogaapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class RegisterActivity extends AppCompatActivity {
    EditText eName, eUser, eEmail, ePass, eRePass;
    Button btnReg;
    TextView tvBack;
    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        db = new DatabaseHelper(this);
        eName = findViewById(R.id.regName);
        eUser = findViewById(R.id.regUser);
        eEmail = findViewById(R.id.regEmail);
        ePass = findViewById(R.id.regPass);
        eRePass = findViewById(R.id.regRePass);
        btnReg = findViewById(R.id.btnRegAction);
        tvBack = findViewById(R.id.tvBackLogin);

        btnReg.setOnClickListener(v -> {
            String n = eName.getText().toString();
            String u = eUser.getText().toString();
            String e = eEmail.getText().toString();
            String p = ePass.getText().toString();
            String rp = eRePass.getText().toString();

            if(n.isEmpty() || u.isEmpty() || e.isEmpty() || p.isEmpty()) {
                Toast.makeText(this, "Điền đầy đủ thông tin", Toast.LENGTH_SHORT).show();
            } else if(!p.equals(rp)) {
                Toast.makeText(this, "Mật khẩu không khớp", Toast.LENGTH_SHORT).show();
            } else {
                if(db.registerUser(n, u, e, p)) {
                    Toast.makeText(this, "Đăng ký thành công", Toast.LENGTH_SHORT).show();
                    finish();
                } else {
                    Toast.makeText(this, "Lỗi: Có thể username đã tồn tại", Toast.LENGTH_SHORT).show();
                }
            }
        });

        tvBack.setOnClickListener(v -> finish());
    }
}