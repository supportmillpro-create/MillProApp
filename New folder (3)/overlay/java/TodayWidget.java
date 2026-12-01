package pk.millpro.mobile;

import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.ComponentName;
import android.content.Context;

/** Small home-screen widget (2x2): today's sale with a mini chart. */
public class TodayWidget extends AppWidgetProvider {
    @Override
    public void onUpdate(Context c, AppWidgetManager m, int[] ids) {
        for (int id : ids) m.updateAppWidget(id, SummaryWidget.build(c, R.layout.widget_today, 3));
    }

    static void refreshAll(Context c) {
        AppWidgetManager m = AppWidgetManager.getInstance(c);
        for (int id : m.getAppWidgetIds(new ComponentName(c, TodayWidget.class)))
            m.updateAppWidget(id, SummaryWidget.build(c, R.layout.widget_today, 3));
    }
}
