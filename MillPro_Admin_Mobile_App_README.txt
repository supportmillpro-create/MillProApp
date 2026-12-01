MillPro Admin Mobile App
========================

The admin phone app for MillPro (owner's view: sales, purchases, accounts, reminders, map).
Current version: 0.29.0
Works together with MillPro on the PC (2.17.0).

HOW TO BUILD THE APK
--------------------
1. Unzip MillPro_Mobile_Build.zip.
2. Upload everything inside (including the hidden .github folder) to the GitHub repository.
3. Actions > Build MillPro Mobile APK > Run workflow.
4. After 5-10 minutes download MillPro-Mobile-APK from Artifacts; app-debug.apk is inside.

VERSION HISTORY

0.36.0 (needs PC 2.25.0, no PC change; PUBLISH the new firestore.rules again - it now has the "voice" rule)
- VOICE MESSAGES like WhatsApp: the driver (Office tab) and the owner (Driver chat) can record, send and play voice messages, and also send text. Tap the microphone, speak (up to 90 seconds), tap Send. Voice is encrypted with the driver's key.
- Owner: new "Driver chat" card on Home (red number = new messages). It opens the list of drivers; tap one to read, reply by text or voice. A toast and vibration tell you when a driver writes.
- The phone asks for the Microphone permission the first time a voice message is recorded.

0.35.0 (needs PC 2.25.0, no PC change; PUBLISH the new firestore.rules once)
- Driver app: new Map tab (his position, customers of his bills, route to the next stop, distance to each customer) and new Office tab (instructions from the office, quick notes: Reached / Unloading / Customer not available / Vehicle problem / Need cash / On the way back, or write his own).
- Owner: Map > Vehicles > Message opens a small window to send an instruction to that driver; the driver's notes show under his name.
- Messages are encrypted with the driver's own key. New rule added in firestore.rules for the "msg" documents.

0.34.0 (needs PC 2.25.0)
- NEW ENTRIES SHOW BY THEMSELVES: the phone checks for a newer copy about every 20 seconds while the app is open (and when you come back to it). Before, it only updated when you pressed Update now. PC: a copy leaves about 3 seconds after the last entry (at most once every 10 seconds). If a new entry does not appear, look at the PC status bar: "Phone copy updated hh:mm:ss" must appear after each entry; Settings > Phone link must show Auto ON.
- Driver app redesigned: greeting card with vehicle plate, today's numbers (bills, delivered, Rs, km), bill cards with item chips and "Delivered" mark, Bills / Trips / Me tabs, trip history, tracking tips and Disconnect in Me.
- Settings > Scan QR code now opens a small window in front (with a cross) that opens the camera at once; the code can also be pasted there.
- PC: the QR code of Add a phone / Add a driver opens in its own small window in front with a cross (it used to open at the bottom of the window, out of sight).

0.33.0 (needs PC 2.24.0)
- Trial Balance now lists EVERY account that has a balance (employees, cash, expenses, sale, purchase, stock ... all heads), sorted by code, with GRAND TOTAL and DIFFERENCE, like the PC report (as on today). Before, only customers and suppliers were listed, so it never matched.
- PC 2.24.0: login window has "Remember my password on this computer" (the password is locked with Windows protection; untick it and login once to forget it).

0.32.0 (needs PC 2.23.0)
- Monthly Closing now shows exactly the PC window: OPENING and CLOSING side by side (as two lists), total amounts, and PROFIT / LOSS. The figures are worked out on the PC (same code as the window) for the last 6 months.
- Share sends the picture of the PC page (opening and closing columns) instead of plain text.

0.31.0 (needs PC 2.22.0, no PC change)
- Several customers in one vehicle: the driver taps "Add to trip" on each bill in the order of visit (1, 2, 3, 4) or "Suggest the best order" (nearest first). The trip shows the stops list; "Arrived at stop N - go to next" moves on; Directions go to the current stop.
- Owner's Map shows the numbered stops of each vehicle (done stops get a tick) and "Stop 2 of 4: customer".

0.30.0 (needs PC 2.22.0)
- DRIVER APP INSIDE THE SAME APP. A fresh install shows a Welcome screen: scan (or paste) the QR code from the PC. An owner code opens the owner app; a driver code turns the phone into the driver app. One APK for both.
- PC: Phone link > "4. Add a driver" (name, phone, vehicle number) shows the driver's own QR code. The driver sees today's and yesterday's sale bills of his vehicle, can start/finish a trip, open Directions, call the customer.
- While a trip runs the phone sends its position about every 15 seconds (encrypted, same key as the driver only). Works with the screen off through a small foreground service (notification "Trip running").
- Owner side: Map tab > Vehicles shows each driver, current trip, km, speed and last seen, with the track drawn on the map.
- IMPORTANT: publish the new firestore.rules in the Firebase console (Firestore > Rules > Publish), otherwise drivers cannot send positions.
- Driver phone: allow Location "Allow all the time" and set battery for MillPro to "No restriction".

0.29.0 (needs PC 2.21.0)
- Gate Day Check: the day's sale / return / wheat bills in the guard's order plus the day check code. Gate Reconcile: paste the guard's DG1 SUMMARY text and compare it with the office bills (revision, items, vehicle, missing and extra scans).
- Every report of the list is now connected. Only the Balance Sheet of a past date is not possible (it shows today).

0.28.0 (needs PC 2.20.0)
- Real now: Advance Daily, Apendix 1, 2, 3 and Food Record Settings (last 10 days of the saved sheets), bill detail (items, previous and net balance), Monthly Closing of past months (saved closing).
- Only Gate Day Check / Reconcile are not connected (their data lives in the guard's phone app, not in the PC database).

0.27.0 (needs PC 2.19.0)
- Real now: Employees, Attendance, Monthly Attendance, Salary, Orders, Chani Khata, Private Sheets (each sheet), Gain, Opening Trial Balance, Total Wheat Grinding, Daily Production, Production and Ratio, Monthly Grinding, Wheat Stock (day by day), Bardana / Wheat Bag stock, Stock Addition (SA), Net Balance, Monthly Closing (month figures).
- Still not connected: Gate (day check, reconcile), Food Record and Settings, Appendix 1-3, Advance Daily, bill detail.
- Production figures come from the PC program itself (last 31 days, refreshed about every 10 minutes).

0.26.0 (needs PC 2.18.0)
- Many more reports are real: all voucher lists (SV/SR/PV/PR/CR/CP/JV/WP/WR/PL, Voucher List), Sale Return, Wheat Purchase, Purchase Summary, Sale Summary, Sale Ledger, Sale-Purchase-Return-Wheat, Daily Report, Chart of Accounts, Customer Details, Lat/Long, Items and Stock, Stock Report, Profit and Loss, Balance Sheet, My Favourites, Account Statement (one / all), Graphs (all six).
- PC 2.18.0 sends the extra data (all accounts, vouchers with items, expenses, stock). Build the new PC exe, run it once, then Update now on the phone.

0.25.0
- 7 reports now show REAL mill data: Sale Report, Purchase Report, Due Report, Current Account Position, Wheat Stock, Day Book, Trial Balance. Default range: this month. Other reports still say 'not connected'.

0.24.1
- Directions now opens the route INSIDE the app map (your position to the customer: line, distance, time). Needs GPS permission + internet (free OSRM road service; if it fails a straight line is shown).
- Home dashboard default is now the current month (1st to today); chips: Month / 7d / 14d / 30d.

0.24.0
    FULL LEDGERS. With real data every customer and supplier now has the WHOLE ledger since the database began (opening balance + every posted voucher line with date, number, vehicle, gate pass, detail, qty, rate, debit, credit, running balance), sent by PC 2.17.0. Party page: Bills, Payments and Ledger are real; the Ledger tab has 30 days / 90 days / All ledger / From-To. Account statement (picture / PDF) has an All ledger button and uses the real ledger. Settled accounts (balance 0) stay out of the lists but are found by searching. Customer / supplier is now decided by the PC account group, not by the sign of the balance. New clear (x) button inside the search boxes of Accounts and All reports. Bill detail and the 73 reports are still not connected to real data. Needs PC 2.17.0 and one new send. Not tried on a real phone.

0.23.1
    MAP LAYERS. New layers button on the map (top right): Map or Satellite (Esri imagery); the choice is remembered. Tap the blue dot of your own position to see a small box with your coordinates and a link to open the place in Google Maps. The target button still centres the map on you. Needs internet. Not tried on a real phone.

0.23.0
    REAL MAP (first step). The sample vehicles, trips, drivers and the "Demo data" label are gone. The Map tab shows the real map and YOUR OWN position (blue dot with accuracy circle) taken from the phone's GPS; it follows you every 10 s while the map is open; a target button centres on you. First time the phone asks to allow Location (Android permissions ACCESS_FINE/COARSE_LOCATION added: rebuild the APK). The mill marker appears only after the mill location is saved (Settings > Mill location > Use my location). Vehicles will appear when the Driver app is connected. Not tried on a real phone.

0.22.3
    Map: if the OpenStreetMap pictures do not load, the map tries a second free map server (Carto) and, if that fails too, shows a note to check the internet. Vehicles on the map are still SAMPLE trips until the driver app exists. Not tried on a real phone.

0.22.2
    Fix: the search button at the top opened the search page but the keyboard came only after a second tap. The search box now takes focus at the first tap.

0.22.1
    Fix: the Directions pin showed the word "undefined" instead of the pin picture on parties that have coordinates.

0.22.0
    ADMIN PASSWORD LOCK, FIRST-TIME MILL CHECK, FINGERPRINT, QR SCAN, DIRECTIONS. When linked to real data the lock is the same Admin password as on the PC (the demo PIN is only used with sample data). First time after pairing the phone asks once for the mill name, mill phone, user name and Admin password; only if they match THIS mill are its records shown (5 wrong tries disconnect the phone). After that: password, or fingerprint if switched on in Settings (password once, then fingerprint). 5 wrong passwords = 30 second wait. Checks are salted PBKDF2 verifiers made on the PC; the password itself never leaves the PC. It is a screen lock, not extra encryption. Settings > Mill data has a Scan QR button (Google code scanner; needs Google Play services; otherwise paste the code). New Directions pin for parties that have Latitude/Longitude on the PC (opens Google Maps route, distance and time); parties without coordinates show nothing. New Android code: BiometricBridgePlugin.java, ScanBridgePlugin.java, gradle libraries androidx.biometric and play-services-code-scanner, USE_BIOMETRIC permission (rebuild the APK). Needs PC 2.12.0 (Add a phone asks the Admin password). If the Admin password is changed on the PC, add the phone again. NOT tested on a real phone: fingerprint, QR scan and the APK build.

0.21.0
    REAL DATA LINK (first step). Settings > Mill data: paste the code made by the PC (PC menu Settings > Phone link > Add a phone) and the phone reads the mill's real figures from Firestore, opened with the mill key on the phone (AES-256, Google only sees scrambled text). Home, Accounts (balances, recovery days), 7-day sale/purchase, cash and reminders then use real figures. Update now and the top Sync button fetch a fresh copy. Disconnect goes back to sample data. The phone only reads. NOT connected yet (sample figures, so they are switched off while real data is on): the full report library (73 reports), bills, account statements, wheat stock details. Scanning the QR code with the camera is not in this version: paste the code. Needs the PC build 2.11.0 and your Firebase key file. Not tested on a real phone or with the real Firebase project.

0.20.0
    NOTIFICATIONS upgraded. Reminders now have buttons Mark as done / Snooze 10 min / Open. New daily summary notification (Settings: Off / 7 PM / 8 PM / 9 PM, default 8 PM) with a BIG PICTURE (today's sale, 7-day bars, cash, purchase, wheat in Bori, to receive) and buttons Open report / Dismiss. New recovery alert at 9 AM (the 3 biggest old balances, each with Call / WhatsApp / Open). Vehicle alert type (Open map / Dismiss) - for now only the test button; it will be triggered by real data later. Separate colour, light and sound per kind (4 short tones in res/raw). Test buttons in Settings. Android code: NoteBridgePlugin.java, NoteReceiver.java (big picture), sounds. The summary refreshes whenever the app opens; if the phone is restarted, open the app once to re-arm it. NOT yet tried on a real phone.

0.19.1
    The two clock widgets are now different from each other: "MillPro - Clock + sale chart" (4x2: round clock with moving hands + today's sale, change since yesterday and a 7-day bar chart) and "MillPro - Clock + money" (4x2: digital time and date + To receive / To pay / Cash tiles + wheat stock in Bori).

0.19.0
    Two clock widgets (21 widgets in total): "MillPro - Clock (round)" 2x2 with moving hour/minute hands (second hand on Android 12+) and date; "MillPro - Clock (digital)" 4x2 with big time, date, today's sale and the next reminder. The clocks run by themselves (Android AnalogClock / TextClock), no app refresh needed. Android code: ClockWidgets.java, clock_* drawables and layouts. NOT yet tried on a real phone. Note: the app ICON itself cannot be a live clock on normal Android; only widgets can.

0.18.0
    HOME-SCREEN WIDGETS: 15 new widgets added to the 4 existing ones (19 in total). Small 2x2: Today's purchase, Sale return, Cash received, Wheat stock (Bori), Wheat ground, To receive, To pay, Month sale, Attendance. Large 4x3 lists: Top customers, Recovery (overdue), Orders to deliver, Vehicles, Day book, Production. The app hands all figures to the widgets as one JSON block (key "wj"), so when the real server data arrives the widgets are live with no further change. Android code added (GenWidget.java, GenWidgets.java, layouts widget_stat / widget_list); the manifest patch registers them. NOT yet tried on a real phone.

0.17.0
    Home top: the single big Sale card is now a row of big cards that move right to left like the small cards (Today's sale, purchase, sale return, cash received, wheat ground in Bori, amount to receive). Each has its own colour, change since yesterday and a 7/14/30 day line. Tap a card for its report. Card taps in the moving rows now always work.

0.16.3
    The big phone calendar is gone: dates (reports, library, From/To) now use a small own calendar sheet (month arrows, Today, future days greyed) and months use a 12-month picker. "Bori" is written with a capital B everywhere.

0.16.2
    Wheat sacks are now called "bori" everywhere in the English app (Production, Ratio, Grinding, Gain, Wheat Stock, Appendix, bills, Home wheat stock) instead of "bags". PC menu names such as Bardana Bag Stock are unchanged.

0.16.1
    Day Book rebuilt like the PC Day Book: one block per day with DATE / OPENING / CLOSING, CASH RECEIVED and CASH PAID, IN (Received) and OUT (Expense) columns, opening balance row, TOTAL (with opening), TOTAL CASH PAID and CLOSING BALANCE; opening carries from day to day. Demo figures.

0.16.0
    REPORTS home rebuilt: Today / 7 days / This month / Last month switch; Sale, Purchase, Cash received, Wheat ground, Est. profit, Receivable with % change against the previous period; sale comparison chart (this period vs before); best customers; best selling items; Atta price trend; 12 quick-report buttons; then the full library.
    ACCOUNTS: tapping a party opens a full party file (balance, last 30 days, last bill, last payment, Call, WhatsApp reminder, Statement PDF/picture, tabs Bills / Payments / Ledger; tap a bill to see the thermal bill). New "Recovery" tab: who to ask for money, grouped Over 60 / 31-60 / up to 30 days, with Call and WhatsApp Remind buttons. Figures are demo.

0.15.1
    Monthly Attendance goes back to a readable size and scrolls sideways (only this long table); the name column stays fixed while scrolling. All other tables still fit the phone width.

0.15.0
    Tap a voucher number in Sale (SV), Sale Return (SR), Purchase (PV), Purchase Return (PR), Wheat Purchase (WP), Wheat Purchase Return (WR), Voucher List, or an order number in Orders: a thermal-printer style bill opens (with Share). Report tables now fit the phone width, no sideways scrolling (Monthly Attendance too: first names, P/A columns). Left-aligned text columns. Figures are still demo.

0.14.0
    New "All reports and tools" library (Reports page, top card). Search box plus sections: Account, Transactions (SV, SR, PV, PR, CR, CP, JV, Salary, P&L voucher, Wheat purchase/return), Orders, Inventory (Items and Stock, Bardana, Wheat Bag Purchase, Stock Addition, Production and Ratio, Total Wheat Grinding, Daily Production, Monthly Grinding, Gain, Chani Khata), Food Record (Apendix 1, 2, 3, Advance Daily, Lat/Long, Wheat Stock, Settings), all Reports, Extra Tools (8 Private Sheets, 6 Graphs, Attendance, Employees, Monthly Attendance, Gate Day Check and Reconcile). 73 pages with date / month / account pickers and Share. Every page has its own icon. FIGURES ARE DEMO until the server link is built.
---------------
0.13.1
    Map page: the details panel now opens almost to the top of the map (just under the 'Demo data' label) instead of half the screen; the arrow still hides it to a small button at the bottom.

0.13.0
    Home-screen widgets redesigned: four widgets (Sales with 7-day chart, Money position, Reminders with time pills, small Today). White card with green accents, follows phone dark mode, tap opens the app

0.12.1
    Back button made safer: from an open account it closes the account and shows the customer list, then Home, then double-back closes the app. Extra safety net for phones where the back key is delivered as web history

0.12.0
    Account statement as picture or PDF: new layout like the PC statement (Date, Voucher, Veh.No, G.P#, Remarks, Qty, Rate, Debit, Credit, Balance, Sub Total, Total, Closing balance); sales above, payments below on the same date; From / To dates; preview; send via WhatsApp or any app. Adds the Share and Filesystem plugins (rebuild the APK)

0.11.12
    Voice (mic) button made smaller with a cleaner gradient look and a soft pulse ring

0.11.11
    Phone reminder notification redesigned: own channel with sound/vibration/green light, MillPro bell status-bar icon in green, bold title, time and account, expandable details, Snooze 10 min and Open buttons

0.11.10
    Home: removed the overdue-reminder alert strip under the top card (the bell icon already shows it)

0.11.9
    Home: removed the Ask / Map / Reminders / Reports button row from the middle of the dashboard

0.11.8
    Voice: listens inside the app (no Google voice pop-up); the words appear while you speak and the answer comes straight away

0.11.7
    Reminders moved to a bell icon in the header (right of Search, shows overdue count); Reports now has the place in the bottom bar

0.11.6
    Home: full-width Reports button at the bottom of the page

0.11.5
    Reports: From and To date boxes (any period); the 7/14/30 day buttons fill them; chart, table, totals and share text follow the dates

0.11.4
    Search: back arrow points left, full-width Reports button at the bottom of the search screen

0.11.3
    Version history removed from Settings; it now lives in this README file.

0.11.2
    Reports: original look restored; small coloured round selectors under the chart choose Sale, returns, Wheat purchase, Cash received or Cash paid

0.11.1
    App always opens on Home when you come back to it

0.11.0
    Reports: round selector for Sale, Sale return, Purchase, Purchase return, Wheat purchase, Cash received and Cash paid; chart and table follow the choice

0.10.1
    Removed the Updated label from the header and the pause button (touch a card to stop it)

0.10.0
    Clean header, search icon with live results, cards that drift across the screen (swipe, drag, pause), gentle entrance motion

0.9.0
    Light friendly look with green default and colourful icons, Reports page, receivable by age, overdue filter, pinned accounts, balance trend, search on Home

0.8.0
    Design refresh: floating tab bar, quick actions, money donut, mini charts, Ask suggestions, icons in settings, greeting

0.7.0
    Full-screen map, details panel hides when you tap the map, display font for figures, smaller Rs, touch feedback, chart draws in

0.6.0
    New font and icon set, four colour themes, back button goes to Home (press twice on Home to close)

0.5.0
    Sale / Purchase chart, 7-day report with share, account sort and statement share, tap to refresh, start screen, app icon

0.4.1
    "Fleet" tab renamed to "Map"

0.4.0
    Map: live map, trips, diesel estimate, vehicles and drivers setup

0.3.0
    Reminders, phone notifications, home-screen widgets, call and WhatsApp from an account

0.2.0
    New professional design, English only

0.1.0
    First draft: dashboard, accounts, questions, voice
