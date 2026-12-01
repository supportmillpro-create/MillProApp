پُش نوٹیفیکیشن (ڈرائیور کو فوراً اطلاع) چالو کرنے کا طریقہ - صرف ایک بار
=================================================================
1. console.firebase.google.com کھولیں، اپنا وہی پروجیکٹ چنیں جو MillPro میں استعمال ہوتا ہے.
2. اوپر Project settings (گیئر) > General > نیچے "Your apps" > Android آئیکن (Add app).
3. Android package name میں بالکل یہ لکھیں:   pk.millpro.mobile    ( app nickname کچھ بھی ). Register app دبائیں.
4. "Download google-services.json" دبا کر فائل ڈاؤن لوڈ کریں. باقی قدم (Next/Continue) چھوڑ دیں.
5. یہ فائل GitHub repository میں بالکل اوپر (package.json کے ساتھ) ڈالیں، نام وہی google-services.json رہے.
6. Firebase کنسول میں Build > Cloud Messaging میں اگر "Firebase Cloud Messaging API (V1)" بند ہو تو Enable کریں.
7. firestore.rules نئی والی دوبارہ Publish کریں (مجھ سے منگوا لیں).
8. Actions میں APK دوبارہ بنائیں، فون میں انسٹال کریں. ڈرائیور کی ایپ پہلی بار کھلے تو نوٹیفیکیشن کی اجازت مانگے گی - Allow.
نوٹ: یہ فائل پاس ورڈ نہیں، مگر کسی کو بھیجنے کی ضرورت بھی نہیں. service-account کی JSON کبھی کہیں اپلوڈ نہ کریں.
