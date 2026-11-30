# Adds the notification permissions and the two home-screen widgets to the Android manifest.
p = "android/app/src/main/AndroidManifest.xml"
m = open(p, encoding="utf-8").read()
perms = ["POST_NOTIFICATIONS", "SCHEDULE_EXACT_ALARM", "RECEIVE_BOOT_COMPLETED", "USE_BIOMETRIC", "ACCESS_FINE_LOCATION", "ACCESS_COARSE_LOCATION", "FOREGROUND_SERVICE", "FOREGROUND_SERVICE_LOCATION", "WAKE_LOCK", "RECORD_AUDIO", "MODIFY_AUDIO_SETTINGS", "CAMERA"]
add = "".join('    <uses-permission android:name="android.permission.%s" />\n' % x for x in perms if x not in m)
recv = """        <receiver android:name=".SummaryWidget" android:exported="true" android:label="MillPro - Sales">
            <intent-filter><action android:name="android.appwidget.action.APPWIDGET_UPDATE" /></intent-filter>
            <meta-data android:name="android.appwidget.provider" android:resource="@xml/widget_summary_info" />
        </receiver>
        <receiver android:name=".RemindersWidget" android:exported="true" android:label="MillPro - Reminders">
            <intent-filter><action android:name="android.appwidget.action.APPWIDGET_UPDATE" /></intent-filter>
            <meta-data android:name="android.appwidget.provider" android:resource="@xml/widget_reminders_info" />
        </receiver>
        <receiver android:name=".MoneyWidget" android:exported="true" android:label="MillPro - Money">
            <intent-filter><action android:name="android.appwidget.action.APPWIDGET_UPDATE" /></intent-filter>
            <meta-data android:name="android.appwidget.provider" android:resource="@xml/widget_money_info" />
        </receiver>
        <receiver android:name=".TodayWidget" android:exported="true" android:label="MillPro - Today">
            <intent-filter><action android:name="android.appwidget.action.APPWIDGET_UPDATE" /></intent-filter>
            <meta-data android:name="android.appwidget.provider" android:resource="@xml/widget_today_info" />
        </receiver>
"""
LISTS = ['TopCustomers', 'Overdue', 'Orders', 'Vehicles', 'DayBook', 'Production']
gen = ""
for n, lab in [('Purchase', 'MillPro - Purchase'), ('SaleReturn', 'MillPro - Sale return'), ('CashReceived', 'MillPro - Cash received'), ('WheatStock', 'MillPro - Wheat stock'), ('Grinding', 'MillPro - Grinding'), ('ToReceive', 'MillPro - To receive'), ('ToPay', 'MillPro - To pay'), ('MonthSale', 'MillPro - Month sale'), ('Attendance', 'MillPro - Attendance'), ('TopCustomers', 'MillPro - Top customers'), ('Overdue', 'MillPro - Recovery'), ('Orders', 'MillPro - Orders'), ('Vehicles', 'MillPro - Vehicles'), ('DayBook', 'MillPro - Day book'), ('Production', 'MillPro - Production')]:
    gen += '''        <receiver android:name=".GenWidgets$%s" android:exported="true" android:label="%s">
            <intent-filter><action android:name="android.appwidget.action.APPWIDGET_UPDATE" /></intent-filter>
            <meta-data android:name="android.appwidget.provider" android:resource="@xml/%s" />
        </receiver>
''' % (n, lab, "widget_list_info" if n in LISTS else "widget_stat_info")
gen += """        <receiver android:name=".NoteReceiver" android:exported="false" />
"""
gen += """        <receiver android:name=".ClockWidgets$Analog" android:exported="true" android:label="MillPro - Clock + sale chart">
            <intent-filter><action android:name="android.appwidget.action.APPWIDGET_UPDATE" /></intent-filter>
            <meta-data android:name="android.appwidget.provider" android:resource="@xml/widget_clock_analog_info" />
        </receiver>
        <receiver android:name=".ClockWidgets$Digital" android:exported="true" android:label="MillPro - Clock + money">
            <intent-filter><action android:name="android.appwidget.action.APPWIDGET_UPDATE" /></intent-filter>
            <meta-data android:name="android.appwidget.provider" android:resource="@xml/widget_clock_digital_info" />
        </receiver>
"""
if "SummaryWidget" not in m:
    m = m.replace("</application>", recv + gen + "    </application>")
if "TrackService" not in m:                                 # the driver's trip: a foreground service that keeps the position coming
    m = m.replace("</application>", '        <service android:name=".TrackService" android:exported="false" android:foregroundServiceType="location" />\n    </application>')
if "com.google.mlkit.vision.DEPENDENCIES" not in m:        # the Google QR scanner module is fetched in advance
    m = m.replace("</application>", '        <meta-data android:name="com.google.mlkit.vision.DEPENDENCIES" android:value="barcode_ui" />\n    </application>')
m = m.replace("</manifest>", add + "</manifest>")
open(p, "w", encoding="utf-8").write(m)
print(m)
