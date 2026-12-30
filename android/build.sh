#!/bin/sh
# Precisa de: aapt, dalvik-exchange, zipalign, apksigner, JDK e o android.jar. Uso: ./build.sh chave.jks senha
set -e
cd "$(dirname "$0")"
JAR=${ANDROID_JAR:-/usr/lib/android-sdk/platforms/android-23/android.jar}
rm -rf out && mkdir -p out/classes && cp ../index.html assets/
javac -nowarn -source 8 -target 8 -bootclasspath "$JAR" -d out/classes src/cafe/*.java
dalvik-exchange --dex --min-sdk-version=24 --output=out/classes.dex out/classes
aapt package -f -M AndroidManifest.xml -S res -A assets -I "$JAR" -F out/raw.apk
(cd out && aapt add raw.apk classes.dex >/dev/null)
zipalign -f 4 out/raw.apk out/aligned.apk
apksigner sign --ks "$1" --ks-pass "pass:$2" --out out/cafe-v60.apk out/aligned.apk
