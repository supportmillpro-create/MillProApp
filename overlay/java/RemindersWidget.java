package pk.millpro.mobile;

import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.ComponentName;
import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import android.widget.RemoteViews;

/** Home-screen widget (4x3): the next three reminders with their times. */
public class RemindersWidget extends AppWidgetProvider {
    @Override
    public void onUpdate(Context c, AppWidgetManager m, int[] ids) {
        for (int id : ids) m.updateAppWidget(id, build(c));
    }

    static RemoteViews build(Context c) {
        SharedPreferences p = WUtil.prefs(c);
        RemoteViews v = new RemoteViews(c.getPackageName(), R.layout.widget_reminders);
        int[] rows = {R.id.w_row1, R.id.w_row2, R.id.w_row3};
        int[] times = {R.id.w_t1, R.id.w_t2, R.id.w_t3};
        int[] texts = {R.id.w_r1, R.id.w_r2, R.id.w_r3};
        boolean any = false;
        for (int i = 0; i < 3; i++) {
            String t = p.getString("r" + (i + 1), "");
            String w = p.getString("r" + (i + 1) + "w", "");
            boolean has = t.length() > 0;
            if (has) any = true;
            v.setViewVisibility(rows[i], has || i == 0 ? View.VISIBLE : View.INVISIBLE);
            v.setTextViewText(texts[i], has ? t : (i == 0 ? "Open the app to load your reminders" : ""));
            v.setTextViewText(times[i], has ? w : "");
            v.setViewVisibility(times[i], has ? View.VISIBLE : View.GONE);
        }
        String n = p.getString("rcount", "");
        v.setTextViewText(R.id.w_count, any && n.length() > 0 ? n + " coming up" : "None");
        v.setTextViewText(R.id.w_updated, p.getString("updated", ""));
        v.setOnClickPendingIntent(R.id.w_root, WUtil.open(c, 1));
        return v;
    }

    static void refreshAll(Context c) {
        AppWidgetManager m = AppWidgetManager.getInstance(c);
        for (int id : m.getAppWidgetIds(new ComponentName(c, RemindersWidget.class)))
            m.updateAppWidget(id, build(c));
    }
}
