# TNM ARMY PROXY — Android Starter Project

এটি TNM ARMY PROXY-এর প্রথম Android Studio starter project। এতে Orange/Gold UI, Proxy profile form, SOCKS5/HTTP/HTTPS নির্বাচন, All Apps/Selected Apps mode-এর UI, Logging ও Settings-এর প্রাথমিক কাঠামো আছে।

## গুরুত্বপূর্ণ সীমাবদ্ধতা
এই সংস্করণটি **Full Working Proxy/VPN নয়**। `ProxyVpnService` শুধু Android foreground-service/VPN permission flow-এর scaffold। এটি এখনো `VpnService.Builder.establish()` দিয়ে TUN interface তৈরি করে না এবং SOCKS5/HTTP proxy-তে packet forward করে না। তাই এই build দিয়ে ফোনের traffic proxy হবে না। আসল কাজের জন্য নির্ভরযোগ্য tun2socks/proxy engine, DNS handling, TCP/UDP forwarding, app allow/deny routing, lifecycle handling এবং device testing যুক্ত করতে হবে।

## Build
1. Android Studio-তে এই folder open করুন।
2. Android SDK Platform 35 ইনস্টল করুন।
3. Gradle sync করুন (প্রথমবার internet লাগবে)।
4. `Build > Build Bundle(s) / APK(s) > Build APK(s)` নির্বাচন করুন।
5. Test করার আগে মনে রাখুন: এই starter build-এর Start বাটন VPN traffic tunnel তৈরি করে না।

## Project details
- Package: `com.tnmarmy.proxy`
- Minimum Android: 8.0 (API 26)
- Target SDK: 35
- UI: Kotlin + Jetpack Compose
- Brand: TNM ARMY PROXY

## Next engineering milestones
- Secure profile persistence (Android Keystore-backed credential storage)
- TUN interface and tested tun2socks engine integration
- SOCKS5 username/password authentication
- HTTP CONNECT support (HTTPS proxy transport)
- All-app routing and selected-app allowlist
- DNS, IPv4/IPv6, UDP behavior and leak prevention
- Traffic counters, logs, import/export validation
- Real-device tests on multiple Android versions
