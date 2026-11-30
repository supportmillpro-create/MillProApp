package pk.millpro.mobile;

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

    @Override
    public void onReceive(Context c, Intent i) {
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
