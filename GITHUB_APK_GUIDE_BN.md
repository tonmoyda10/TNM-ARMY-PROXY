# ফোন দিয়ে GitHub Actions-এ APK Build করার নিয়ম

1. GitHub.com-এ অ্যাকাউন্টে Sign in করুন।
2. **New repository** তৈরি করুন; নাম দিন `TNM-ARMY-PROXY`। Public বা Private—যেকোনোটি চলবে।
3. এই ZIP Extract করে ভেতরের সব ফাইল ও `.github` ফোল্ডারসহ repository-তে Upload files দিয়ে আপলোড করুন। `.github/workflows/android-apk.yml` ফাইলটি যেন ঠিক ওই path-এ থাকে।
4. Upload শেষে `Commit changes` চাপুন। Repository-র `Actions` tab খুলুন।
5. `Build TNM ARMY PROXY APK` workflow নির্বাচন করে `Run workflow` চাপুন (main branch)। Push-এর পর এটি নিজে থেকেও চলবে।
6. Build শেষ হলে সবুজ check-সহ run খুলুন। নিচের `Artifacts` অংশে `TNM-ARMY-PROXY-debug-apk` চাপলে ZIP ডাউনলোড হবে। সেটি Extract করলে `app-debug.apk` পাবে।
7. APK ফোনে Install করো। শুধু নিজের বিশ্বাসযোগ্য source থেকে পাওয়া APK install করবে।

## গুরুত্বপূর্ণ
- এটি **debug APK**; Play Store release-এর জন্য signed release build আলাদা করে করতে হবে।
- এই project-এর বর্তমান কোডে VPN Service-এর scaffold আছে, কিন্তু TUN/tun2socks বা traffic-forwarding engine নেই। তাই APK build/install হলেও এখনই proxy traffic tunnel করবে না।
- GitHub Actions-এ প্রথম build-এ কয়েক মিনিট লাগতে পারে। Build fail হলে Actions-এর error log-এর screenshot পাঠাও।
