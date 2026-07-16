# Mobile Automation Framework (Tring New FM)

Struktur awal kerangka kerja otomatisasi mobile dengan Appium + TestNG untuk project Tring New FM.

Quick start:

1. Jalankan Appium server lokal di `http://127.0.0.1:4723/wd/hub`.
2. Letakkan apk/ipa di `src/main/resources/app/` dan perbarui `src/main/resources/config.properties` jika perlu.
3. Build dan jalankan TestNG:

```bash
mvn -f "Tring New FM/mobile-automation-framework/pom.xml" clean test -Dsurefire.suiteXmlFiles="Tring New FM/mobile-automation-framework/testng.xml"
```

Laporan HTML akan dibuat di `Tring New FM/mobile-automation-framework/target/extent-report.html`.
