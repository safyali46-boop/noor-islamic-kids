# نور الصغير (Noor Al-Sagheer) 🌙

تطبيق أندرويد تعليمي إسلامي شامل للأطفال والفتيان من عمر **3 إلى 15 سنة**، مبني بلغة **Kotlin** وواجهة **Jetpack Compose (Material 3)** مع دعم كامل للغة العربية (**RTL**)، يعمل بالكامل **بدون إنترنت وبدون إعلانات**، ومستهدف لـ **Android 16 (API 36)** حسب متطلبات Google Play.

---

## 📦 كل متطلبات النشر على Google Play في مكان واحد

| المطلوب | الرابط المباشر |
|---|---|
| 📘 **دليل النشر الكامل (النصوص + Data Safety + الخطوات)** | [PLAY_STORE_GUIDE.md](PLAY_STORE_GUIDE.md) |
| 🔒 **رابط سياسة الخصوصية المباشر (لـ Play Console)** | [privacy-policy.html](https://safyali46-boop.github.io/noor-islamic-kids/privacy-policy.html) |
| 🌐 **صفحة التطبيق على GitHub Pages** | [noor-islamic-kids](https://safyali46-boop.github.io/noor-islamic-kids/) |
| 📲 **تحميل ملف APK / AAB المبني تلقائيًا** | [GitHub Actions → آخر تشغيل](https://github.com/safyali46-boop/noor-islamic-kids/actions) |
| 🏷️ **صفحة الإصدار `v1.0.0`** | [Release v1.0.0](https://github.com/safyali46-boop/noor-islamic-kids/releases/tag/v1.0.0) |
| 🎨 **أيقونة المتجر (`512×512`)** | [play-store/app_icon_512.png](play-store/app_icon_512.png) |
| 🖼️ **صورة الغلاف (`1024×500`)** | [play-store/feature_graphic_1024x500.png](play-store/feature_graphic_1024x500.png) |
| 📱 **8 صور شاشات للمتجر (`1080×1920`)** | [play-store/screenshots/](play-store/screenshots/) |
| 🔑 **نموذج مفتاح التوقيع** | [keystore.properties.example](keystore.properties.example) |
| ⚙️ **الرفع التلقائي لـ Google Play** | [.github/workflows/play-store-release.yml](.github/workflows/play-store-release.yml) |

---

## 🚀 خطوات النشر المختصرة (بدون أي تعقيد)

1. افتح [Google Play Console](https://play.google.com/console) وأنشئ حساب المطوّر (رسوم \$25 مرة واحدة + تأكيد الهوية).
2. اضغط **Create app**، وأدخل الاسم `نور الصغير` واللغة `العربية`.
3. انسخ الوصف وإجابات **Data Safety** من [PLAY_STORE_GUIDE.md](PLAY_STORE_GUIDE.md)، وضع رابط سياسة الخصوصية:
   `https://safyali46-boop.github.io/noor-islamic-kids/privacy-policy.html`
4. ارفع الأيقونة وصورة الغلاف والصور من مجلد [`play-store/`](play-store/).
5. نزّل المشروع وافتحه في **Android Studio** → `Build → Generate Signed Bundle / APK → Android App Bundle` (أو أضف الأسرار في GitHub Actions ليتم البناء والتوقيع تلقائيًا) وارفع ملف `app-release.aab` الموقّع في مسار **Closed Testing**.
6. أضف **12 مختبِرًا على الأقل لمدة 14 يومًا متواصلة** (شرط الحسابات الشخصية الجديدة)، ثم اضغط **Apply for production**.

---

## صور من التطبيق

![الشكل النهائي لتطبيق نور الصغير - الجزء الأول](docs/noor_final_showcase_1.png)

![الشكل النهائي لتطبيق نور الصغير - الجزء الثاني](docs/noor_final_showcase_2.png)

---

## الأقسام والمميزات

1. **الفئات العمرية (3–15 سنة)**
   - **براعم (3–6 سنوات):** يركز على الحروف والأدعية القصيرة والأذكار السهلة.
   - **أبطال (7–10 سنوات):** يبرز الوضوء والصلاة وقصص الأنبياء والمسابقات.
   - **فتيان (11–15 سنة):** يبرز التدبر الأعمق لسور جزء عمّ والأسئلة المتقدمة.
2. **الأذكار اليومية والمسبحة الإلكترونية:** أذكار الصباح، المساء، قبل النوم، الحياة اليومية، وبعد الصلاة + مسبحة تفاعلية بحلقة تقدم واهتزاز.
3. **تعليم الوضوء والصلاة خطوة بخطوة:** 10 خطوات وضوء + ملخص الصلوات الخمس وعدد ركعاتها + 12 خطوة صلاة بالأذكار والمعاني.
4. **قصص الأنبياء والسيرة:** 8 قصص مبسطة مع العبرة وسؤال تفكير تفاعلي.
5. **سور قصيرة من جزء عمّ:** 10 سور (الفاتحة، الإخلاص، الفلق، الناس، الكوثر، العصر، النصر، قريش، الفيل، الماعون) بنص واضح بالتشكيل وتفسير مبسط وتدبر للفتيان.
6. **الحروف الهجائية وأخلاق المسلم الصغير:** 28 حرفًا بالحركات ومثال ومعلومة إسلامية + 12 خلقًا يوميًا.
7. **الألعاب والمسابقات والنجوم والأوسمة:** مسابقة متدرجة (3 مستويات) + لعبة تطابق البطاقات + نظام نجوم وهدية يومية و10 أوسمة + حفظ محلي عبر `SharedPreferences` + استماع صوتي اختياري عبر `TextToSpeech`.

---

## التشغيل والبناء المحلي

افتح المجلد في **Android Studio** أو استخدم Gradle:

```bash
./gradlew assembleDebug    # بناء APK تجريبي
./gradlew bundleRelease    # بناء AAB لمتجر Google Play (API 36)
```

- **Package Name:** `com.noor.islamicforkids`
- **minSdk:** `24` (Android 7.0+)
- **targetSdk / compileSdk:** `36` (Android 16)
- **Version:** `1.0.0`
