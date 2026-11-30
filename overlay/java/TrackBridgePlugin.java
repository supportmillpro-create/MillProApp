package pk.millpro.mobile;

import android.content.Context;
import android.content.Intent;
import android.location.Location;
import androidx.core.content.ContextCompat;
import com.getcapacitor.JSObject;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.CapacitorPlugin;

/** Driver trips: start / stop the position service and hand every position to the web page ("loc" event). */
@CapacitorPlugin(name = "TrackBridge")
public class TrackBridgePlugin extends Plugin {
    private static TrackBridgePlugin inst;
    private static boolean running = false;

    @Override public void load() { inst = this; }

    @PluginMethod
    public void start(PluginCall call) {
        JSObject r = new JSObject();
        try {
            Context c = getContext();
            Intent i = new Intent(c, TrackService.class);
            i.putExtra("text", call.getString("text", "Trip is running"));
            ContextCompat.startForegroundService(c, i);
            running = true;
            r.put("ok", true);
        } catch (Throwable e) {
            r.put("ok", false);
            r.put("error", String.valueOf(e.getMessage()));
        }
        call.resolve(r);
    }

    @PluginMethod
    public void stop(PluginCall call) {
        JSObject r = new JSObject();
        try {
            Context c = getContext();
            c.stopService(new Intent(c, TrackService.class));
            running = false;
            r.put("ok", true);
        } catch (Throwable e) {
            r.put("ok", false);
        }
        call.resolve(r);
    }

    @PluginMethod
    public void state(PluginCall call) {
        JSObject r = new JSObject();
        r.put("running", running);
        call.resolve(r);
    }

    static void emit(Location l) {
        if (inst == null || l == null) return;
        try {
            JSObject o = new JSObject();
            o.put("lat", l.getLatitude());
            o.put("lng", l.getLongitude());
            o.put("acc", l.hasAccuracy() ? (double) l.getAccuracy() : 0.0);
            o.put("speed", l.hasSpeed() ? (double) l.getSpeed() : 0.0);
            o.put("time", l.getTime());
            inst.notifyListeners("loc", o);
        } catch (Throwable e) { }
    }
}
