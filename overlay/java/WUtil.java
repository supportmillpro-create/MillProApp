package pk.millpro.mobile;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import androidx.core.content.ContextCompat;

/** Small helpers shared by the home-screen widgets. */
final class WUtil {
    private WUtil() {}

    static SharedPreferences prefs(Context c) {
        return c.getSharedPreferences(WidgetBridgePlugin.PREFS, Context.MODE_PRIVATE);
    }

    static PendingIntent open(Context c, int code) {
        Intent i = new Intent(c, MainActivity.class);
        i.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP);
        return PendingIntent.getActivity(c, code, i, PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
    }

    /** Seven rounded bars; the last one (today) is solid, the others are a soft tint. */
    static Bitmap bars(Context c, String csv, int w, int h) {
        float[] v = new float[7];
        if (csv != null && csv.length() > 0) {
            String[] s = csv.split(",");
            for (int i = 0; i < 7 && i < s.length; i++) {
                try { v[i] = Float.parseFloat(s[i].trim()); } catch (Exception e) { v[i] = 0; }
            }
        }
        float max = 1;
        for (float x : v) if (x > max) max = x;
        Bitmap b = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888);
        Canvas cv = new Canvas(b);
        Paint p = new Paint(Paint.ANTI_ALIAS_FLAG);
        int main = ContextCompat.getColor(c, R.color.w_green);
        int tint = (main & 0x00FFFFFF) | 0x55000000;
        int n = 7;
        float gap = w * 0.035f, bw = (w - gap * (n - 1)) / n, base = h - 2;
        for (int i = 0; i < n; i++) {
            float bh = Math.max(bw * 0.3f, v[i] / max * (h - 6));
            float l = i * (bw + gap);
            p.setColor(i == n - 1 ? main : tint);
            cv.drawRoundRect(new RectF(l, base - bh, l + bw, base), bw / 3f, bw / 3f, p);
        }
        return b;
    }
}
