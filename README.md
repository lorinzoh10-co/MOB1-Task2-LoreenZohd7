# MOB1 – Task 2: Android UI Elements (Java)

**Student:** Loreen Zahd (لورين زهد)

Five practice apps for Module 3, written in **Java** with XML layouts and **Material 3**.
Every screen supports **Light and Dark mode** (`Theme.Material3.DayNight` + `values` / `values-night` colors).

| # | App | Folder | What it shows |
|---|-----|--------|---------------|
| 1 | 🎲 Dice Roller | [`DiceRoller`](DiceRoller) | `ImageView` + `Button`, random number 1–6, image updates on every roll |
| 2 | 🍋 Lemonade | [`Lemonade`](Lemonade) | 4-step flow by tapping the image: tree → squeeze (random 2–4 taps) → drink → empty glass |
| 3 | 💲 Tip Calculator | [`TipCalculator`](TipCalculator) | `TextInputLayout` fields, `MaterialSwitch` round-up, live result with `TextWatcher` |
| 4 | 💬 Affirmations | [`Affirmations`](Affirmations) | Vertical scrolling `RecyclerView` of `MaterialCardView` cards (image + text) |
| 5 | 📚 Courses | [`Courses`](Courses) | 2-column `GridLayoutManager` grid, each card: image, name, icon, number of courses |

## Extra skills used

- **Dark / Light mode:** one theme, two color files (`res/values/colors.xml` and `res/values-night/colors.xml`).
- **Edge-to-edge:** `EdgeToEdge.enable()` + `WindowInsetsCompat` padding so content never hides behind the status or navigation bar.
- **Saving state:** `onSaveInstanceState` keeps the dice value and the lemonade step when the screen rotates or the theme changes.
- **Enum state machine:** `LemonadeStep` holds the image, text and accessibility description of each step.
- **Unit tests:** `TipCalculatorTest` (JUnit) for the tip math; the parser also accepts Arabic digits (١٢٫٥).
- **ConstraintLayout:** the grid card image always fills the card height.
- **Accessibility:** content descriptions for images and cards (e.g. "Architecture, 58 courses").
- **Custom launcher icon** for every app (adaptive icon).

## How to run

**All apps at once:** Android Studio → **File › Open** → choose this folder (`MOB1-Task2-LoreenZahd`).
Wait for Gradle sync, pick the app (DiceRoller, Lemonade, …) from the dropdown next to **Run ▶**, then run it.

**One app only:** **File › Open** → choose that app's folder (for example `DiceRoller`).

Dark mode: on the emulator/phone turn on **Settings › Display › Dark theme**.

Built with: Java 11, AGP 8.7.3, Gradle 8.11.1, compileSdk 35, minSdk 24, Material Components 1.12.0.

## Screenshots

Light and dark screenshots of every app: https://drive.google.com/drive/folders/126iAN4di8uxoR4_1UFcvK-UBwIfwbYf0?usp=sharing

## Credits

Dice and lemonade images were provided with the task. Affirmation and course photos come from the
official Android Basics training projects (Apache 2.0).
