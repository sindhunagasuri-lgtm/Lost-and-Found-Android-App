package com.example.freezeapp;

import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import android.content.Intent;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

public class MainActivity extends AppCompatActivity implements FreezeFragment.FreezeListener {

    private String username;

    private static final String AUTHORITY = "com.example.freezeapp.provider";
    private static final Uri ACCOUNTS_URI = Uri.parse("content://" + AUTHORITY + "/accounts");

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        username = getIntent().getStringExtra("username");

        String actionType = getIntent().getStringExtra("action_type");
        if (actionType != null) {
            openProcessingFromGeofence(actionType);
            return;
        }

        // Load home screen normally
        showHomeFragment();

        Button btnHome = findViewById(R.id.btnHome);
        Button btnFreeze = findViewById(R.id.btnFreeze);
        Button btnAccounts = findViewById(R.id.btnAccounts);
        Button btnSettings = findViewById(R.id.btnSettings);

        btnHome.setOnClickListener(v -> showHomeFragment());
        btnFreeze.setOnClickListener(v -> showFreezeFragment());
        btnAccounts.setOnClickListener(v -> showAccountsFragment());
        btnSettings.setOnClickListener(v -> showSettingsFragment());
    }

    private void showHomeFragment() {
        HomeFragment homeFragment = new HomeFragment();
        Bundle bundle = new Bundle();
        bundle.putString("username", username);
        homeFragment.setArguments(bundle);
        showFragment(homeFragment);
    }

    private void showFreezeFragment() {
        FreezeFragment freezeFragment = new FreezeFragment();
        Bundle bundle = new Bundle();
        bundle.putString("username", username);
        freezeFragment.setArguments(bundle);
        showFragment(freezeFragment);
    }

    private void showAccountsFragment() {
        AccountsFragment accountsFragment = new AccountsFragment();
        showFragment(accountsFragment);
    }

    private void showSettingsFragment() {
        SettingsFragment settingsFragment = new SettingsFragment();
        showFragment(settingsFragment);
    }

    private void showFragment(Fragment fragment) {
        FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
        transaction.replace(R.id.fragment_container, fragment);
        transaction.setReorderingAllowed(true);
        transaction.addToBackStack(null);
        transaction.commitAllowingStateLoss();
    }


    private void openProcessingFromGeofence(String actionType) {

        ProcessingFragment processingFragment = new ProcessingFragment();
        Bundle bundle = new Bundle();

        bundle.putString("action_type", actionType);

        if ("freeze".equals(actionType)) {
            bundle.putString("message", "Auto-Freezing account… Geofence Entered");
        } else {
            bundle.putString("message", "Auto-Unfreezing account… Geofence Exited");
        }

        processingFragment.setArguments(bundle);

        FragmentTransaction ft = getSupportFragmentManager().beginTransaction();
        ft.replace(R.id.fragment_container, processingFragment);
        ft.addToBackStack(null);
        ft.commitAllowingStateLoss();
    }

    @Override
    public void onFreezeProgressUpdate(int progress, String status) {
        Toast.makeText(this, "Freeze Status: " + progress + "% - " + status, Toast.LENGTH_SHORT).show();
    }
}
