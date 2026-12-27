# Smart Career Hub (Android starter project)

## Is version mein kya hai
- Home / career guidance screen
- Basic resume text builder (details phone par type karke preview)
- Interview practice ke sample questions
- EMI calculator
- Google AdMob ka official TEST App ID aur TEST banner unit ID

## Zaroori baatein
- Abhi koi real ad revenue nahi hoga: test ads sirf testing ke liye hain.
- Apni AdMob IDs tabhi lagayen jab AdMob mein app register ho aur ad unit ban chuka ho.
- Real ads ko apne hi app par repeatedly click karke test na karein.
- App jobs ya income guarantee nahi karti. Fake job listings ya misleading claims publish na karein.
- Resume data is starter version mein server par upload nahi hota.

## APK kaise banayein
1. Project ko Android Studio mein open karein.
2. Gradle sync hone dein (internet chahiye).
3. Build > Build Bundle(s) / APK(s) > Build APK(s).
4. APK aam taur par `app/build/outputs/apk/debug/app-debug.apk` mein milega.

## Next step
Apni AdMob App ID aur Banner Ad Unit ID bhejne se pehle ensure karein ki IDs AdMob console mein isi Android app ke liye bani hain. Test IDs ko production mein na chhodein.

## GitHub se free APK build (mobile se bhi)
1. GitHub par naya **Public** repository banayein, naam `SmartCareerHub` rakh sakte hain.
2. ZIP ko extract karke project ke sab files (hidden `.github` folder samet) repository mein upload karein.
3. GitHub repository mein **Actions** tab kholen.
4. `Build Smart Career Hub APK` workflow select karke **Run workflow** dabayein.
5. Build complete hone par workflow run ke **Artifacts** section se `SmartCareerHub-debug-apk` download karein.
6. ZIP artifact ko extract karke `app-debug.apk` phone mein install karein.

Note: Is project mein Gradle Wrapper file include nahi hai; workflow fallback ke roop mein Gradle install karta hai. GitHub Actions build environment par depend karega. Agar build fail ho, Actions ke error log se fix karna hoga.
