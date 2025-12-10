package com.example.yogaapp;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class LoginActivity extends AppCompatActivity {
    EditText edtUser, edtPass;
    Button btnLogin;
    TextView tvRegister, tvForgot;
    DatabaseHelper db;
    SessionManager session;

    ExecutorService executor = Executors.newSingleThreadExecutor();
    Handler handler = new Handler(Looper.getMainLooper());

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        session = new SessionManager(this);

        if(session.isLoggedIn()){
            startActivity(new Intent(this, MainActivity.class));
            finish();
        }

        setContentView(R.layout.activity_login);
        db = new DatabaseHelper(this);

        edtUser = findViewById(R.id.edtLogUser);
        edtPass = findViewById(R.id.edtLogPass);
        btnLogin = findViewById(R.id.btnLogAction);
        tvRegister = findViewById(R.id.tvGoRegister);
        tvForgot = findViewById(R.id.tvForgotPassword);

        btnLogin.setOnClickListener(v -> {
            String u = edtUser.getText().toString();
            String p = edtPass.getText().toString();

            if(u.isEmpty() || p.isEmpty()) {
                Toast.makeText(this, "Nhập đủ thông tin", Toast.LENGTH_SHORT).show();
            } else {
                btnLogin.setEnabled(false);
                Toast.makeText(this, "Đang xử lý...", Toast.LENGTH_SHORT).show();

                executor.execute(() -> {
                    String hashedPass = HashUtils.hashPassword(p);

                    int userId = db.checkLogin(u, hashedPass);

                    handler.post(() -> {
                        btnLogin.setEnabled(true);
                        if(userId != -1) {
                            session.createSession(userId);
                            startActivity(new Intent(this, MainActivity.class));
                            finish();
                        } else {
                            Toast.makeText(this, "Sai tài khoản hoặc mật khẩu", Toast.LENGTH_SHORT).show();
                        }
                    });
                });
            }
        });

        tvRegister.setOnClickListener(v -> startActivity(new Intent(this, RegisterActivity.class)));

        tvForgot.setOnClickListener(v -> showForgotPasswordDialog());
    }

    private void showForgotPasswordDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Lấy lại mật khẩu");

        View view = LayoutInflater.from(this).inflate(R.layout.activity_register, null);

        android.widget.LinearLayout layout = new android.widget.LinearLayout(this);
        layout.setOrientation(android.widget.LinearLayout.VERTICAL);
        layout.setPadding(50, 20, 50, 20);

        final EditText inputUser = new EditText(this);
        inputUser.setHint("Nhập Username đã đăng ký");
        layout.addView(inputUser);

        final EditText inputEmail = new EditText(this);
        inputEmail.setHint("Nhập Email đã đăng ký");
        layout.addView(inputEmail);

        final EditText inputNewPass = new EditText(this);
        inputNewPass.setHint("Nhập mật khẩu MỚI");
        inputNewPass.setInputType(android.text.InputType.TYPE_CLASS_TEXT | android.text.InputType.TYPE_TEXT_VARIATION_PASSWORD);
        layout.addView(inputNewPass);

        builder.setView(layout);

        builder.setPositiveButton("Đổi mật khẩu", (dialog, which) -> {
            String user = inputUser.getText().toString();
            String email = inputEmail.getText().toString();
            String newPass = inputNewPass.getText().toString();

            executor.execute(() -> {
                String hashedNewPass = HashUtils.hashPassword(newPass);
                boolean success = db.resetPassword(user, email, hashedNewPass);

                handler.post(() -> {
                    if (success) {
                        Toast.makeText(this, "Đổi mật khẩu thành công! Hãy đăng nhập lại.", Toast.LENGTH_SHORT).show();
                    } else {
                        Toast.makeText(this, "Sai Username hoặc Email!", Toast.LENGTH_SHORT).show();
                    }
                });
            });
        });

        builder.setNegativeButton("Hủy", (dialog, which) -> dialog.cancel());
        builder.show();
    }
}