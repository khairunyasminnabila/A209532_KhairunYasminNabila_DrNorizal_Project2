# A209532_KhairunYasminNabila_DrNorizal_Project2

## Project: Let's Thrift! (Project 2)
**SDG 12: Responsible Consumption and Production**

### Problem Statement
Fast fashion produces massive textile waste, and many usable clothes end up in landfills. Let's Thrift! helps users list, browse, and donate preloved items, and discover nearby thrift shops.

### Features (4 Technical Pillars)
1. **Local Persistence (Room Database):** Save items locally (SQLite) — persists after app restart.
2. **Cloud Integration (Firebase Firestore):** Donate items to a public "Community Thrift Bank" collection (`community_items`).
3. **Data from the Internet (Overpass API):** Query OpenStreetMap for nearby thrift shops (`shop=second_hand|charity`) within 10km radius using GPS coordinates.
4. **Hardware Sensor (GPS):** Get current latitude/longitude via `FusedLocationProviderClient`.

### 7 Screens
- Home, Add Item, Detail, Saved, Profile, Nearby Thrift Shops, Community Thrift Bank.

### Tech Stack
Kotlin, Jetpack Compose, Navigation Compose, Room, Firebase Firestore, Retrofit, Overpass API (OpenStreetMap), FusedLocationProviderClient.

### Setup Instructions
1. Clone this repo.
2. Ensure `google-services.json` is inside `app/`.
3. Open in Android Studio, Sync Gradle.
4. Run on emulator or physical device (minSdk 24, internet + location permission required).

### VSR Video
https://youtu.be/VIDEO_ID_PROJECT2

### Author
Khairun Yasmin Nabila Binti Ramli (A209532)  
Instructor: Dr Norizal — Mobile Programming (TTTM2213)
