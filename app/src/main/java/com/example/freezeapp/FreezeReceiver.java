package com.example.freezeapp;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.widget.Toast;
import android.content.ContentValues;
import android.net.Uri;

public class FreezeReceiver extends BroadcastReceiver {

    private static final String AUTHORITY_URI = "content://com.example.freezeapp.accountsprovider/accounts";

    @Override
    public void onReceive(Context context, Intent intent) {
        String action = intent.getAction();
        int accountId = intent.getIntExtra("account_id", -1);

        if (accountId == -1) {
            Toast.makeText(context, "Invalid account ID!", Toast.LENGTH_SHORT).show();
            return;
        }

        ContentValues values = new ContentValues();
        Uri uri = Uri.parse(AUTHORITY_URI);
        String selection = "account_id=?";
        String[] selectionArgs = new String[]{String.valueOf(accountId)};

        if ("com.example.freezeapp.ACTION_FREEZE".equals(action)) {
            // Freeze account
            values.put("status", "Freezed");
            context.getContentResolver().update(uri, values, selection, selectionArgs);
            Toast.makeText(context, "Account " + accountId + " has been frozen ❄️", Toast.LENGTH_SHORT).show();

        } else if ("com.example.freezeapp.ACTION_UNFREEZE".equals(action)) {
            // Unfreeze account
            values.put("status", "Active");
            context.getContentResolver().update(uri, values, selection, selectionArgs);
            Toast.makeText(context, "Account " + accountId + " has been unfrozen 🔓", Toast.LENGTH_SHORT).show();
        }
    }
}
