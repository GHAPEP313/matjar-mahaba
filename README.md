# متجر المحبة

تسوّق أفضل المنتجات بأسعار مناسبة

تطبيق أندرويد جاهز، مبني بـ[بنّاء](https://github.com).

- **النوع:** متجر إلكتروني
- **اللون:** نيلي
- **الشكل:** زوايا دائرية
- **الخلفية:** فاتح ناعم

## البناء

كل مرة تنرفع فيها تعديلات على `main`، GitHub Actions بتبني APK وبتخزّنه كمخرَج (artifact) باسم `apk`.
لتشغيل البناء يدوياً: تبويب Actions ← Build APK ← Run workflow.

## التشغيل محلياً

```bash
gradle assembleDebug
```

الملف الناتج: `app/build/outputs/apk/debug/app-debug.apk`
