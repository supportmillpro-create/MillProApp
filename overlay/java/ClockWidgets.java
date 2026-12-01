package pk.millpro.mobile;

import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.ComponentName;
import android.content.Context;
import android.content.SharedPreferences;
import android.widget.RemoteViews;
import androidx.core.content.ContextCompat;

/** Two clock widgets: a round clock with moving hands (2x2) and a digital clock with the day's sale (4x2). */
public final class ClockWidgets {
    private ClockWidgets() {}

    public static class Analog extends AppWidgetProvider {
        @Override
        public void onUpdate(Context c, AppWidgetManager m, int[] ids) {
            for (int id : ids) m.updateAppWidget(id, build(c));
        }
        static RemoteViews build(Context c) {
            SharedPreferences p = WUtil.prefs(c);
            RemoteViews v = new RemoteViews(c.getPackageName(), R.layout.widget_clock_analog);
            v.setTextViewText(R.id.w_sale, p.getString("sale", "Open the app"));
            boolean up = !"0".equals(p.getString("up", "1"));
            v.setTextViewText(R.id.w_delta, p.getString("delta", ""));
            v.setInt(R.id.w_delta, "setBackgroundResource", up ? R.drawable.pill_green : R.drawable.pill_red);
            v.setTextColor(R.id.w_delta, ContextCompat.getColor(c, up ? R.color.w_green : R.color.w_red));
            v.setImageViewBitmap(R.id.w_chart, WUtil.bars(c, p.getString("bars", ""), 420, 200));
            v.setOnClickPendingIntent(R.id.w_root, WUtil.open(c, 90));
            return v;
        }
    }

    public static class Digital extends AppWidgetProvider {
        @Override
        public void onUpdate(Context c, AppWidgetManager m, int[] ids) {
            for (int id : ids) m.updateAppWidget(id, build(c));
        }
        static RemoteViews build(Context c) {
            SharedPreferences p = WUtil.prefs(c);
            RemoteViews v = new RemoteViews(c.getPackageName(), R.layout.widget_clock_digital);
            v.setTextViewText(R.id.w_recv, p.getString("recv", "-"));
            v.setTextViewText(R.id.w_pay, p.getString("pay", "-"));
            v.setTextViewText(R.id.w_cash, p.getString("cash", "-"));
            v.setTextViewText(R.id.w_stock, "Wheat " + p.getString("stock", "-"));
            v.setOnClickPendingIntent(R.id.w_root, WUtil.open(c, 91));
            return v;
        }
    }

    static void refreshAll(Context c) {
        AppWidgetManager m = AppWidgetManager.getInstance(c);
        for (int id : m.getAppWidgetIds(new ComponentName(c, Digital.class))) m.updateAppWidget(id, Digital.build(c));
        for (int id : m.getAppWidgetIds(new ComponentName(c, Analog.class))) m.updateAppWidget(id, Analog.build(c));
    }
}
