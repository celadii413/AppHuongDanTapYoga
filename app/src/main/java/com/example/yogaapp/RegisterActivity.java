package com.example.yogaapp;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class RegisterActivity extends AppCompatActivity {
    EditText eName, eUser, eEmail, ePass, eRePass;
    Button btnReg;
    TextView tvBack;
    DatabaseHelper db;

    ExecutorService executor = Executors.newSingleThreadExecutor();
    Handler handler = new Handler(Looper.getMainLooper());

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
            String n = eName.getText().toString().trim();
            String u = eUser.getText().toString().trim();
            String e = eEmail.getText().toString().trim();
            String p = ePass.getText().toString();
            String rp = eRePass.getText().toString();

            if(n.isEmpty() || u.isEmpty() || e.isEmpty() || p.isEmpty()) {
                Toast.makeText(this, "Điền đầy đủ thông tin", Toast.LENGTH_SHORT).show();
                return;
            }

            if (!android.util.Patterns.EMAIL_ADDRESS.matcher(e).matches()) {
                Toast.makeText(this, "Email không hợp lệ (Phải có dạng abc@domain.com)", Toast.LENGTH_SHORT).show();
                return;
            }

            if(!p.equals(rp)) {
                Toast.makeText(this, "Mật khẩu không khớp", Toast.LENGTH_SHORT).show();
                return;
            }

            btnReg.setEnabled(false);

            executor.execute(() -> {
                String hashedPass = HashUtils.hashPassword(p);
                boolean isSuccess = db.registerUser(n, u, e, hashedPass);

                handler.post(() -> {
                    btnReg.setEnabled(true);
                    if(isSuccess) {
                        Toast.makeText(this, "Đăng ký thành công", Toast.LENGTH_SHORT).show();
                        finish();
                    } else {
                        Toast.makeText(this, "Lỗi: Username hoặc Email đã tồn tại", Toast.LENGTH_SHORT).show();
                    }
                });
            });
        });

        tvBack.setOnClickListener(v -> finish());
    }
}