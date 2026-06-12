package com.example.freezeapp;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.NetworkInfo;
import android.net.ConnectivityManager;
import android.app.NotificationManager;
import android.app.NotificationChannel;
import androidx.core.app.NotificationCompat;

public class WifiReceiver extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {

        ConnectivityManager cm = (ConnectivityManager)
                context.getSystemService(Context.CONNECTIVITY_SERVICE);

        NetworkInfo networkInfo = cm.getNetworkInfo(ConnectivityManager.TYPE_WIFI);

        String message;

        if (networkInfo != null && networkInfo.isConnected()) {
            message = "WiFi is ON & Connected!";
        } else {
            message = "WiFi is OFF or Disconnected!";
        }

        // Create channel
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
            NotificationChannel channel = new NotificationChannel(
                    "wifi_channel",
                    "WiFi Alerts",
                    NotificationManager.IMPORTANCE_HIGH);
            NotificationManager manager = context.getSystemService(NotificationManager.class);
            manager.createNotificationChannel(channel);
        }

        // Show notification
        NotificationCompat.Builder builder =
                new NotificationCompat.Builder(context, "wifi_channel")
                        .setContentTitle("WiFi Status")
                        .setContentText(message)
                        .setSmallIcon(R.drawable.ic_launcher_foreground) // your app icon
                        .setAutoCancel(true);

        NotificationManager nm =
                (NotificationManager) context.getSystemService(Context.NOTIFICATION_SERVICE);
        nm.notify(101, builder.build());
    }
}
