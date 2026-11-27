package pk.millpro.mobile;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.widget.RemoteViews;

/** Home-screen widget: today's sale, to receive, to pay, cash. */
public class SummaryWidget extends AppWidgetProvider {
    @Override
    public void onUpdate(Context c, AppWidgetManager m, int[] ids) {
        for (int id : ids) m.updateAppWidget(id, build(c));
    }

    static RemoteViews build(Context c) {
        SharedPreferences p = c.getSharedPreferences(WidgetBridgePlugin.PREFS, Context.MODE_PRIVATE);
        RemoteViews v = new RemoteViews(c.getPackageName(), R.layout.widget_summary);
        v.setTextViewText(R.id.w_sale, p.getString("sale", "Open the app"));
        v.setTextViewText(R.id.w_delta, p.getString("delta", ""));
        v.setTextViewText(R.id.w_recv, p.getString("recv", "-"));
        v.setTextViewText(R.id.w_pay, p.getString("pay", "-"));
        v.setTextViewText(R.id.w_cash, p.getString("cash", "-"));
        v.setTextViewText(R.id.w_updated, p.getString("updated", ""));
        Intent i = new Intent(c, MainActivity.class);
        PendingIntent pi = PendingIntent.getActivity(c, 0, i, PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
        v.setOnClickPendingIntent(R.id.w_root, pi);
        return v;
    }

    static void refreshAll(Context c) {
        AppWidgetManager m = AppWidgetManager.getInstance(c);
        int[] ids = m.getAppWidgetIds(new ComponentName(c, SummaryWidget.class));
        for (int id : ids) m.updateAppWidget(id, build(c));
    }
}
