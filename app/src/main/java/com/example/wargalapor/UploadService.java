package com.example.wargalapor;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;

public class UploadService extends Service {

    private static final String CHANNEL_ID   = "warga_lapor_channel";
    private static final String CHANNEL_NAME = "Warga Lapor Notifikasi";
    private static final int    NOTIF_ID     = 1001;

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {

        // Tampilkan notifikasi "Sedang mengupload..."
        tampilkanNotifProses();

        // Tunda 3 detik (simulasi upload)
        new Handler(Looper.getMainLooper()).postDelayed(() -> {

            // Setelah 3 detik → notifikasi "Laporan Diterima"
            tampilkanNotifSelesai();

            // Hentikan service
            stopSelf();

        }, 3000);

        return START_NOT_STICKY;
    }

    // ── Notifikasi saat proses upload ────────────────────
    private void tampilkanNotifProses() {
        buatChannel();

        NotificationCompat.Builder builder = new NotificationCompat.Builder(this, CHANNEL_ID)
                .setSmallIcon(R.drawable.ic_notif)
                .setContentTitle("⏳ Warga Lapor")
                .setContentText("Sedang mengirim laporan...")
                .setPriority(NotificationCompat.PRIORITY_LOW)
                .setOngoing(true)          // tidak bisa digeser
                .setProgress(0, 0, true);  // loading bar

        NotificationManager manager =
                (NotificationManager) getSystemService(NOTIFICATION_SERVICE);
        manager.notify(NOTIF_ID, builder.build());
    }

    // ── Notifikasi setelah upload selesai ────────────────
    private void tampilkanNotifSelesai() {
        buatChannel();

        NotificationCompat.Builder builder = new NotificationCompat.Builder(this, CHANNEL_ID)
                .setSmallIcon(R.drawable.ic_notif)
                .setContentTitle("✅ Laporan Diterima!")
                .setContentText("Terima kasih! Laporan kamu sedang diproses oleh petugas.")
                .setPriority(NotificationCompat.PRIORITY_HIGH)
                .setAutoCancel(true);      // hilang saat diklik

        NotificationManager manager =
                (NotificationManager) getSystemService(NOTIFICATION_SERVICE);
        manager.notify(NOTIF_ID, builder.build());
    }

    // ── Buat Notification Channel (wajib Android 8+) ─────
    private void buatChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel channel = new NotificationChannel(
                    CHANNEL_ID,
                    CHANNEL_NAME,
                    NotificationManager.IMPORTANCE_HIGH
            );
            channel.setDescription("Notifikasi status laporan warga");
            NotificationManager manager =
                    (NotificationManager) getSystemService(NOTIFICATION_SERVICE);
            manager.createNotificationChannel(channel);
        }
    }

    @Nullable
    @Override
    public IBinder onBind(Intent intent) { return null; }
}
