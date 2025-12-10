package com.example.yogaapp.fragment;

import android.app.AlertDialog;
import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import com.example.yogaapp.*;
import com.example.yogaapp.adapter.ScheduleAdapter;
import com.example.yogaapp.model.ScheduleItem;

public class ScheduleFragment extends Fragment {
    RecyclerView recyclerView;
    DatabaseHelper db;
    SessionManager session;
    TextView tabUpcoming, tabHistory;

    List<ScheduleItem> listUpcoming = new ArrayList<>();
    List<ScheduleItem> listHistory = new ArrayList<>();

    boolean isShowingHistory = false;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_schedule, container, false);

        recyclerView = view.findViewById(R.id.recyclerSchedule);
        tabUpcoming = view.findViewById(R.id.tabUpcoming);
        tabHistory = view.findViewById(R.id.tabHistory);

        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        db = new DatabaseHelper(getContext());
        session = new SessionManager(getContext());

        tabUpcoming.setOnClickListener(v -> switchTab(false));
        tabHistory.setOnClickListener(v -> switchTab(true));

        loadData();
        return view;
    }

    private void loadData() {
        listUpcoming.clear();
        listHistory.clear();

        List<ScheduleItem> allItems = db.getAllSchedules(session.getUserId());

        SimpleDateFormat sdf = new SimpleDateFormat("d/M/yyyy - H:m", Locale.getDefault());
        Date now = new Date();

        for (ScheduleItem item : allItems) {
            boolean isPast = false;
            try {
                Date itemDate = sdf.parse(item.time);
                if (itemDate != null && itemDate.before(now)) {
                    isPast = true;
                }
            } catch (Exception e) { e.printStackTrace(); }

            if (item.status == 1 || isPast) {
                listHistory.add(item);
            } else {
                listUpcoming.add(item);
            }
        }

        updateUI();
    }

    private void switchTab(boolean showHistory) {
        isShowingHistory = showHistory;

        if (showHistory) {
            tabHistory.setBackgroundResource(R.drawable.bg_tab_selected);
            tabHistory.setTextColor(Color.WHITE);

            tabUpcoming.setBackgroundResource(R.drawable.bg_tab_unselected);
            tabUpcoming.setTextColor(Color.parseColor("#00695C"));

        } else {
            tabUpcoming.setBackgroundResource(R.drawable.bg_tab_selected);
            tabUpcoming.setTextColor(Color.WHITE);

            tabHistory.setBackgroundResource(R.drawable.bg_tab_unselected);
            tabHistory.setTextColor(Color.parseColor("#00695C"));
        }

        updateUI();
    }

    private void updateUI() {
        List<ScheduleItem> dataToShow = isShowingHistory ? listHistory : listUpcoming;

        ScheduleAdapter adapter = new ScheduleAdapter(getContext(), dataToShow, isShowingHistory, new ScheduleAdapter.OnItemClickListener() {
            @Override
            public void onComplete(int id) {
                db.updateScheduleStatus(id, 1);
                Toast.makeText(getContext(), "Tuyệt vời! Đã hoàn thành.", Toast.LENGTH_SHORT).show();
                loadData();
            }

            @Override
            public void onDelete(int id) {
                new AlertDialog.Builder(getContext())
                        .setTitle("Xóa lịch tập")
                        .setMessage("Bạn có chắc muốn xóa không?")
                        .setPositiveButton("Xóa", (dialog, which) -> {
                            db.deleteSchedule(id);
                            loadData();
                            Toast.makeText(getContext(), "Đã xóa.", Toast.LENGTH_SHORT).show();
                        })
                        .setNegativeButton("Hủy", null)
                        .show();
            }
        });
        recyclerView.setAdapter(adapter);
    }

    @Override
    public void onResume() {
        super.onResume();
        loadData();
    }
}