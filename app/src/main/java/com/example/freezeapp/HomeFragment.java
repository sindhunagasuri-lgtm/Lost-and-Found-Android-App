package com.example.freezeapp;

import android.annotation.SuppressLint;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

public class HomeFragment extends Fragment {

    private String username ;
    public HomeFragment() { }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_home, container, false);
    }

    @SuppressLint("SetTextI18n")
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        TextView tvWelcome = view.findViewById(R.id.tv_welcome);
        Button btnFreeze = view.findViewById(R.id.btn_go_freeze);
        Button btnProgress = view.findViewById(R.id.btn_go_progress);
        Button btnManage = view.findViewById(R.id.btn_manage_accounts);


        Bundle args = getArguments();
        if (args != null) {
            String username = args.getString("username");
            if (username != null && !username.isEmpty()) {
                tvWelcome.setText("Welcome " + username + "!");
            }
        }

        if (getActivity() != null && getActivity().getIntent() != null) {
            username = getActivity().getIntent().getStringExtra("username");
        }
        if (username != null && !username.isEmpty()) {
            tvWelcome.setText("Welcome, " + username + "!");
        } else {
            tvWelcome.setText("Welcome!");
        }

        // Button navigation
        btnFreeze.setOnClickListener(v -> getParentFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, new FreezeFragment())
                .addToBackStack(null)
                .commit());

        btnProgress.setOnClickListener(v -> getParentFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, new ProcessingFragment())
                .addToBackStack(null)
                .commit());

        btnManage.setOnClickListener(v -> getParentFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, new AccountsFragment())
                .addToBackStack(null)
                .commit());
    }
}
