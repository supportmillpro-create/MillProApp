package pk.millpro.mobile;

import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.ComponentName;
import android.content.Context;
import android.content.SharedPreferences;
import android.widget.RemoteViews;

/** Home-screen widget (4x2): to receive, to pay, cash and wheat stock. */
public class MoneyWidget extends AppWidgetProvider {
    @Override
    public void onUpdate(Context c, AppWidgetManager m, int[] ids) {
        for (int id : ids) m.updateAppWidget(id, build(c));
    }

    static RemoteViews build(Context c) {
        SharedPreferences p = WUtil.prefs(c);
        RemoteViews v = new RemoteViews(c.getPackageName(), R.layout.widget_money);
        v.setTextViewText(R.id.w_recv, p.getString("recv", "-"));
        v.setTextViewText(R.id.w_pay, p.getString("pay", "-"));
        v.setTextViewText(R.id.w_cash, p.getString("cash", "-"));
        v.setTextViewText(R.id.w_stock, "Wheat " + p.getString("stock", "-"));
        v.setTextViewText(R.id.w_updated, p.getString("updated", ""));
        v.setOnClickPendingIntent(R.id.w_root, WUtil.open(c, 2));
        return v;
    }

    static void refreshAll(Context c) {
        AppWidgetManager m = AppWidgetManager.getInstance(c);
        for (int id : m.getAppWidgetIds(new ComponentName(c, MoneyWidget.class)))
            m.updateAppWidget(id, build(c));
    }
}
