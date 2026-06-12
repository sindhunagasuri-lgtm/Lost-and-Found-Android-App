package com.example.freezeapp;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.widget.Toast;

import com.google.android.gms.location.Geofence;
import com.google.android.gms.location.GeofencingEvent;

public class GeofenceBroadcastReceiver extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {

        GeofencingEvent event = GeofencingEvent.fromIntent(intent);

        if (event.hasError()) {
            return;
        }

        int transition = event.getGeofenceTransition();

        if (transition == Geofence.GEOFENCE_TRANSITION_ENTER) {
            Toast.makeText(context, "Entered Freeze Zone", Toast.LENGTH_SHORT).show();

            // Start Freeze Processing
            launchProcessing(context, "freeze");

        } else if (transition == Geofence.GEOFENCE_TRANSITION_EXIT) {
            Toast.makeText(context, "Exited Freeze Zone", Toast.LENGTH_SHORT).show();

            // Start UnFreeze Processing
            launchProcessing(context, "unfreeze");
        }
    }

    private void launchProcessing(Context context, String actionType) {

        Intent i = new Intent(context, MainActivity.class);
        i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);

        i.putExtra("action_type", actionType);
        context.startActivity(i);
    }
}
