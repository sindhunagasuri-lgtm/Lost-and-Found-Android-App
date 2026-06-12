package com.example.freezeapp;

import android.app.Service;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.IBinder;

public class WifiMonitorService extends Service {

    WifiBR wifiBR = new WifiBR();

    @Override
    public void onCreate() {
        super.onCreate();

        IntentFilter filter = new IntentFilter();
        filter.addAction("android.net.wifi.WIFI_STATE_CHANGED");
        filter.addAction("android.net.conn.CONNECTIVITY_CHANGE");

        registerReceiver(wifiBR, filter);
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        unregisterReceiver(wifiBR);
    }

    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }
}
