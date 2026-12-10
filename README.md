# 🍔 Swiggy QuickBite Menu

A food ordering Android application built using **Kotlin and XML**. Users can explore restaurants, browse dishes, add favourites, and manage their shopping cart.

## 📱 Features

- **Home Screen:** Browse 8 restaurants with restaurant details.
- **Search:** Search restaurants with a 300 ms debounce.
- **Food Filters:** Filter Veg, Non-Veg, and restaurants rated 4.0 or above.
- **Restaurant Menu:** Browse dishes from each restaurant.
- **Dish Details:** View dish descriptions, prices, ratings, and bestseller labels.
- **Favourites:** Add and remove favourite dishes.
- **Shopping Cart:** Add dishes, increase or decrease quantities, and remove items.
- **Cart Restriction:** Add items from only one restaurant at a time.
- **Bill Calculation:** View subtotal, delivery fee, tax, and grand total.
- **Local Storage:** Save cart and favourites on the device.

## 🛠️ Technologies Used

- Kotlin
- XML
- Android Studio
- RecyclerView
- SharedPreferences
- JSON
- Android Fragments

## 📂 Project Structure

```text
SwiggyQuickBiteMenu/
├── app/
│   └── src/main/
│       ├── assets/
│       │   └── menu.json
│       ├── java/com/example/swiggyquickbitemenu/
│       │   ├── adapters/
│       │   ├── data/
│       │   ├── models/
│       │   ├── screens/
│       │   └── state/
│       └── res/
│           └── layout/
├── build.gradle.kts
└── settings.gradle.kts
```

## 🚀 How to Run

1. Clone or download this repository.
2. Open the project in Android Studio.
3. Allow Gradle sync to complete.
4. Connect an Android device or start an emulator.
5. Click **Run** to launch the application.

## 📌 Project Information

- **Project Name:** Swiggy QuickBite Menu
- **Platform:** Android
- **Language:** Kotlin
- **UI:** XML
- **Data:** Local JSON file
- **Storage:** SharedPreferences

## ⚠️ Note

This is a demonstration project. Checkout is for demonstration purposes only. No real orders or payments are processed.

---

**Developed as an Android application project using Kotlin and XML.**
