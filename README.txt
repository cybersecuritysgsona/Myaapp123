Central UI Showcase - poora Android project + ready-made GitHub Actions CI

====================================================
SABSE AASAAN TARIKA: bina Android Studio ke APK banao
====================================================
1. github.com par free account banao (agar nahi hai).
2. Naya repository banao (Public ya Private, kuch bhi).
3. Is poore "CentralUIShowcase" folder ka saara content us repo mein
   upload kar do (GitHub website par "Add file > Upload files" se
   seedha drag-drop kar sakte ho - poora folder select karo).
4. Upload ho jaane ke baad, repo ke "Actions" tab mein jao.
   "Build Debug APK" naam ka workflow khud-ba-khud chalu ho jayega
   (2-4 minute lagte hain).
5. Workflow complete hone ke baad, usi run ke neeche "Artifacts"
   section mein "CentralUIShowcase-debug-apk" milega - usko
   download karo, zip ke andar app-debug.apk hogi.
6. Woh app-debug.apk apne phone mein bhej kar install kar lo
   ("Unknown sources" allow karna padega).

Isme Android Studio, SDK, ya kisi local setup ki zaroorat nahi hai -
GitHub ka server khud APK bana ke dega.

====================================================
DOOSRA TARIKA: Android Studio se (agar laptop par hai)
====================================================
1. Android Studio (Koala ya naya) install karo.
2. File > Open > is folder (CentralUIShowcase) ko select karo.
3. Agar "Gradle wrapper not found" jaisa banner dikhe, uspar click
   karke wrapper generate kar lo (ek click ka kaam hai) - ya seedha
   sync hone do, Android Studio apne aap embedded Gradle use kar lega.
4. Gradle sync hone do (pehli baar internet chahiye, 3-5 min).
5. Build > Build Bundle(s) / APK(s) > Build APK(s)
6. APK yahan milegi: app/build/outputs/apk/debug/app-debug.apk

====================================================
App ke screens
====================================================
Customer Profile -> Card Showcase (3D flip ke saath) -> Security
Shield (PIN) -> Visual Processing (24-hour countdown ring)

Header har screen par same hai: apki bheji hui photo background mein,
upar logo + "Central UI Showcase" + badge + progress bar.

Agar phir bhi koi error/crash aaye, uska screenshot ya exact error
message bhej dena - turant theek kar dunga.
