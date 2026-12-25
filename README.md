# Compose Artist List

[![CI](https://github.com/halilozel1903/LazycolumnDataGrid/actions/workflows/ci.yml/badge.svg)](https://github.com/halilozel1903/LazycolumnDataGrid/actions/workflows/ci.yml)

![Jetpack Compose LazyColumn](lazycolumn.png)

A Jetpack Compose sample that shows a list of artists in cards, sorts them by age or name, and opens a detail screen for each one.

| All artists | Youngest first | Details |
| :---: | :---: | :---: |
| <img src="docs/screenshots/list.png" width="220" alt="All artists"> | <img src="docs/screenshots/youngest-first.png" width="220" alt="Youngest first"> | <img src="docs/screenshots/detail.png" width="220" alt="Details"> |

## What it shows

- `LazyColumn` with stable keys, and a scroll position that survives the detail screen
- Sorting with filter chips; tap the active chip again to go back to the original order
- A repository, a `ViewModel` and a `StateFlow`, wired together with Hilt
- Images from Wikimedia Commons, loaded with Coil 3
- Ages calculated from birth dates, so the data does not go out of date

Wikimedia rejects requests that carry the default name of an HTTP library, and slows down clients that ask for too much at once. [`MyApplication.kt`](app/src/main/java/com/halil/ozel/recyclerviewsample/MyApplication.kt) shows how to give Coil an `OkHttpClient` with its own user agent, a request limit and a retry.

## Project structure

```
app/src/main/
├── assets/people.json                 The artists
└── java/com/halil/ozel/recyclerviewsample/
    ├── data/                          Reads people.json
    ├── di/                            Hilt module
    ├── domain/                        Repository interface
    ├── ui/theme/                      Compose theme
    ├── CustomItem.kt                  One card in the list
    ├── EmojiUtils.kt                  Flags and genre icons
    ├── MainActivity.kt                List and detail screens
    ├── MyApplication.kt               Hilt and the image loader
    ├── Person.kt
    ├── PersonViewModel.kt
    └── SortOption.kt
```

## Run it

Open the project in a current Android Studio and run the `app` configuration, or build it from the command line with JDK 21:

```bash
git clone https://github.com/halilozel1903/LazycolumnDataGrid.git
cd LazycolumnDataGrid
./gradlew installDebug
```

The app needs Android 8.0 (API 26) or newer. `./gradlew testDebugUnitTest` runs the unit tests.

## Donation

If this project helps you, you can buy me a coffee.

[!["Buy Me A Coffee"](https://www.buymeacoffee.com/assets/img/custom_images/orange_img.png)](https://www.buymeacoffee.com/halilozel1903)

## License

[MIT](LICENSE)
