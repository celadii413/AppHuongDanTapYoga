package com.example.yogaapp;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.MediaController;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.VideoView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Calendar;
import com.example.yogaapp.model.YogaPose;

public class DetailActivity extends AppCompatActivity {
    VideoView videoView;
    TextView tvName, tvDesc, tvInstructions;
    Button btnSchedule;
    ImageView btnBack;
    ImageButton btnFav;

    DatabaseHelper db;
    SessionManager session;
    String poseName;
    boolean isFav = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        db = new DatabaseHelper(this);
        session = new SessionManager(this);
        int userId = session.getUserId();

        videoView = findViewById(R.id.videoView);
        tvName = findViewById(R.id.tvDetailTitle);
        tvDesc = findViewById(R.id.tvDetailDesc);
        tvInstructions = findViewById(R.id.tvDetailInstructions);
        btnSchedule = findViewById(R.id.btnAddToSchedule);
        btnBack = findViewById(R.id.btnBackDetail);
        btnFav = findViewById(R.id.btnFavoriteDetail);

        poseName = getIntent().getStringExtra("name");

        YogaPose pose = db.getPoseByName(poseName);
        int videoRes = 0;

        if (pose != null) {
            tvName.setText(pose.name);
            tvDesc.setText(pose.description);

            String formattedInstructions = pose.instructions.replace("\\n", "\n");
            tvInstructions.setText(formattedInstructions);

            videoRes = pose.videoRes;
        } else {
            String desc = getIntent().getStringExtra("desc");
            videoRes = getIntent().getIntExtra("video", 0);
            tvName.setText(poseName);
            tvDesc.setText(desc);
            tvInstructions.setText("Thông tin đang cập nhật...");
        }

        if (videoRes != 0) {
            String path = "android.resource://" + getPackageName() + "/" + videoRes;
            videoView.setVideoURI(Uri.parse(path));
            MediaController mediaController = new MediaController(this);
            videoView.setMediaController(mediaController);
            mediaController.setAnchorView(videoView);
            videoView.setOnErrorListener((mp, what, extra) -> {
                Toast.makeText(this, "Không thể phát video", Toast.LENGTH_SHORT).show();
                return true;
            });
            videoView.start();
        }

        btnBack.setOnClickListener(v -> finish());
        btnSchedule.setOnClickListener(v -> showDateTimeDialog());

        if (db.isFavorite(userId, poseName)) {
            btnFav.setImageResource(R.drawable.ic_heart_red);
            isFav = true;
        } else {
            btnFav.setImageResource(R.drawable.ic_heart_white);
            isFav = false;
        }

        btnFav.setOnClickListener(v -> {
            if (isFav) {
                db.removeFavorite(userId, poseName);
                btnFav.setImageResource(R.drawable.ic_heart_white);
                Toast.makeText(this, "Đã xóa khỏi yêu thích", Toast.LENGTH_SHORT).show();
                isFav = false;
            } else {
                db.addFavorite(userId, poseName);
                btnFav.setImageResource(R.drawable.ic_heart_red);
                Toast.makeText(this, "Đã thêm vào yêu thích", Toast.LENGTH_SHORT).show();
                isFav = true;
            }
        });
    }

    private void showDateTimeDialog() {
        Calendar c = Calendar.getInstance();
        new DatePickerDialog(this, (view, year, month, day) -> {
            new TimePickerDialog(this, (view1, hour, minute) -> {
                String dateTime = day + "/" + (month + 1) + "/" + year + " - " + hour + ":" + minute;
                db.addSchedule(session.getUserId(), poseName, dateTime);
                Toast.makeText(this, "Đã lưu lịch tập!", Toast.LENGTH_SHORT).show();
            }, c.get(Calendar.HOUR_OF_DAY), c.get(Calendar.MINUTE), true).show();
        }, c.get(Calendar.YEAR), c.get(Calendar.MONTH), c.get(Calendar.DAY_OF_MONTH)).show();
    }
}