# Madrasah Baitul Hikmah — Android App (Kotlin + Jetpack Compose)

**Developed by:** Mufti Mursalin  
**Package ID:** `com.madrasah.baitulhikmah`

## ১. GitHub-এ সরাসরি APK তৈরি করার নিয়ম
1. এই সম্পূর্ণ ফোল্ডারটি আপনার GitHub রিপোজিটরিতে আপলোড (`push`) করুন।
2. GitHub রিপোজিটরির **Actions** ট্যাবে গিয়ে **"Build Madrasah Baitul Hikmah APK"** রান করুন।
3. বিল্ড শেষ হলে **Artifacts** থেকে `MadrasahBaitulHikmah-APK` ডাউনলোড করে সরাসরি মোবাইলে ইনস্টল করুন।

## ২. স্থায়ী Signing Key (Keystore) সেট করার নিয়ম (আপডেটের জন্য)
ভবিষ্যতে অ্যাপ আনইনস্টল না করেই নতুন ভার্সন আপডেট দেওয়ার জন্য একবার Keystore বানিয়ে GitHub Secrets-এ রাখুন:
```bash
keytool -genkey -v -keystore release.jks -keyalg RSA -keysize 2048 -validity 10000 -alias mbh_key
base64 -w 0 release.jks > keystore_base64.txt
```
তারপর GitHub Repo → **Settings → Secrets and variables → Actions**-এ এই ৪টি Secret যোগ করুন:
- `KEYSTORE_BASE64` (`keystore_base64.txt`-এর সম্পূর্ণ লেখা)
- `KEYSTORE_PASSWORD` (আপনার দেওয়া পাসওয়ার্ড)
- `KEY_ALIAS` (`mbh_key`)
- `KEY_PASSWORD` (আপনার দেওয়া পাসওয়ার্ড)

## ৩. Firebase Remote Config চালু করার নিয়ম
1. [Firebase Console](https://console.firebase.google.com/)-এ গিয়ে `com.madrasah.baitulhikmah` নামে প্রজেক্ট খুলুন।
2. `google-services.json` ফাইলটি ডাউনলোড করে `app/google-services.json` জায়গায় রাখুন।
3. Firebase Remote Config-এ এই প্যারামিটারগুলো ব্যবহার করুন:
   - `live_notice` (String) — হোম পেজে লাইভ নোটিশ দেখাতে
   - `latest_version_code` (Number) — নতুন ভার্সন কোড
   - `apk_url` (String) — নতুন `.apk` ডাউনলোডের সরাসরি লিংক
   - `enable_feed` (Boolean) — ফিড ট্যাব চালু/বন্ধ করতে
   - `enable_admission` (Boolean) — ভর্তি ট্যাব চালু/বন্ধ করতে
