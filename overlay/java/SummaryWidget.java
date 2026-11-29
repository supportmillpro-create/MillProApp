package pk.millpro.mobile;

import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.ComponentName;
import android.content.Context;
import android.content.SharedPreferences;
import android.widget.RemoteViews;
import androidx.core.content.ContextCompat;

/** Home-screen widget (4x2): today's sale, change since yesterday and a 7-day chart. */
public class SummaryWidget extends AppWidgetProvider {
    @Override
    public void onUpdate(Context c, AppWidgetManager m, int[] ids) {
        for (int id : ids) m.updateAppWidget(id, build(c, R.layout.widget_summary, 0));
    }

    static RemoteViews build(Context c, int layout, int code) {
        SharedPreferences p = WUtil.prefs(c);
        RemoteViews v = new RemoteViews(c.getPackageName(), layout);
        v.setTextViewText(R.id.w_sale, p.getString("sale", "Open the app"));
        boolean up = !"0".equals(p.getString("up", "1"));
        v.setTextViewText(R.id.w_delta, p.getString("delta", ""));
        v.setInt(R.id.w_delta, "setBackgroundResource", up ? R.drawable.pill_green : R.drawable.pill_red);
        v.setTextColor(R.id.w_delta, ContextCompat.getColor(c, up ? R.color.w_green : R.color.w_red));
        if (layout == R.layout.widget_summary) v.setTextViewText(R.id.w_updated, p.getString("updated", ""));
        v.setImageViewBitmap(R.id.w_chart, WUtil.bars(c, p.getString("bars", ""), 420, 220));
        v.setOnClickPendingIntent(R.id.w_root, WUtil.open(c, code));
        return v;
    }

    static void refreshAll(Context c) {
        AppWidgetManager m = AppWidgetManager.getInstance(c);
        for (int id : m.getAppWidgetIds(new ComponentName(c, SummaryWidget.class)))
            m.updateAppWidget(id, build(c, R.layout.widget_summary, 0));
    }
}
