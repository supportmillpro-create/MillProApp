MillPro Mobile - APK کیسے بنائیں (GitHub پر)
===============================================

پہلے کیا ہے؟
  www/index.html   : پوری ایپ (یہی فائل Preview کے طور پر بھی کھلتی ہے)
  package.json     : ضروری پیکجز (Capacitor + آواز)
  capacitor.config.json
  .github/workflows/build-apk.yml : GitHub کو بتاتی ہے کہ APK خود بنائے

APK بنانے کے قدم (کمپیوٹر پر کچھ انسٹال کرنے کی ضرورت نہیں):
 1. GitHub پر ایک نئی (Private) repository بنائیں، مثلاً  millpro-mobile
 2. اس ZIP کے اندر کی ساری فائلیں اور فولڈر (www، .github وغیرہ) اس repository میں اپلوڈ کریں.
    دھیان رہے  .github  فولڈر بھی جائے (وہ چھپا ہوا فولڈر ہے).
 3. repository میں  Actions  ٹیب کھولیں -> "Build MillPro Mobile APK" -> "Run workflow".
 4. 5 سے 10 منٹ بعد کام ختم ہو جائے تو اسی صفحے کے نیچے  Artifacts  میں
    "MillPro-Mobile-APK" ملے گی. اسے ڈاؤن لوڈ کریں، ZIP کھولیں، اندر  app-debug.apk  ہے.
 5. app-debug.apk فون میں بھیج کر انسٹال کریں (فون کی "Install unknown apps" کی اجازت چاہیے).

اگر Build ناکام ہو (سرخ نشان):
  اس صفحے پر ناکام قدم کھول کر آخر کی لائنیں کاپی کر کے یا تصویر کھینچ کر مجھے بھیج دیں.
  (یہ کِٹ میں نے اپنے ماحول میں Android پر چلا کر نہیں دیکھی؛ پہلی بار میں چھوٹی غلطی نکل سکتی ہے.)

نوٹ:
  * ابھی ایپ میں صرف نمونہ (DEMO) ڈیٹا ہے. Dropbox اور QR والا حصہ اگلے مرحلے میں جڑے گا.
  * آواز سے سوال: فون پر مائیکروفون کی اجازت مانگے گی.
  * یہ "debug" APK ہے، اپنے استعمال اور آزمائش کے لیے کافی ہے.
