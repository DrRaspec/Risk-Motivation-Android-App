# Rise: project structure

Package: `com.bunleng.risk`. Folders are split by feature, so each screen's files stay together.

```text
app/src/main/
├── AndroidManifest.xml
├── java/com/bunleng/risk/
│   ├── MainActivity.kt
│   ├── RiseApp.kt               // Application class
│   │
│   ├── ui/
│   │   ├── theme/
│   │   │   ├── Color.kt
│   │   │   ├── Theme.kt
│   │   │   └── Type.kt
│   │   ├── components/          // shared pieces: cards, buttons, chips
│   │   └── navigation/
│   │       └── RiseNavHost.kt
│   │
│   ├── feature/
│   │   ├── today/
│   │   │   ├── TodayScreen.kt
│   │   │   └── TodayViewModel.kt
│   │   ├── calendar/
│   │   │   ├── CalendarScreen.kt
│   │   │   └── CalendarViewModel.kt
│   │   ├── alarm/
│   │   │   ├── AlarmScreen.kt
│   │   │   └── AlarmViewModel.kt
│   │   ├── settings/
│   │   │   ├── SettingsScreen.kt
│   │   │   └── SettingsViewModel.kt
│   │   └── onboarding/
│   │       └── OnboardingScreen.kt
│   │
│   ├── domain/
│   │   ├── WorkDayChecker.kt    // is today a work day?
│   │   └── Quote.kt             // motivation quotes model
│   │
│   ├── data/
│   │   ├── holidays/
│   │   │   └── CambodiaHolidays.kt
│   │   ├── quotes/
│   │   │   └── QuoteRepository.kt
│   │   └── settings/
│   │       └── SettingsRepository.kt  // DataStore
│   │
│   └── alarm/
│       ├── AlarmScheduler.kt    // AlarmManager setup
│       ├── AlarmReceiver.kt     // fires each morning
│       └── BootReceiver.kt      // reschedules after a restart
│
└── res/
    ├── drawable/                // icons, light welcome art
    ├── drawable-night/          // dark welcome art
    ├── font/                    // Bricolage Grotesque, DM Sans
    └── values/
        └── strings.xml

app/src/test/java/com/bunleng/risk/
└── domain/
    └── WorkDayCheckerTest.kt
```

## Build order

1. Theme (Color.kt, Theme.kt, Type.kt)
2. Today screen, with sample data
3. Work day check (WorkDayChecker + holidays)
4. Morning alarm (AlarmScheduler, AlarmReceiver, BootReceiver)
5. Calendar screen
6. Settings (DataStore)
7. Onboarding

The holiday screen in Figma doesn't need its own file: make it a state of TodayScreen.
