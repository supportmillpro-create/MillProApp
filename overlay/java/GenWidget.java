package pk.millpro.mobile;

import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.ComponentName;
import android.content.Context;
import android.view.View;
import android.widget.RemoteViews;
import androidx.core.content.ContextCompat;
import org.json.JSONArray;
import org.json.JSONObject;

/** Base of the extra widgets: a stat card (2x2) or a list card (4x3) filled from the app's JSON. */
public abstract class GenWidget extends AppWidgetProvider {
    abstract String key();
    boolean isList() { return false; }

    @Override
    public void onUpdate(Context c, AppWidgetManager m, int[] ids) {
        for (int id : ids) m.updateAppWidget(id, build(c));
    }

    void refresh(Context c) {
        AppWidgetManager m = AppWidgetManager.getInstance(c);
        for (int id : m.getAppWidgetIds(new ComponentName(c, getClass()))) m.updateAppWidget(id, build(c));
    }

    static void refreshAll(Context c) {
        for (Class<?> k : GenWidgets.ALL) {
            try { ((GenWidget) k.getDeclaredConstructor().newInstance()).refresh(c); } catch (Exception e) { /* skip this one */ }
        }
    }

    RemoteViews build(Context c) {
        JSONObject o = new JSONObject();
        try {
            JSONObject all = new JSONObject(WUtil.prefs(c).getString("wj", "{}"));
            JSONObject mine = all.optJSONObject(key());
            if (mine != null) o = mine;
        } catch (Exception e) { /* empty */ }
        int code = 100 + (key().hashCode() & 0xFFF);
        if (isList()) return buildList(c, o, code);
        RemoteViews v = new RemoteViews(c.getPackageName(), R.layout.widget_stat);
        v.setTextViewText(R.id.w_title, o.optString("t", "MillPro"));
        v.setTextViewText(R.id.w_val, o.optString("v", "Open the app"));
        String s = o.optString("s", "");
        boolean up = !"0".equals(o.optString("up", "1"));
        v.setViewVisibility(R.id.w_sub, s.length() > 0 ? View.VISIBLE : View.GONE);
        v.setTextViewText(R.id.w_sub, s);
        v.setInt(R.id.w_sub, "setBackgroundResource", up ? R.drawable.pill_green : R.drawable.pill_red);
        v.setTextColor(R.id.w_sub, ContextCompat.getColor(c, up ? R.color.w_green : R.color.w_red));
        String bars = o.optString("bars", "");
        if (bars.length() > 0) {
            v.setViewVisibility(R.id.w_chart, View.VISIBLE);
            v.setImageViewBitmap(R.id.w_chart, WUtil.bars(c, bars, 420, 220));
        } else {
            v.setViewVisibility(R.id.w_chart, View.GONE);
        }
        v.setOnClickPendingIntent(R.id.w_root, WUtil.open(c, code));
        return v;
    }

    RemoteViews buildList(Context c, JSONObject o, int code) {
        RemoteViews v = new RemoteViews(c.getPackageName(), R.layout.widget_list);
        v.setTextViewText(R.id.w_title, o.optString("t", "MillPro"));
        String cnt = o.optString("c", "");
        v.setViewVisibility(R.id.w_count, cnt.length() > 0 ? View.VISIBLE : View.GONE);
        v.setTextViewText(R.id.w_count, cnt);
        int[] rows = {R.id.w_row1, R.id.w_row2, R.id.w_row3, R.id.w_row4, R.id.w_row5};
        int[] ls = {R.id.w_l1, R.id.w_l2, R.id.w_l3, R.id.w_l4, R.id.w_l5};
        int[] vs = {R.id.w_v1, R.id.w_v2, R.id.w_v3, R.id.w_v4, R.id.w_v5};
        JSONArray a = o.optJSONArray("rows");
        for (int i = 0; i < 5; i++) {
            JSONArray r = a == null ? null : a.optJSONArray(i);
            boolean has = r != null;
            v.setViewVisibility(rows[i], has || (i == 0 && a == null) ? View.VISIBLE : View.INVISIBLE);
            v.setTextViewText(ls[i], has ? r.optString(0, "") : (i == 0 && a == null ? "Open the app to load" : ""));
            v.setTextViewText(vs[i], has ? r.optString(1, "") : "");
        }
        v.setTextViewText(R.id.w_updated, WUtil.prefs(c).getString("updated", ""));
        v.setOnClickPendingIntent(R.id.w_root, WUtil.open(c, code));
        return v;
    }
}
