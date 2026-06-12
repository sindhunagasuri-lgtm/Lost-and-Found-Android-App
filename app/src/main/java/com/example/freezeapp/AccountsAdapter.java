package com.example.freezeapp;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class AccountsAdapter extends RecyclerView.Adapter<AccountsAdapter.AccountViewHolder> {

    private final Context context;
    private List<AccountModel> accountList;

    // Intervals
    private static final long CLICK_INTERVAL = 400;
    private static final long RESET_INTERVAL = 800; // resets click count after delay

    public AccountsAdapter(Context context, List<AccountModel> accountList) {
        this.context = context;
        this.accountList = accountList;
    }

    @NonNull
    @Override
    public AccountViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_account, parent, false);
        return new AccountViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AccountViewHolder holder, int position) {
        if (accountList == null || accountList.isEmpty()) return;

        AccountModel account = accountList.get(position);
        if (account != null) {
            holder.tvId.setText(String.valueOf(account.getId()));
            holder.tvName.setText(account.getName() != null ? account.getName() : "N/A");
            holder.tvAccountNumber.setText(account.getAccountNumber() != null ? account.getAccountNumber() : "N/A");
            holder.tvStatus.setText(account.getStatus() != null ? account.getStatus() : "N/A");

            holder.bind(account, context);
        }
    }

    @Override
    public int getItemCount() {
        return (accountList != null) ? accountList.size() : 0;
    }

    public void updateList(List<AccountModel> newList) {
        this.accountList = newList;
        notifyDataSetChanged();
    }

    static class AccountViewHolder extends RecyclerView.ViewHolder {
        TextView tvId, tvName, tvAccountNumber, tvStatus;
        private long lastClickTime = 0;
        private int clickCount = 0;

        public AccountViewHolder(@NonNull View itemView) {
            super(itemView);
            tvId = itemView.findViewById(R.id.tvAccountId);
            tvName = itemView.findViewById(R.id.tvAccountName);
            tvAccountNumber = itemView.findViewById(R.id.tvAccountNumber);
            tvStatus = itemView.findViewById(R.id.tvAccountStatus);
        }

        public void bind(AccountModel account, Context context) {
            itemView.setOnClickListener(v -> {
                long now = System.currentTimeMillis();

                if (now - lastClickTime < CLICK_INTERVAL) {
                    clickCount++;
                } else {
                    clickCount = 1;
                }

                lastClickTime = now;

                if (clickCount == 2) {
                    // Double click → Freeze
                    Intent freezeIntent = new Intent("com.example.freezeapp.ACTION_FREEZE");
                    freezeIntent.putExtra("account_id", account.getId());
                    freezeIntent.putExtra("account_name", account.getName());
                    freezeIntent.setPackage(context.getPackageName());
                    context.sendBroadcast(freezeIntent);
                    Toast.makeText(context, "Freezing " + account.getName(), Toast.LENGTH_SHORT).show();
                } else if (clickCount == 3) {
                    // Triple click → Unfreeze
                    Intent unfreezeIntent = new Intent("com.example.freezeapp.ACTION_UNFREEZE");
                    unfreezeIntent.putExtra("account_id", account.getId());
                    unfreezeIntent.putExtra("account_name", account.getName());
                    unfreezeIntent.setPackage(context.getPackageName());
                    context.sendBroadcast(unfreezeIntent);
                    Toast.makeText(context, "Unfreezing " + account.getName(), Toast.LENGTH_SHORT).show();
                    clickCount = 0;
                }

                // Reset click count after some time
                itemView.postDelayed(() -> clickCount = 0, RESET_INTERVAL);
            });
        }
    }
}
