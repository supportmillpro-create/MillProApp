package pk.millpro.mobile;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import com.getcapacitor.JSObject;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.CapacitorPlugin;
import java.io.File;
import java.io.FileOutputStream;
import org.json.JSONObject;

/** Notifications with a big picture (the summary chart). The web app draws the picture and hands it over. */
@CapacitorPlugin(name = "NoteBridge")
public class NoteBridgePlugin extends Plugin {
    static String launchTarget = "";

    @Override
    protected void handleOnNewIntent(Intent intent) {
        super.handleOnNewIntent(intent);
        if (intent != null && intent.getStringExtra("go") != null) launchTarget = intent.getStringExtra("go");
    }

    /** Which screen a notification button asked for ("rep", "acc" ...); empty if none. */
    @PluginMethod
    public void launch(PluginCall call) {
        String g = launchTarget;
        if (g.length() == 0 && getActivity() != null && getActivity().getIntent() != null) {
            String x = getActivity().getIntent().getStringExtra("go");
            if (x != null) g = x;
        }
        launchTarget = "";
        if (getActivity() != null && getActivity().getIntent() != null) getActivity().getIntent().removeExtra("go");
        JSObject r = new JSObject();
        r.put("go", g);
        call.resolve(r);
    }

    private void store(Context c, PluginCall call) throws Exception {
        int id = call.getInt("id", 1);
        JSONObject o = new JSONObject();
        o.put("title", call.getString("title", "MillPro"));
        o.put("body", call.getString("body", ""));
        o.put("big", call.getString("big", ""));
        o.put("go", call.getString("go", "rep"));
        String img = call.getString("image", "");
        if (img != null && img.length() > 0) {
            byte[] b = Base64.decode(img, Base64.DEFAULT);
            FileOutputStream f = new FileOutputStream(new File(c.getFilesDir(), "note_" + id + ".png"));
            f.write(b);
            f.close();
            o.put("hasImage", true);
        }
        c.getSharedPreferences("millpro_notes", Context.MODE_PRIVATE).edit().putString("n" + id, o.toString()).apply();
    }

    @PluginMethod
    public void schedule(PluginCall call) {
        try {
            Context c = getContext();
            store(c, call);
            int id = call.getInt("id", 1);
            long at = call.getLong("at", System.currentTimeMillis() + 5000L);
            AlarmManager am = (AlarmManager) c.getSystemService(Context.ALARM_SERVICE);
            PendingIntent pi = PendingIntent.getBroadcast(c, 5000 + id, NoteReceiver.show(c, id), PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
            boolean exact = android.os.Build.VERSION.SDK_INT < 31 || am.canScheduleExactAlarms();
            if (exact) am.setExactAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, at, pi);
            else am.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, at, pi);
            call.resolve(new JSObject());
        } catch (Exception e) {
            call.reject(String.valueOf(e.getMessage()));
        }
    }

    @PluginMethod
    public void showNow(PluginCall call) {
        try {
            Context c = getContext();
            store(c, call);
            NoteReceiver.post(c, call.getInt("id", 1));
            call.resolve(new JSObject());
        } catch (Exception e) {
            call.reject(String.valueOf(e.getMessage()));
        }
    }

    @PluginMethod
    public void cancel(PluginCall call) {
        Context c = getContext();
        int id = call.getInt("id", 1);
        AlarmManager am = (AlarmManager) c.getSystemService(Context.ALARM_SERVICE);
        am.cancel(PendingIntent.getBroadcast(c, 5000 + id, NoteReceiver.show(c, id), PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE));
        call.resolve(new JSObject());
    }

    /** Reminders: set one alarm. The notification has its own Mark as done / Snooze buttons that work without opening the app. */
    @PluginMethod
    public void remSchedule(PluginCall call) {
        try {
            Context c = getContext();
            int id = call.getInt("id", 1);
            long at = call.getLong("at", System.currentTimeMillis() + 5000L);
            JSONObject o = new JSONObject();
            o.put("title", call.getString("title", "MillPro reminder"));
            o.put("body", call.getString("body", ""));
            o.put("big", call.getString("big", ""));
            o.put("go", call.getString("go", "rem"));
            o.put("rid", call.getLong("rid", (long) id));
            o.put("at", at);
            android.content.SharedPreferences sp = c.getSharedPreferences(NoteReceiver.PREF, Context.MODE_PRIVATE);
            org.json.JSONArray ids = new org.json.JSONArray(sp.getString("ids", "[]"));
            boolean have = false;
            for (int k = 0; k < ids.length(); k++) if (ids.getInt(k) == id) have = true;
            if (!have) ids.put(id);
            sp.edit().putString("r" + id, o.toString()).putString("ids", ids.toString()).apply();
            NoteReceiver.remAlarm(c, id, at);
            call.resolve(new JSObject());
        } catch (Exception e) {
            call.reject(String.valueOf(e.getMessage()));
        }
    }

    /** Reminders: forget every alarm that was set (before the new list is set). */
    @PluginMethod
    public void remClear(PluginCall call) {
        try {
            Context c = getContext();
            android.content.SharedPreferences sp = c.getSharedPreferences(NoteReceiver.PREF, Context.MODE_PRIVATE);
            org.json.JSONArray ids = new org.json.JSONArray(sp.getString("ids", "[]"));
            AlarmManager am = (AlarmManager) c.getSystemService(Context.ALARM_SERVICE);
            android.content.SharedPreferences.Editor ed = sp.edit();
            for (int k = 0; k < ids.length(); k++) {
                int id = ids.getInt(k);
                am.cancel(NoteReceiver.remPi(c, NoteReceiver.REM_SHOW, id));
                ed.remove("r" + id);
            }
            ed.putString("ids", "[]").apply();
            call.resolve(new JSObject());
        } catch (Exception e) {
            call.reject(String.valueOf(e.getMessage()));
        }
    }

    /** Reminders marked as done from the notification while the app was closed (returned once, then cleared). */
    @PluginMethod
    public void remDone(PluginCall call) {
        Context c = getContext();
        android.content.SharedPreferences sp = c.getSharedPreferences(NoteReceiver.PREF, Context.MODE_PRIVATE);
        String d = sp.getString("done", "[]");
        sp.edit().putString("done", "[]").apply();
        JSObject r = new JSObject();
        r.put("done", d);
        call.resolve(r);
    }
}
