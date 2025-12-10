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
import com.example.yogaapp.DetailActivity;
import com.example.yogaapp.model.ScheduleItem;

public class ScheduleAdapter extends RecyclerView.Adapter<ScheduleAdapter.ViewHolder> {
    Context context;
    List<ScheduleItem> list;
    boolean isHistoryMode;
    OnItemClickListener listener;

    public interface OnItemClickListener {
        void onComplete(int id);
        void onDelete(int id);
    }

    public ScheduleAdapter(Context context, List<ScheduleItem> list, boolean isHistoryMode, OnItemClickListener listener) {
        this.context = context;
        this.list = list;
        this.isHistoryMode = isHistoryMode;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_schedule, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        ScheduleItem item = list.get(position);
        holder.tvName.setText(item.poseName);
        holder.tvTime.setText(item.time);
        Glide.with(context).load(item.imageRes).into(holder.img);

        if (isHistoryMode) {
            holder.btnDone.setVisibility(View.GONE);
        } else {
            holder.btnDone.setVisibility(View.VISIBLE);
        }

        holder.btnDone.setOnClickListener(v -> listener.onComplete(item.id));
        holder.btnDelete.setOnClickListener(v -> listener.onDelete(item.id));

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, DetailActivity.class);
            intent.putExtra("name", item.poseName);
            intent.putExtra("video", item.videoRes);
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() { return list.size(); }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView img, btnDone, btnDelete;
        TextView tvName, tvTime;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            img = itemView.findViewById(R.id.imgSchedule);
            tvName = itemView.findViewById(R.id.tvScheduleName);
            tvTime = itemView.findViewById(R.id.tvScheduleTime);
            btnDone = itemView.findViewById(R.id.btnDone);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }
    }
}