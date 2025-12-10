package com.example.yogaapp.fragment;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.provider.MediaStore;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import com.bumptech.glide.Glide;
import com.example.yogaapp.*;

public class ProfileFragment extends Fragment {
    TextView tvName, tvUser, tvEmail;
    Button btnLogout, btnEditName, btnChangePass;
    ImageView imgAvatar;

    SessionManager session;
    DatabaseHelper db;

    ActivityResultLauncher<Intent> imagePickerLauncher;

    ExecutorService executor = Executors.newSingleThreadExecutor();
    Handler handler = new Handler(Looper.getMainLooper());

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_profile, container, false);

        tvName = view.findViewById(R.id.tvProfileName);
        tvUser = view.findViewById(R.id.tvProfileUser);
        tvEmail = view.findViewById(R.id.tvProfileEmail);
        btnLogout = view.findViewById(R.id.btnLogoutFrag);
        btnEditName = view.findViewById(R.id.btnEditName);
        btnChangePass = view.findViewById(R.id.btnChangePass);
        imgAvatar = view.findViewById(R.id.imgProfileAvatar);

        session = new SessionManager(getContext());
        db = new DatabaseHelper(getContext());

        imagePickerLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == Activity.RESULT_OK && result.getData() != null) {
                        Uri selectedImageUri = result.getData().getData();
                        if (selectedImageUri != null) {
                            Toast.makeText(getContext(), "Đang xử lý ảnh...", Toast.LENGTH_SHORT).show();

                            executor.execute(() -> {
                                String path = saveImageToInternalStorage(selectedImageUri);

                                handler.post(() -> {
                                    if (path != null) {
                                        db.updateAvatar(session.getUserId(), path);
                                        loadUserInfo();
                                        Toast.makeText(getContext(), "Đã cập nhật ảnh!", Toast.LENGTH_SHORT).show();
                                    } else {
                                        Toast.makeText(getContext(), "Lỗi: Không thể lưu ảnh", Toast.LENGTH_SHORT).show();
                                    }
                                });
                            });
                        }
                    }
                }
        );

        loadUserInfo();

        imgAvatar.setOnClickListener(v -> openGallery());

        btnEditName.setOnClickListener(v -> showEditNameDialog());
        btnChangePass.setOnClickListener(v -> showChangePassDialog());
        btnLogout.setOnClickListener(v -> {
            session.logout();
            Intent intent = new Intent(getContext(), LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
        });

        return view;
    }

    private void openGallery() {
        Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        imagePickerLauncher.launch(intent);
    }

    private String saveImageToInternalStorage(Uri uri) {
        try {
            if (getContext() == null) return null;
            InputStream inputStream = requireContext().getContentResolver().openInputStream(uri);
            Bitmap bitmap = BitmapFactory.decodeStream(inputStream);

            if (bitmap == null) {
                if(inputStream != null) inputStream.close();
                return null;
            }

            String fileName = "avatar_" + session.getUserId() + ".jpg";
            File file = new File(requireContext().getFilesDir(), fileName);
            FileOutputStream fos = new FileOutputStream(file);

            bitmap.compress(Bitmap.CompressFormat.JPEG, 90, fos);
            fos.close();
            inputStream.close();

            return file.getAbsolutePath();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private void loadUserInfo() {
        int userId = session.getUserId();
        String[] details = db.getUserDetails(userId);

        if (details[0] != null) tvName.setText(details[0]);
        else tvName.setText("Chưa cập nhật tên");

        tvUser.setText(details[1]);
        tvEmail.setText(details[2]);

        String avatarPath = details[3];
        if (avatarPath != null && !avatarPath.isEmpty()) {
            Glide.with(this)
                    .load(avatarPath)
                    .circleCrop()
                    .placeholder(R.drawable.ic_person)
                    .into(imgAvatar);
        } else {
            imgAvatar.setImageResource(R.drawable.ic_person);
        }
    }

    private void showEditNameDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        builder.setTitle("Đổi tên hiển thị");
        final EditText input = new EditText(getContext());
        input.setHint("Nhập tên mới");
        input.setText(tvName.getText().toString());
        builder.setView(input);
        builder.setPositiveButton("Lưu", (dialog, which) -> {
            String newName = input.getText().toString();
            if (!newName.isEmpty()) {
                db.updateFullName(session.getUserId(), newName);
                loadUserInfo();
                Toast.makeText(getContext(), "Đã cập nhật tên!", Toast.LENGTH_SHORT).show();
            }
        });
        builder.setNegativeButton("Hủy", (dialog, which) -> dialog.cancel());
        builder.show();
    }

    private void showChangePassDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        builder.setTitle("Đổi mật khẩu");
        android.widget.LinearLayout layout = new android.widget.LinearLayout(getContext());
        layout.setOrientation(android.widget.LinearLayout.VERTICAL);
        layout.setPadding(50, 20, 50, 20);

        final EditText inputOldPass = new EditText(getContext());
        inputOldPass.setHint("Mật khẩu cũ");
        inputOldPass.setInputType(android.text.InputType.TYPE_CLASS_TEXT | android.text.InputType.TYPE_TEXT_VARIATION_PASSWORD);
        layout.addView(inputOldPass);

        final EditText inputNewPass = new EditText(getContext());
        inputNewPass.setHint("Mật khẩu mới");
        inputNewPass.setInputType(android.text.InputType.TYPE_CLASS_TEXT | android.text.InputType.TYPE_TEXT_VARIATION_PASSWORD);
        layout.addView(inputNewPass);

        builder.setView(layout);
        builder.setPositiveButton("Đổi", (dialog, which) -> {
            String oldPass = inputOldPass.getText().toString();
            String newPass = inputNewPass.getText().toString();

            if (oldPass.isEmpty() || newPass.isEmpty()) {
                Toast.makeText(getContext(), "Vui lòng nhập đầy đủ", Toast.LENGTH_SHORT).show();
                return;
            }

            executor.execute(() -> {
                String hashedOldPass = HashUtils.hashPassword(oldPass);
                String hashedNewPass = HashUtils.hashPassword(newPass);

                boolean success = db.updatePassword(session.getUserId(), hashedOldPass, hashedNewPass);

                handler.post(() -> {
                    if (success) {
                        Toast.makeText(getContext(), "Đổi mật khẩu thành công!", Toast.LENGTH_SHORT).show();
                    } else {
                        Toast.makeText(getContext(), "Mật khẩu cũ không đúng!", Toast.LENGTH_SHORT).show();
                    }
                });
            });
        });
        builder.setNegativeButton("Hủy", (dialog, which) -> dialog.cancel());
        builder.show();
    }
}