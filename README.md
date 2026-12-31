# MEGA NET Store

An Arabic, offline Android catalog for networking equipment. Built in Java with XML layouts for Mobile App Development 1.

[Download the debug APK](apk/MegaNetStore.apk) · [Arabic video guide](DEMO_AR.md)

## Version 1.1

The shared activity now passes the application to the Android ViewModel factory on all three screens. This fixes the startup crash caused by the default factory looking for a zero-argument constructor.

This debug APK uses a different signing key from version 1.0. If you installed 1.0, uninstall it before installing 1.1. Uninstalling erases the local catalog and preferences. Use another device if you need to keep the original data.

Run `./gradlew :app:testDebugUnitTest` or `gradlew.bat :app:testDebugUnitTest` to run the Android 11 Robolectric test for startup, layout switching, product details, adding a product and search.

## Run

1. Open this folder in Android Studio with Android Gradle Plugin 9.0.1 support. Use JDK 17 or 21 and install Android SDK Platform 35 and Build Tools 36.0.0.
2. Sync Gradle with internet access. The wrapper uses Gradle 9.1.0.
3. Select an Android 7.0 (API 24) or newer device and press Run. Alternatively, run `gradlew.bat :app:assembleDebug` on Windows or `./gradlew :app:assembleDebug` on macOS/Linux.
4. Find the newly built APK in `app/build/outputs/apk/debug/app-debug.apk`. Locally built debug versions may use a different signing key. Use a separate emulator to avoid removing saved data.

## Features

- Six example products on first creation. Prices in ILS are illustrative. Category illustrations are built-in vector drawables.
- Search by name or category. Switch between linear and two-column RecyclerView layouts. SharedPreferences remembers the choice.
- Tap a product for details, edit it or share a purchase inquiry through Android's share sheet. The user chooses a recipient. There is no checkout, payment or automatic order submission.
- Add products, edit prices and confirm deletion from details or by swiping a row. All data stays on this device.

## Implementation

See `app/src/main/java/ps/meganet/store`. MainActivity opens DetailsActivity with a product ID. EditActivity handles creation and editing. ProductAdapter binds the list and grid views. StoreViewModel exposes LiveData from ProductRepository. ProductDao reads and writes the Product entity in StoreDatabase. A single background executor serializes writes. Prices use integer hundredths of a shekel.

## Manual test

On a fresh install, verify six products. Add a product for 125.50, find it by name, edit it to 119.99 and switch to grid. Force-stop and reopen. Verify the edited price and grid persist. Open sharing and cancel. Cancel a swipe deletion, then confirm it and verify that the deleted product stays absent after reopening. Also check blank fields, zero prices, rotation and an empty search result.
