package com.example.yogaapp.adapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import java.util.List;

import com.example.yogaapp.R;
import com.example.yogaapp.model.YogaPose;
import com.example.yogaapp.DetailActivity;

public class YogaAdapter extends RecyclerView.Adapter<YogaAdapter.ViewHolder> {
    Context context;
    List<YogaPose> list;

    public YogaAdapter(Context context, List<YogaPose> list) {
        this.context = context;
        this.list = list;
    }

    public void setFilteredList(List<YogaPose> filteredList) {
        this.list = filteredList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_yoga, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        YogaPose pose = list.get(position);
        holder.tvName.setText(pose.name);
        Glide.with(context).load(pose.imageRes).into(holder.img);

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, DetailActivity.class);
            intent.putExtra("name", pose.name);
            intent.putExtra("desc", pose.description);
            intent.putExtra("video", pose.videoRes);
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() { return list.size(); }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView img;
        TextView tvName;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            img = itemView.findViewById(R.id.itemImg);
            tvName = itemView.findViewById(R.id.itemTitle);
        }
    }
}