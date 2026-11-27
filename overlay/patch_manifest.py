# Adds the notification permissions and the two home-screen widgets to the Android manifest.
p = "android/app/src/main/AndroidManifest.xml"
m = open(p, encoding="utf-8").read()
perms = ["POST_NOTIFICATIONS", "SCHEDULE_EXACT_ALARM", "RECEIVE_BOOT_COMPLETED"]
add = "".join('    <uses-permission android:name="android.permission.%s" />\n' % x for x in perms if x not in m)
recv = """        <receiver android:name=".SummaryWidget" android:exported="true" android:label="MillPro - Summary">
            <intent-filter><action android:name="android.appwidget.action.APPWIDGET_UPDATE" /></intent-filter>
            <meta-data android:name="android.appwidget.provider" android:resource="@xml/widget_summary_info" />
        </receiver>
        <receiver android:name=".RemindersWidget" android:exported="true" android:label="MillPro - Reminders">
            <intent-filter><action android:name="android.appwidget.action.APPWIDGET_UPDATE" /></intent-filter>
            <meta-data android:name="android.appwidget.provider" android:resource="@xml/widget_reminders_info" />
        </receiver>
"""
if "SummaryWidget" not in m:
    m = m.replace("</application>", recv + "    </application>")
m = m.replace("</manifest>", add + "</manifest>")
open(p, "w", encoding="utf-8").write(m)
print(m)
