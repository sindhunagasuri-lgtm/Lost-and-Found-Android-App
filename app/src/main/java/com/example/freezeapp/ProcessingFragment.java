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

public class ProcessingFragment extends Fragment {

    private ProgressBar progressBar;
    private TextView tvStatus;
    private Handler handler = new Handler(Looper.getMainLooper());
    private int progress = 0;

    private String actionType = "freeze"; // default
    private String accountMessage = "Processing your account...";

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_processing, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        progressBar = view.findViewById(R.id.progressBar);
        tvStatus = view.findViewById(R.id.tvStatus);

        // Get arguments (freeze/unfreeze info)
        if (getArguments() != null) {
            actionType = getArguments().getString("action_type", "freeze");
            accountMessage = getArguments().getString("message", "Processing your account...");
        }

        progressBar.setMax(100);
        progressBar.setProgress(0);
        tvStatus.setText(accountMessage);

        handler.postDelayed(progressRunnable, 300);
    }

    private final Runnable progressRunnable = new Runnable() {
        @Override
        public void run() {
            if (progress < 100) {
                progress += 5;
                progressBar.setProgress(progress);
                tvStatus.setText(accountMessage + " " + progress + "%");
                handler.postDelayed(this, 300);
            } else {
                // Completed
                String successMsg = actionType.equals("freeze") ?
                        "Account has been frozen successfully!" :
                        "Account has been unfrozen successfully!";

                tvStatus.setText("Completed!");

                handler.postDelayed(() -> {
                    ResultFragment resultFragment = new ResultFragment();
                    Bundle bundle = new Bundle();
                    bundle.putString("status_message", successMsg);
                    resultFragment.setArguments(bundle);

                    getParentFragmentManager().beginTransaction()
                            .replace(R.id.fragment_container, resultFragment)
                            .addToBackStack(null)
                            .commit();
                }, 500);
            }
        }
    };
}