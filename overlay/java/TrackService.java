package pk.millpro.mobile;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Looper;
import android.os.PowerManager;

/** Keeps the phone's position coming while a driver's trip is running, even with the screen off.
 *  It only reads the position and hands it to the app (TrackBridgePlugin); the app encrypts and sends it. */
public class TrackService extends Service {
    private static final String CH = "millpro_trip";
    private LocationManager lm;
    private PowerManager.WakeLock wl;
    private final LocationListener ll = new LocationListener() {
        @Override public void onLocationChanged(Location l) { TrackBridgePlugin.emit(l); }
        @Override public void onStatusChanged(String p, int s, Bundle e) { }
        @Override public void onProviderEnabled(String p) { }
        @Override public void onProviderDisabled(String p) { }
    };

    @Override public IBinder onBind(Intent i) { return null; }

    @Override public int onStartCommand(Intent intent, int flags, int startId) {
        try {
            NotificationManager nm = (NotificationManager) getSystemService(Context.NOTIFICATION_SERVICE);
            if (Build.VERSION.SDK_INT >= 26 && nm != null) {
                nm.createNotificationChannel(new NotificationChannel(CH, "Trip", NotificationManager.IMPORTANCE_LOW));
            }
            String text = intent != null && intent.getStringExtra("text") != null ? intent.getStringExtra("text") : "Trip is running";
            Notification.Builder b = Build.VERSION.SDK_INT >= 26 ? new Notification.Builder(this, CH) : new Notification.Builder(this);
            b.setContentTitle("MillPro").setContentText(text).setSmallIcon(android.R.drawable.ic_menu_mylocation).setOngoing(true);
            Intent open = getPackageManager().getLaunchIntentForPackage(getPackageName());
            if (open != null) {
                int fl = Build.VERSION.SDK_INT >= 23 ? PendingIntent.FLAG_IMMUTABLE : 0;
                b.setContentIntent(PendingIntent.getActivity(this, 0, open, fl));
            }
            Notification n = b.build();
            if (Build.VERSION.SDK_INT >= 29) startForeground(7001, n, 8);      // 8 = FOREGROUND_SERVICE_TYPE_LOCATION
            else startForeground(7001, n);
        } catch (Throwable e) { }
        try {
            if (wl == null) {
                PowerManager pm = (PowerManager) getSystemService(Context.POWER_SERVICE);
                if (pm != null) { wl = pm.newWakeLock(PowerManager.PARTIAL_WAKE_LOCK, "millpro:trip"); wl.acquire(12L * 60 * 60 * 1000); }
            }
        } catch (Throwable e) { }
        try {
            if (lm == null) {
                lm = (LocationManager) getSystemService(Context.LOCATION_SERVICE);
                Looper lp = Looper.getMainLooper();
                if (lm.isProviderEnabled(LocationManager.GPS_PROVIDER)) lm.requestLocationUpdates(LocationManager.GPS_PROVIDER, 10000L, 5f, ll, lp);
                if (lm.isProviderEnabled(LocationManager.NETWORK_PROVIDER)) lm.requestLocationUpdates(LocationManager.NETWORK_PROVIDER, 15000L, 20f, ll, lp);
            }
        } catch (Throwable e) { }
        return START_STICKY;
    }

    @Override public void onDestroy() {
        try { if (lm != null) lm.removeUpdates(ll); } catch (Throwable e) { }
        try { if (wl != null && wl.isHeld()) wl.release(); } catch (Throwable e) { }
        lm = null; wl = null;
        super.onDestroy();
    }
}
