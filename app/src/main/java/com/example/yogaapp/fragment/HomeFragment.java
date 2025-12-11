package com.example.yogaapp.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.appcompat.widget.SearchView;
import java.util.ArrayList;
import java.util.List;
import java.text.Normalizer;
import java.util.regex.Pattern;

import com.example.yogaapp.DatabaseHelper;
import com.example.yogaapp.R;
import com.example.yogaapp.adapter.YogaAdapter;
import com.example.yogaapp.model.YogaPose;

public class HomeFragment extends Fragment {
    RecyclerView recyclerView;
    List<YogaPose> list;
    YogaAdapter adapter;
    SearchView searchView;
    DatabaseHelper db;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        recyclerView = view.findViewById(R.id.recyclerHome);
        searchView = view.findViewById(R.id.searchViewHome);

        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        db = new DatabaseHelper(getContext());
        list = db.getAllPoses();

        adapter = new YogaAdapter(getContext(), list);
        recyclerView.setAdapter(adapter);

        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) { return false; }

            @Override
            public boolean onQueryTextChange(String newText) {
                filter(newText);
                return true;
            }
        });

        searchView.setIconifiedByDefault(false);
        searchView.clearFocus();

        return view;
    }

    private void filter(String text) {
        String searchTextNormalized = removeAccent(text);
        List<YogaPose> filteredList = new ArrayList<>();
        for (YogaPose item : list) {
            String itemNameNormalized = removeAccent(item.name);
            if (itemNameNormalized.contains(searchTextNormalized)) {
                filteredList.add(item);
            }
        }
        if (adapter != null) {
            adapter.setFilteredList(filteredList);
        }
    }

    public static String removeAccent(String s) {
        if (s == null) return "";
        String temp = s.trim().toLowerCase();
        temp = temp.replace("đ", "d");
        temp = Normalizer.normalize(temp, Normalizer.Form.NFD);
        Pattern pattern = Pattern.compile("\\p{InCombiningDiacriticalMarks}+");
        return pattern.matcher(temp).replaceAll("");
    }
}