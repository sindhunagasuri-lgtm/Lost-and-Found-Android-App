package com.example.freezeapp;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

public class ResultFragment extends Fragment {

    public ResultFragment() { }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_result, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        TextView resultMessage = view.findViewById(R.id.text_result_message);
        Button btnHome = view.findViewById(R.id.btn_home);
        Button btnHistory = view.findViewById(R.id.btn_view_history);

        // Display the message passed from previous fragment
        Bundle args = getArguments();
        if (args != null && args.containsKey("status_message")) {
            String msg = args.getString("status_message");
            resultMessage.setText(msg);
        } else {
            resultMessage.setText("Your requested items have been frozen successfully!");
        }

        Toast.makeText(requireContext(), "Freeze operation completed", Toast.LENGTH_SHORT).show();

        // Navigate back to HomeFragment
        btnHome.setOnClickListener(v -> {
            if (getActivity() != null) {
                getActivity().getSupportFragmentManager()
                        .beginTransaction()
                        .replace(R.id.fragment_container, new HomeFragment())
                        .commit();
            }
        });

        // Navigate to HistoryFragment
        btnHistory.setOnClickListener(v -> {
            if (getActivity() != null) {
                getActivity().getSupportFragmentManager()
                        .beginTransaction()
                        .replace(R.id.fragment_container, new HistoryFragment())
                        .addToBackStack(null)
                        .commit();
            }
        });
    }
}
