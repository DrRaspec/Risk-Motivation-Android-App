# Rise

Rise is an Android app that gets you up and out to work every morning. It knows your work week (Monday to Saturday by default), skips Cambodia's public holidays, and greets each work day with an alarm and a bit of motivation.

Built with Kotlin and Jetpack Compose. Package: `com.bunleng.risk`.

## Features

- **Morning alarm** that rings only on work days.
- **Holiday aware:** skips Cambodia's official public holidays.
- **Today screen** with the day's status and a motivation quote.
- **Calendar** showing work days, days off and holidays.
- **Settings** for alarm time, work days, sound and vibration.
- **Light and dark mode**, following the phone's setting.

## Tech stack

- Kotlin
- Jetpack Compose with Material 3
- DataStore for settings
- AlarmManager for the morning alarm
- java.time for dates

## Project structure

```text
app/src/main/java/com/bunleng/risk/
├── MainActivity.kt
├── RiseApp.kt
├── ui/
│   ├── theme/        Color.kt, Theme.kt, Type.kt, Dimens.kt
│   ├── components/   AppButton, DayChip, ListRow
│   └── navigation/   RiseNavHost.kt
├── feature/
│   ├── today/
│   ├── calendar/
│   ├── alarm/
│   ├── settings/
│   └── onboarding/
├── domain/           WorkDayChecker, Quote
├── data/
│   ├── holidays/     CambodiaHolidays.kt
│   ├── quotes/
│   └── settings/     SettingsRepository (DataStore)
└── alarm/            AlarmScheduler, AlarmReceiver, BootReceiver
```

See `PROJECT_STRUCTURE.md` for the full tree and build order.

## Design system

The design lives in the Rise Figma file, with every screen in light and dark.

### Colors (`Color.kt`, `Theme.kt`)

| Role | Light | Dark |
|---|---|---|
| Primary (orange) | `#FF5B1F` | `#FF7440` |
| Accent (lime) | `#D4F26A` | `#D4F26A` |
| Holiday (lilac) | `#E6DEFF` | `#3A3166` |
| Background | `#FBF8F3` | `#14120E` |
| Card | `#F3EEE6` | `#1E1B16` |
| Text | `#17150F` | `#F3EEE6` |

Material colors come from `MaterialTheme.colorScheme`. Rise-only colors (holiday, success, spotlight, switch) come from `RiseTheme.colors`.

### Typography (`Type.kt`)

- **Bricolage Grotesque Bold:** display and headlines.
- **DM Sans Regular and SemiBold:** body text and labels.

### Sizes (`Dimens.kt`)

- **Spacing:** 4, 8, 12, 16, 24, 32, 48. Screens use 16 at the edges and 24 between sections.
- **Radius:** 12 for chips and small cards, 28 for big cards, full for buttons.
- **Shapes:** `RiseShapes.sm`, `RiseShapes.lg`, `RiseShapes.full` and others.

### Components (`ui/components`)

- **AppButton:** Filled, Tonal, Outlined and Inverse, in Small, Medium and Large, with loading and icon options. Also `AppIconButton`.
- **DayChip:** one day of the week, in Work, Off or Holiday state.
- **ListRow:** settings row with an icon, text and a trailing value, switch or chevron.

## Assets

- **Icons:** `res/drawable/ic_*.xml`, thin line icons exported from Figma.
- **Welcome art:** `res/drawable/ill_sunrise.xml`, with a dark version in `res/drawable-night/`.
- **Fonts:** `res/font/`. Bricolage Grotesque and DM Sans are licensed under the SIL Open Font License; the license files are kept outside `res`.
- **App icon:** adaptive icon in `res/drawable/ic_launcher_*.xml` and `res/mipmap-anydpi-v26/`, with a monochrome layer for themed icons.

## Getting started

1. Clone the repository and open it in Android Studio.
2. Let Gradle sync.
3. Build with **Build > Clean Project**, then **Build > Assemble Project**.
4. Run the `app` configuration on a phone or emulator.

## Public holidays

Holidays are in `data/holidays/CambodiaHolidays.kt`. The list covers the rest of 2026 and all of 2027, from the government's sub-decree for 2027.

Khmer New Year, Visak Bochea, the Royal Ploughing Ceremony, Pchum Ben and the Water Festival move every year. Add the next year's dates when the government publishes them, usually in September.

## Roadmap

- [ ] Theme, colors, type and sizes
- [ ] Today screen
- [ ] Work day check and holidays
- [ ] Morning alarm
- [ ] Calendar screen
- [ ] Settings
- [ ] Onboarding
