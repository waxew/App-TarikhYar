# آماده‌سازی APK قابل آپدیت TarikhYar 3.0

## وضعیت
خروجی CI عادی یک APK بدون امضاست و برای نصب روی نسخه منتشرشده 2.0 مناسب نیست. انتشار Update فقط با کلید خصوصی اصلی که گواهی آن با SHA-256 زیر تطبیق داشته باشد مجاز است:

`DA:C0:41:90:7D:62:7E:25:0A:AE:55:D7:F9:0B:A6:58:77:E0:F1:45:CC:BA:55:6B:A1:26:AC:8E:84:C3:BA:38`

## تنظیم امن GitHub Actions
مالک مخزن باید در Settings → Secrets and variables → Actions، چهار Repository Secret زیر را با مقادیر Keystore اصلی تنظیم کند:

- `TARIKHYAR_KEYSTORE_BASE64`: محتوای فایل JKS اصلی به صورت Base64
- `TARIKHYAR_KEYSTORE_PASSWORD`: رمز Keystore
- `TARIKHYAR_KEY_ALIAS`: نام Alias اصلی
- `TARIKHYAR_KEY_PASSWORD`: رمز کلید Alias

سپس در Settings → Secrets and variables → Actions → Variables، متغیر زیر را بسازد:

- `TARIKHYAR_RELEASE_SIGNING_ENABLED=true`

هیچ‌یک از این مقادیر نباید در کد، Commit، Issue یا پیام عمومی قرار گیرد. فایل Keystore را در مخزن عمومی Commit نکنید.

## رفتار Workflow
- Job تست و ساخت APK بدون امضا اجرا می‌شود.
- Job امضا فقط روی Push/اجرای دستی شاخه و با فعال بودن متغیر امضا اجرا می‌شود؛ روی Pull Request اجرا نمی‌شود.
- APK امضاشده با apksigner بررسی می‌شود.
- Workflow اثر انگشت SHA-256 را با Certificate رسمی مقایسه می‌کند.
- Application ID و versionCode/versionName نیز کنترل می‌شوند.
- در صورت عدم تطابق Certificate یا metadata، انتشار Artifact امضاشده متوقف می‌شود.

## مشخصات مورد انتظار
- Application ID: `ir.tarikhyar.app`
- versionName: `3.0.0`
- versionCode: `30`
- Certificate SHA-256: مطابق اثر انگشت رسمی نسخه 2.0

## آزمون نهایی
حتی پس از امضای موفق، سازگاری نصب Update باید روی دستگاهی که نسخه 2.0 رسمی روی آن نصب است آزمایش شود. تا قبل از آن، فایل نباید به‌عنوان Update قطعی به کاربران ارائه شود.
