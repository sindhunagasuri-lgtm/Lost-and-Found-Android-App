package com.example.freezeapp;

import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class AccountsFragment extends Fragment {

    private EditText etName, etAccountNumber, etId;
    private Button btnAdd, btnUpdate, btnDelete, btnView;
    private RecyclerView recyclerView;
    private AccountsAdapter adapter;
    private List<AccountModel> accountList = new ArrayList<>();

    private static final Uri ACCOUNTS_URI =
            Uri.parse("content://com.example.freezeapp.accountsprovider/accounts");

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_account, container, false);

        etId = view.findViewById(R.id.etAccountId);
        etName = view.findViewById(R.id.etAccountName);
        etAccountNumber = view.findViewById(R.id.etAccountNumber);

        btnAdd = view.findViewById(R.id.btnAddAccount);
        btnUpdate = view.findViewById(R.id.btnUpdateAccount);
        btnDelete = view.findViewById(R.id.btnDeleteAccount);
        btnView = view.findViewById(R.id.btnViewAccounts);

        recyclerView = view.findViewById(R.id.recyclerAccounts);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new AccountsAdapter(getContext(), accountList);
        recyclerView.setAdapter(adapter);

        btnAdd.setOnClickListener(v -> addAccount());
        btnUpdate.setOnClickListener(v -> updateAccount());
        btnDelete.setOnClickListener(v -> deleteAccount());
        btnView.setOnClickListener(v -> viewAccounts()); // 👈 this is where the query goes

        return view;
    }

    private void addAccount() {
        ContentValues values = new ContentValues();
        values.put("name", etName.getText().toString());
        values.put("account_number", etAccountNumber.getText().toString());
        values.put("status", "Active");

        Uri uri = requireContext().getContentResolver().insert(ACCOUNTS_URI, values);
        if (uri != null) {
            Toast.makeText(getContext(), "Account Added", Toast.LENGTH_SHORT).show();
        }
    }

    private void updateAccount() {
        String id = etId.getText().toString();
        if (id.isEmpty()) {
            Toast.makeText(getContext(), "Enter ID to update", Toast.LENGTH_SHORT).show();
            return;
        }

        ContentValues values = new ContentValues();
        values.put("name", etName.getText().toString());
        values.put("account_number", etAccountNumber.getText().toString());
        values.put("status", "Active");

        int count = requireContext().getContentResolver().update(
                ACCOUNTS_URI,
                values,
                "account_id=?",
                new String[]{id});

        Toast.makeText(getContext(), count > 0 ? "Updated" : "No record found", Toast.LENGTH_SHORT).show();
    }

    private void deleteAccount() {
        String id = etId.getText().toString();
        if (id.isEmpty()) {
            Toast.makeText(getContext(), "Enter ID to delete", Toast.LENGTH_SHORT).show();
            return;
        }

        int count = requireContext().getContentResolver().delete(
                ACCOUNTS_URI,
                "account_id=?",
                new String[]{id});

        Toast.makeText(getContext(), count > 0 ? "Deleted" : "Not Found", Toast.LENGTH_SHORT).show();
    }

    // ✅ View Button — uses the query
    private void viewAccounts() {
        accountList.clear();
        Cursor cursor = requireContext().getContentResolver().query(
                ACCOUNTS_URI, null, null, null, null);

        if (cursor != null) {
            while (cursor.moveToNext()) {
                int id = cursor.getInt(cursor.getColumnIndexOrThrow("account_id"));
                String name = cursor.getString(cursor.getColumnIndexOrThrow("name"));
                String accountNum = cursor.getString(cursor.getColumnIndexOrThrow("account_number"));
                String status = cursor.getString(cursor.getColumnIndexOrThrow("status"));

                accountList.add(new AccountModel(id, name, accountNum, status));
            }
            cursor.close();
        }

        adapter.notifyDataSetChanged();
        Toast.makeText(getContext(), "Loaded " + accountList.size() + " accounts", Toast.LENGTH_SHORT).show();
    }
}
