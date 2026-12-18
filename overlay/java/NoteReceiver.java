package pk.millpro.mobile;

import android.app.AlarmManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import java.io.File;
import org.json.JSONObject;

/** Shows the daily summary notification (big picture, Open and Dismiss buttons). */
public class NoteReceiver extends BroadcastReceiver {
    static final String SHOW = "pk.millpro.mobile.NOTE_SHOW";
    static final String DISMISS = "pk.millpro.mobile.NOTE_DISMISS";
    static final String CH = "mp_summary_v1";

    static Intent show(Context c, int id) {
        Intent i = new Intent(c, NoteReceiver.class);
        i.setAction(SHOW);
        i.putExtra("id", id);
        return i;
    }

    static final String REM_SHOW = "pk.millpro.mobile.REM_SHOW";
    static final String REM_DONE = "pk.millpro.mobile.REM_DONE";
    static final String REM_SNOOZE = "pk.millpro.mobile.REM_SNOOZE";
    static final String REM_CH = "mp_reminders_v3";
    static final String PREF = "millpro_rem";

    static Intent remIntent(Context c, String action, int id) {
        Intent i = new Intent(c, NoteReceiver.class);
        i.setAction(action);
        i.putExtra("id", id);
        return i;
    }

    static PendingIntent remPi(Context c, String action, int id) {
        return PendingIntent.getBroadcast(c, (action.equals(REM_SHOW) ? 10000000 : action.equals(REM_DONE) ? 20000000 : 30000000) + id,
                remIntent(c, action, id), PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
    }

    /** Sets the alarm of one reminder (the data is already saved in the preferences). */
    static void remAlarm(Context c, int id, long at) {
        AlarmManager am = (AlarmManager) c.getSystemService(Context.ALARM_SERVICE);
        PendingIntent pi = remPi(c, REM_SHOW, id);
        boolean exact = Build.VERSION.SDK_INT < 31 || am.canScheduleExactAlarms();
        if (exact) am.setExactAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, at, pi);
        else am.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, at, pi);
    }

    /** The reminder notification: Mark as done and Snooze work on their own, the app is NOT opened. */
    static void remPost(Context c, int id) {
        try {
            String raw = c.getSharedPreferences(PREF, Context.MODE_PRIVATE).getString("r" + id, "");
            if (raw.length() == 0) return;
            JSONObject o = new JSONObject(raw);
            NotificationManager nm = (NotificationManager) c.getSystemService(Context.NOTIFICATION_SERVICE);
            if (Build.VERSION.SDK_INT >= 26 && nm.getNotificationChannel(REM_CH) == null) {
                NotificationChannel ch = new NotificationChannel(REM_CH, "Reminders", NotificationManager.IMPORTANCE_HIGH);
                ch.setDescription("Your MillPro reminders");
                ch.enableLights(true);
                ch.setLightColor(0xFF0B8A4A);
                ch.enableVibration(true);
                ch.setSound(Uri.parse("android.resource://" + c.getPackageName() + "/raw/mp_remind"),
                        new AudioAttributes.Builder().setUsage(AudioAttributes.USAGE_NOTIFICATION).build());
                nm.createNotificationChannel(ch);
            }
            Intent open = new Intent(c, MainActivity.class);
            open.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP);
            open.putExtra("go", o.optString("go", "rem"));
            PendingIntent pOpen = PendingIntent.getActivity(c, 9000000 + id, open, PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
            NotificationCompat.Builder b = new NotificationCompat.Builder(c, REM_CH)
                    .setSmallIcon(R.drawable.ic_stat_millpro)
                    .setColor(0xFF0B8A4A)
                    .setContentTitle(o.optString("title", "MillPro reminder"))
                    .setContentText(o.optString("body", ""))
                    .setStyle(new NotificationCompat.BigTextStyle().bigText(o.optString("big", o.optString("body", ""))))
                    .setContentIntent(pOpen)
                    .setAutoCancel(true)
                    .setPriority(NotificationCompat.PRIORITY_HIGH)
                    .addAction(0, "Mark as done", remPi(c, REM_DONE, id))
                    .addAction(0, "Snooze 10 min", remPi(c, REM_SNOOZE, id))
                    .addAction(0, "Open", pOpen);
            if (NotificationManagerCompat.from(c).areNotificationsEnabled()) NotificationManagerCompat.from(c).notify(id, b.build());
        } catch (Exception e) {
            /* nothing to show */
        }
    }

    static void remDone(Context c, int id) {
        try {
            NotificationManagerCompat.from(c).cancel(id);
            ((AlarmManager) c.getSystemService(Context.ALARM_SERVICE)).cancel(remPi(c, REM_SHOW, id));
            android.content.SharedPreferences sp = c.getSharedPreferences(PREF, Context.MODE_PRIVATE);
            String raw = sp.getString("r" + id, "");
            long rid = id;
            if (raw.length() > 0) rid = new JSONObject(raw).optLong("rid", id);
            org.json.JSONArray d = new org.json.JSONArray(sp.getString("done", "[]"));
            d.put(rid);
            sp.edit().putString("done", d.toString()).remove("r" + id).apply();
        } catch (Exception e) {
            /* ignore */
        }
    }

    static void remSnooze(Context c, int id) {
        try {
            NotificationManagerCompat.from(c).cancel(id);
            remAlarm(c, id, System.currentTimeMillis() + 10 * 60000L);
        } catch (Exception e) {
            /* ignore */
        }
    }

    /** After a restart of the phone every saved reminder that is still in the future is set again. */
    static void remBoot(Context c) {
        try {
            android.content.SharedPreferences sp = c.getSharedPreferences(PREF, Context.MODE_PRIVATE);
            org.json.JSONArray ids = new org.json.JSONArray(sp.getString("ids", "[]"));
            for (int k = 0; k < ids.length(); k++) {
                int id = ids.getInt(k);
                String raw = sp.getString("r" + id, "");
                if (raw.length() == 0) continue;
                long at = new JSONObject(raw).optLong("at", 0);
                if (at > System.currentTimeMillis()) remAlarm(c, id, at);
            }
        } catch (Exception e) {
            /* ignore */
        }
    }

    @Override
    public void onReceive(Context c, Intent i) {
        String act = i.getAction() == null ? "" : i.getAction();
        int rid0 = i.getIntExtra("id", 1);
        if (REM_SHOW.equals(act)) { remPost(c, rid0); return; }
        if (REM_DONE.equals(act)) { remDone(c, rid0); return; }
        if (REM_SNOOZE.equals(act)) { remSnooze(c, rid0); return; }
        if (Intent.ACTION_BOOT_COMPLETED.equals(act)) { remBoot(c); return; }
        int id = i.getIntExtra("id", 1);
        if (DISMISS.equals(i.getAction())) {
            NotificationManagerCompat.from(c).cancel(id);
            return;
        }
        post(c, id);
    }

    static void post(Context c, int id) {
        try {
            String raw = c.getSharedPreferences("millpro_notes", Context.MODE_PRIVATE).getString("n" + id, "");
            if (raw.length() == 0) return;
            JSONObject o = new JSONObject(raw);
            NotificationManager nm = (NotificationManager) c.getSystemService(Context.NOTIFICATION_SERVICE);
            if (Build.VERSION.SDK_INT >= 26 && nm.getNotificationChannel(CH) == null) {
                NotificationChannel ch = new NotificationChannel(CH, "Daily summary", NotificationManager.IMPORTANCE_HIGH);
                ch.setDescription("Your day in one picture");
                ch.enableLights(true);
                ch.setLightColor(0xFF2E6BD6);
                ch.setSound(Uri.parse("android.resource://" + c.getPackageName() + "/raw/mp_summary"),
                        new AudioAttributes.Builder().setUsage(AudioAttributes.USAGE_NOTIFICATION).build());
                nm.createNotificationChannel(ch);
            }
            Intent open = new Intent(c, MainActivity.class);
            open.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP);
            open.putExtra("go", o.optString("go", "rep"));
            PendingIntent pOpen = PendingIntent.getActivity(c, 6000 + id, open, PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
            Intent dis = new Intent(c, NoteReceiver.class);
            dis.setAction(DISMISS);
            dis.putExtra("id", id);
            PendingIntent pDis = PendingIntent.getBroadcast(c, 7000 + id, dis, PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
            NotificationCompat.Builder b = new NotificationCompat.Builder(c, CH)
                    .setSmallIcon(R.drawable.ic_stat_millpro)
                    .setColor(0xFF2E6BD6)
                    .setContentTitle(o.optString("title", "MillPro"))
                    .setContentText(o.optString("body", ""))
                    .setContentIntent(pOpen)
                    .setAutoCancel(true)
                    .setPriority(NotificationCompat.PRIORITY_HIGH)
                    .addAction(0, "Open report", pOpen)
                    .addAction(0, "Dismiss", pDis);
            Bitmap bm = null;
            if (o.optBoolean("hasImage", false)) {
                File f = new File(c.getFilesDir(), "note_" + id + ".png");
                if (f.exists()) bm = BitmapFactory.decodeFile(f.getAbsolutePath());
            }
            if (bm != null) {
                b.setLargeIcon(bm);
                b.setStyle(new NotificationCompat.BigPictureStyle().bigPicture(bm).bigLargeIcon((Bitmap) null)
                        .setSummaryText(o.optString("body", "")));
            } else {
                b.setStyle(new NotificationCompat.BigTextStyle().bigText(o.optString("big", o.optString("body", ""))));
            }
            if (NotificationManagerCompat.from(c).areNotificationsEnabled()) NotificationManagerCompat.from(c).notify(id, b.build());
        } catch (Exception e) {
            /* nothing to show */
        }
    }
}
