package com.example.freezeapp;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;

import com.google.android.material.button.MaterialButton;

import java.util.ArrayList;

public class FreezeFragment extends Fragment {

    private TextView tvStatus;
    private ProgressBar progressBar;
    private Handler handler = new Handler(Looper.getMainLooper());

    private ArrayList<String> items;
    private int currentIndex = 0;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_freeze, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        tvStatus = view.findViewById(R.id.tvFreezeStatus);
        progressBar = view.findViewById(R.id.progressBar); // Make sure you have a ProgressBar in XML
        progressBar.setMax(100);
        progressBar.setProgress(0);

        MaterialButton btnStart = view.findViewById(R.id.btnStartFreeze);
        MaterialButton btnStop = view.findViewById(R.id.btnStopFreeze);

        btnStart.setOnClickListener(v -> startFreezing());
        btnStop.setOnClickListener(v -> stopFreezing());
    }

    private void startFreezing() {
        items = new ArrayList<>();
        items.add("ATM Card");
        items.add("SIM Card");
        items.add("Wallet");
        currentIndex = 0;

        tvStatus.setText("Starting freeze process...");
        progressBar.setProgress(0);

        handler.postDelayed(freezeRunnable, 1000);
    }

    private void stopFreezing() {
        handler.removeCallbacks(freezeRunnable);
        tvStatus.setText("Freeze process stopped!");
        progressBar.setProgress(0);
    }

    private final Runnable freezeRunnable = new Runnable() {
        @Override
        public void run() {
            if (currentIndex < items.size()) {
                String item = items.get(currentIndex);
                int progress = (currentIndex + 1) * 100 / items.size();

                tvStatus.setText("Freezing " + item + "...");
                progressBar.setProgress(progress);

                currentIndex++;
                handler.postDelayed(this, 1000);
            } else {
                tvStatus.setText("All items frozen successfully!");
                progressBar.setProgress(100);

                // Navigate to ProcessingFragment after 0.5s
                handler.postDelayed(() -> {
                    ProcessingFragment processingFragment = new ProcessingFragment();
                    getParentFragmentManager().beginTransaction()
                            .replace(R.id.fragment_container, processingFragment)
                            .addToBackStack(null)
                            .commit();
                }, 500);
            }
        }
    };

    public interface FreezeListener {
        // This will be called from FreezeFragment if needed
        void onFreezeProgressUpdate(int progress, String status);
    }
}
