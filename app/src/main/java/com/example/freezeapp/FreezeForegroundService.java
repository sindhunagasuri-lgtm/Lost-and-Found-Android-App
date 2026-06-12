package com.example.freezeapp;

import android.annotation.SuppressLint;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;

import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;

import java.util.ArrayList;

public class FreezeForegroundService extends Service {

    public static final String CHANNEL_ID = "FreezeServiceChannel";
    public static final String ACTION_PROGRESS = "com.example.freezeapp.PROGRESS";
    public static final String EXTRA_PROGRESS = "progress";
    public static final String EXTRA_STATUS = "status";

    public static final String ACTION_START = "START_FREEZE";
    public static final String ACTION_STOP = "STOP_FREEZE";

    private boolean running = false;
    private Thread workThread;

    @Override
    public void onCreate() {
        super.onCreate();
        createNotificationChannel();
    }

    @SuppressLint("ForegroundServiceType")
    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        if (intent == null) return START_NOT_STICKY;

        String action = intent.getAction();

        if (ACTION_START.equals(action) && !running) {
            running = true;
            startForeground(1, buildNotification("Freeze Service Running"));
            ArrayList<String> items = intent.getStringArrayListExtra("items");

            workThread = new Thread(() -> runFreezeTask(items));
            workThread.start();

        } else if (ACTION_STOP.equals(action) && running) {
            stopFreeze();
        }

        return START_STICKY;
    }

    private void runFreezeTask(ArrayList<String> items) {
        try {
            int total = (items != null && !items.isEmpty()) ? items.size() : 5;
            for (int i = 0; i < total && running; i++) {
                String status = (items != null && i < items.size()) ?
                        "Freezing " + items.get(i) :
                        "Freezing item " + (i + 1);

                sendProgress((i + 1) * 100 / total, status);
                Thread.sleep(1000);
            }
            if (running) sendProgress(100, "Freeze Completed!");
        } catch (InterruptedException e) {
            e.printStackTrace();
        } finally {
            stopFreeze();
        }
    }

    private void stopFreeze() {
        running = false;
        if (workThread != null) workThread.interrupt();
        stopForeground(true);
        stopSelf();
    }

    private void sendProgress(int progress, String status) {
        // Update notification
        Notification notification = buildNotification(status + " " + progress + "%");
        NotificationManager manager = (NotificationManager) getSystemService(NOTIFICATION_SERVICE);
        if (manager != null) manager.notify(1, notification);

        // Send broadcast for UI
        Intent broadcast = new Intent(ACTION_PROGRESS);
        broadcast.putExtra(EXTRA_PROGRESS, progress);
        broadcast.putExtra(EXTRA_STATUS, status);
        LocalBroadcastManager.getInstance(this).sendBroadcast(broadcast);
    }

    private Notification buildNotification(String contentText) {
        return new NotificationCompat.Builder(this, CHANNEL_ID)
                .setContentTitle("Freeze Service")
                .setContentText(contentText)
                .setSmallIcon(R.drawable.ic_freeze)
                .setOngoing(true)
                .build();
    }

    private void createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel channel = new NotificationChannel(
                    CHANNEL_ID,
                    "Freeze Service Channel",
                    NotificationManager.IMPORTANCE_LOW
            );
            NotificationManager manager = getSystemService(NotificationManager.class);
            if (manager != null) manager.createNotificationChannel(channel);
        }
    }

    @Nullable
    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }
}
