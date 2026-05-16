# 🌾 Sante Price Index - Android App
## MindMatrix VTU Internship Program - Project #24

### Features Implemented:
1. ✅ Daily Mandi Price Tracking (12 products with mock data)
2. ✅ Smart Profit Calculator (purchase price + transport + wastage + margin)
3. ✅ AI-Based RRP (price trend prediction with advice)
4. ✅ Price Watch Dashboard (grid view with emoji icons)
5. ✅ Digital Price Board (full-screen yellow-on-black display)
6. ✅ Trend Prediction Module (Rising/Falling/Stable with chart)
7. ✅ Expense & Waste Management (in profit calculator)
8. ✅ Multi-Language Support (Kannada UI labels throughout)
9. ✅ Simple & Rugged UI (large buttons, card layout)
10. ✅ Offline/Cached Data (SharedPreferences caching)
11. ✅ Price History & Analytics (30-day history, min/max/avg)
12. ✅ Notification Support (PriceAlertReceiver)
13. ✅ Settings Screen (vendor name, market name, language toggle)

### How to Open in Android Studio:
1. Unzip the project folder
2. Open Android Studio → File → Open → Select `SantePriceIndex` folder
3. Wait for Gradle sync to complete
4. Connect Android device (API 21+) or use Emulator
5. Click ▶ Run

### Requirements:
- Android Studio Hedgehog (2023.1.1) or newer
- Android SDK 34
- Kotlin 1.9.0
- Minimum Android version: Android 5.0 (API 21)

### Architecture:
- MVVM (ViewModel + LiveData)
- Navigation Component (Bottom Nav + NavGraph)
- ViewBinding
- RecyclerView with ListAdapter + DiffUtil
- SharedPreferences for local caching
- MPAndroidChart for price trend graphs

### Package Structure:
```
com.mindmatrix.santepriceindex/
├── data/
│   ├── model/          # MandiProduct, ProfitCalculation, PriceHistory
│   └── repository/     # MandiRepository (data + mock Firebase)
├── ui/
│   ├── dashboard/      # Price Watch grid
│   ├── calculator/     # Profit Calculator
│   ├── priceboard/     # Full-screen Digital Board
│   ├── trends/         # Line chart + AI prediction
│   ├── history/        # 30-day price history
│   └── settings/       # Vendor settings
├── adapters/           # RecyclerView adapters
└── utils/              # PriceAlertReceiver (notifications)
```

### Notes for Students:
- Replace mock data in `MandiRepository.getMockMandiProducts()` with real Firebase calls
- Add `google-services.json` from Firebase console for real cloud sync
- Voice input in Kannada: Add SpeechRecognizer API calls
- GPS Mandi rates: Add LocationManager + Geocoder API
