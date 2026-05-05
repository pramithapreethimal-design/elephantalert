package com.mygroup.elephantalert.utils;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;

import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;

import com.mygroup.elephantalert.R;

public class AlertManager {

    private static final String CHANNEL_ID = "elephant_zone_alerts";

    public static void showZoneAlert(Context context, String zoneName) {

        createNotificationChannel(context);

        NotificationCompat.Builder builder = new NotificationCompat.Builder(context, CHANNEL_ID)
                .setSmallIcon(android.R.drawable.ic_dialog_alert)
                .setContentTitle("⚠️ Danger Zone")
                .setContentText("Entering: " + zoneName + ". Slow down & stay alert.")
                .setPriority(NotificationCompat.PRIORITY_HIGH)
                .setCategory(NotificationCompat.CATEGORY_ALARM) // ✅ FIXED
                .setVibrate(new long[]{0, 500, 250, 500})
                .setAutoCancel(true) // ✅ disappears when tapped
                .setVisibility(NotificationCompat.VISIBILITY_PUBLIC); // ✅ shows on lock screen

        NotificationManagerCompat.from(context).notify(1, builder.build());

        // 🔔 Trigger vibration manually
        Vibrator v = (Vibrator) context.getSystemService(Context.VIBRATOR_SERVICE);

        if (v != null && v.hasVibrator()) {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                v.vibrate(
                        VibrationEffect.createOneShot(
                                1000,
                                VibrationEffect.DEFAULT_AMPLITUDE
                        )
                );
            } else {
                v.vibrate(1000);
            }
        }
    }

    private static void createNotificationChannel(Context context) {

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {

            NotificationChannel channel = new NotificationChannel(
                    CHANNEL_ID,
                    "Elephant Zone Alerts",
                    NotificationManager.IMPORTANCE_HIGH
            );

            channel.setDescription("Alert when entering elephant danger zones");

            NotificationManager manager =
                    context.getSystemService(NotificationManager.class);

            if (manager != null) {
                manager.createNotificationChannel(channel);
            }
        }
    }
}