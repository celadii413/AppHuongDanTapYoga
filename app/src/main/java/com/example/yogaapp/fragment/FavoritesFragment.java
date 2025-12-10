package com.example.yogaapp.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

import com.example.yogaapp.DatabaseHelper;
import com.example.yogaapp.R;
import com.example.yogaapp.SessionManager;
import com.example.yogaapp.YogaData;
import com.example.yogaapp.adapter.YogaAdapter;
import com.example.yogaapp.model.YogaPose;

public class FavoritesFragment extends Fragment {
    RecyclerView recyclerView;
    DatabaseHelper db;
    SessionManager session;
    TextView tvEmpty;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_favorite, container, false);

        recyclerView = view.findViewById(R.id.recyclerFav);

        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        db = new DatabaseHelper(getContext());
        session = new SessionManager(getContext());

        loadFavorites();
        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
        loadFavorites();
    }

    private void loadFavorites() {
        List<String> favNames = db.getFavoriteList(session.getUserId());

        List<YogaPose> allPoses = YogaData.getAllPoses();

        List<YogaPose> favList = new ArrayList<>();

        for (YogaPose pose : allPoses) {
            if (favNames.contains(pose.name)) {
                favList.add(pose);
            }
        }

        YogaAdapter adapter = new YogaAdapter(getContext(), favList);
        recyclerView.setAdapter(adapter);
    }
}