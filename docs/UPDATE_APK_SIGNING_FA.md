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
- Certificate SHA-256: `A5:AE:2D:95:8D:B6:09:24:89:94:A6:E1:27:97:7E:FC:F1:75:8B:40:9D:3E:71:96:2C:9C:C7:C2:20:06:AD:0C`
- Certificate SHA-1: `BA:EA:84:C2:3B:F6:81:CF:1B:86:3A:56:43:12:24:A1:57:75:36:E7`
- Not before: 2026-11-30 17:03:57 UTC
- Not after: 2054-04-17 17:03:57 UTC
- Application ID: `ir.tarikhyar.app`
- TarikhYar 3.0: versionName `3.0.0`, versionCode `30`

## GitHub Actions configuration
در مخزن GitHub به مسیر Settings → Secrets and variables → Actions بروید و سه Repository Secret زیر را ایجاد کنید:

1. `TARIKHYAR_KEYSTORE_BASE64`: تمام محتوای تک‌خطی فایل `TARIKHYAR_KEYSTORE_BASE64.txt` داخل بسته امن.
2. `TARIKHYAR_KEYSTORE_PASSWORD`: مقدار فایل `keystore_password.txt` داخل بسته.
3. `TARIKHYAR_KEY_PASSWORD`: مقدار فایل `key_password.txt` داخل بسته.

سپس در تب Variables متغیر زیر را ایجاد کنید:

`TARIKHYAR_RELEASE_SIGNING_ENABLED=true`

Alias در Workflow به‌صورت ثابت `tarikhyar_v3` تنظیم شده و Secret جداگانه‌ای برای Alias لازم نیست.

**هرگز** فایل JKS، رمزها یا Base64 را در مخزن عمومی، Commit، Issue، Pull Request یا چت قرار ندهید. بسته کلید تحویل‌شده رمزگذاری شده است.

## رفتار CI
- تست‌ها و ساخت APK بدون امضا در Job اول اجرا می‌شوند.
- Job امضا فقط در رویداد Push یا اجرای دستی و با فعال بودن Variable و Secretها اجرا می‌شود.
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
1. GitHub Secrets و Variable تنظیم شوند.
2. CI و امضای Release موفق شوند.
3. SHA-256 و مشخصات Package/Version تأیید شوند.
4. نصب تازه نسخه 3.0 روی دستگاه تمیز آزمایش شود.
5. Backup از نسخه 2.0 صادر و در نسخه 3.0 بازیابی شود.
6. تعداد پروفایل‌ها، رویدادها و تنظیمات قبل و بعد از Restore مقایسه شوند.
7. فقط پس از موفقیت این آزمون، راهنمای مهاجرت کاربران منتشر شود.
