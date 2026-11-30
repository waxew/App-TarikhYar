# امضای انتشار TarikhYar 3.0 با کلید جدید

## تصمیم انتشار
کلید قدیمی نسخه 2.0 در دسترس نیست و کاربر صراحتاً ساخت هویت امضای جدید را تأیید کرده است. از این پس کلید جدید زیر، مرجع امضای نسخه 3.0 و تمام به‌روزرسانی‌های بعدی خواهد بود.

**مهم:** APK امضاشده با کلید جدید روی نصب موجود نسخه 2.0 که با Certificate قبلی امضا شده، به‌صورت Update نصب نمی‌شود. کاربران نسخه 2.0 باید ابتدا از داخل برنامه Backup بگیرند، سپس برنامه قبلی را حذف، نسخه 3.0 را نصب و Backup را بازیابی کنند. قبل از راهنمایی کاربران برای حذف نسخه قبلی، مسیر Restore باید روی دستگاه آزمایش شود.

## مشخصات کلید جدید
- Keystore file: `tarikhyar-v3-release.jks`
- Alias: `tarikhyar_v3`
- Keystore type: JKS
- Key algorithm: RSA 4096-bit
- Signature algorithm: SHA384withRSA
- Validity: 10000 days
- Certificate SHA-256: `D5:94:66:B1:BA:7B:55:56:89:4E:3E:AC:44:30:52:69:72:C3:37:ED:17:98:C0:4B:FC:39:05:58:D0:C4:1D:12`
- Certificate SHA-1: `52:1E:62:A3:66:47:BC:A3:58:86:6A:D0:D5:E2:A0:9D:10:B1:D9:82`
- Not before: 2026-11-30 17:03:57 UTC
- Not after: 2054-04-17 17:03:57 UTC
- Application ID: `ir.tarikhyar.app`
- TarikhYar 3.0: versionName `3.0.0`, versionCode `30`

## GitHub Actions configuration
در مخزن GitHub به مسیر Settings → Secrets and variables → Actions بروید و سه Repository Secret زیر را ایجاد کنید:

1. `TARIKHYAR_KEYSTORE_BASE64`: تمام محتوای تک‌خطی فایل `TARIKHYAR_KEYSTORE_BASE64.txt` داخل بسته امن.
2. `TARIKHYAR_KEYSTORE_PASSWORD`: مقدار فایل `keystore_password.txt` داخل بسته.
3. `TARIKHYAR_KEY_PASSWORD`: مقدار فایل `key_password.txt` داخل بسته.

در شاخه release/v3.0.0 امضا الزامی است. برای فعال کردن امضا در شاخه‌های دیگر، متغیر زیر را در تب Variables ایجاد کنید:

`TARIKHYAR_RELEASE_SIGNING_ENABLED=true`

Alias در Workflow به‌صورت ثابت `tarikhyar_v3` تنظیم شده و Secret جداگانه‌ای برای Alias لازم نیست.

**هرگز** فایل JKS، رمزها یا Base64 را در مخزن عمومی، Commit، Issue، Pull Request یا چت قرار ندهید. بسته کلید تحویل‌شده رمزگذاری شده است.

## رفتار CI
- تست‌ها و ساخت APK بدون امضا در Job اول اجرا می‌شوند.
- در Push یا اجرای دستی شاخه release/v3.0.0، Job امضا اجرا می‌شود و کمبود Secret باعث خطای صریح خواهد شد. ورودی بدون امضا با پسوند bin بین Jobها منتقل می‌شود. تنها فایل مناسب نصب عمومی در Artifact با نام TarikhYar-3.0.0-signed-release قرار دارد.
- امضا با Alias جدید انجام می‌شود.
- apksigner امضا را بررسی می‌کند.
- SHA-256 گواهی با اثر انگشت بالا تطبیق داده می‌شود.
- Application ID و versionCode/versionName کنترل می‌شوند.
- در صورت هرگونه مغایرت، Artifact امضاشده تولید نمی‌شود.
- Artifact خروجی، APK انتشار امضاشده است؛ نه APK قابل Update روی نسخه 2.0.

## نگهداری کلید
- از فایل JKS و رمزها حداقل دو نسخه پشتیبان رمزگذاری‌شده و آفلاین در مکان‌های امن جداگانه نگهداری کنید.
- این کلید را برای تمام نسخه‌های بعدی حفظ کنید؛ کلید جدید دیگری برای v3.x یا نسخه‌های بعدی نسازید.
- از ثبت Keystore و رمزها در GitHub جلوگیری کنید.
- دسترسی به کلید را به مالک انتشار محدود کنید.

## چک‌لیست قبل از توزیع
1. GitHub Secrets امضا تنظیم شوند.
2. CI و امضای Release موفق شوند.
3. SHA-256 و مشخصات Package/Version تأیید شوند.
4. نصب تازه نسخه 3.0 روی دستگاه تمیز آزمایش شود.
5. Backup از نسخه 2.0 صادر و در نسخه 3.0 بازیابی شود.
6. تعداد پروفایل‌ها، رویدادها و تنظیمات قبل و بعد از Restore مقایسه شوند.
7. فقط پس از موفقیت این آزمون، راهنمای مهاجرت کاربران منتشر شود.
