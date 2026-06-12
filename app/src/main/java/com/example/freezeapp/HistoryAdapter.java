package com.example.freezeapp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class HistoryAdapter extends RecyclerView.Adapter<HistoryAdapter.VH> {

    public static class HistoryItem {
        public final String title;
        public final String subtitle;
        public final String status;
        public HistoryItem(String t, String s, String st) { title = t; subtitle = s; status = st; }
    }

    public interface OnClick { void onClick(HistoryItem item, int position); }

    private final List<HistoryItem> items;
    private final OnClick listener;

    public HistoryAdapter(List<HistoryItem> items, OnClick listener) {
        this.items = items;
        this.listener = listener;
    }

    @NonNull @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_history, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH holder, int position) {
        HistoryItem it = items.get(position);
        holder.title.setText(it.title);
        holder.sub.setText(it.subtitle);
        holder.status.setText("Status: " + it.status);
        holder.itemView.setOnClickListener(v -> { if (listener != null) listener.onClick(it, position); });
    }

    @Override public int getItemCount() { return items.size(); }

    static class VH extends RecyclerView.ViewHolder {
        TextView title, sub, status;
        VH(@NonNull View itemView) {
            super(itemView);
            title = itemView.findViewById(R.id.tv_item_title);
            sub = itemView.findViewById(R.id.tv_item_sub);
            status = itemView.findViewById(R.id.tv_item_status);
        }
    }
}
