package pk.millpro.mobile;

import android.content.Context;
import android.content.SharedPreferences;
import com.getcapacitor.JSObject;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.CapacitorPlugin;

/** Lets the web app hand its latest figures to the home-screen widgets. */
@CapacitorPlugin(name = "WidgetBridge")
public class WidgetBridgePlugin extends Plugin {
    static final String PREFS = "millpro_widget";
    static final String[] KEYS = {"sale","delta","up","bars","recv","pay","cash","stock","updated","r1","r2","r3","r1w","r2w","r3w","rcount","wj"};

    @PluginMethod
    public void update(PluginCall call) {
        Context c = getContext();
        SharedPreferences.Editor ed = c.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit();
        for (String k : KEYS) ed.putString(k, call.getString(k, ""));
        ed.apply();
        SummaryWidget.refreshAll(c);
        RemindersWidget.refreshAll(c);
        MoneyWidget.refreshAll(c);
        TodayWidget.refreshAll(c);
        GenWidget.refreshAll(c);
        ClockWidgets.refreshAll(c);
        call.resolve(new JSObject());
    }
}
