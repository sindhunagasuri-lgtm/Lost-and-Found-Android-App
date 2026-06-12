package com.example.freezeapp;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/**
 * HistoryFragment shows a list of previous freeze operations (demo data).
 */
public class HistoryFragment extends Fragment {

    private RecyclerView recycler;
    private TextView tvEmpty;

    public HistoryFragment() { }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_history, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        recycler = view.findViewById(R.id.historyRecycler);
        tvEmpty = view.findViewById(R.id.tv_history_empty);

        recycler.setLayoutManager(new LinearLayoutManager(getContext()));

        List<HistoryAdapter.HistoryItem> demo = generateDemo();
        if (demo.isEmpty()) {
            tvEmpty.setVisibility(View.VISIBLE);
            recycler.setVisibility(View.GONE);
        } else {
            tvEmpty.setVisibility(View.GONE);
            recycler.setVisibility(View.VISIBLE);
            HistoryAdapter adapter = new HistoryAdapter(demo, (item,pos) -> {
                // click handler (no-op for now)
            });
            recycler.setAdapter(adapter);
        }
    }

    private List<HistoryAdapter.HistoryItem> generateDemo() {
        List<HistoryAdapter.HistoryItem> list = new ArrayList<>();
        SimpleDateFormat df = new SimpleDateFormat("dd MMM yyyy, HH:mm", Locale.getDefault());
        for (int i = 0; i < 6; i++) {
            String date = df.format(new Date(System.currentTimeMillis() - i * 3600_000L));
            String title = "Freeze on " + date;
            String sub = "Items: Card (XXXX-1234), SIM (+91 9xxxxxxx)";
            String status = (i % 3 == 0) ? "SUCCESS" : (i % 3 == 1 ? "PARTIAL" : "FAILED");
            list.add(new HistoryAdapter.HistoryItem(title, sub, status));
        }
        return list;
    }
}
