# MovieTVArtist

![Film strips curl across a dim theater lit in amber and purple](docs/readme-header.jpg)

MovieTVArtist is an Android app for browsing movies, TV shows, and artists from TMDB. It stores results in an in-memory cache and Room database so previously loaded content remains available when a request fails.

## Screenshots

<table>
  <tr>
    <td><img src="docs/screenshots/home.png" width="260" alt="MovieTVArtist home screen"></td>
    <td><img src="docs/screenshots/movies.png" width="260" alt="MovieTVArtist movies screen"></td>
  </tr>
  <tr>
    <td><img src="docs/screenshots/artists.png" width="260" alt="MovieTVArtist artists screen"></td>
    <td><img src="docs/screenshots/shows.png" width="260" alt="MovieTVArtist shows screen"></td>
  </tr>
</table>

## What it does

- Browses movies currently playing.
- Browses shows currently on the air.
- Browses popular artists.
- Opens any movie, show, or artist in a shared details screen.
- Refreshes each collection from the network without discarding the last good data when a request fails.
- Uses Room for local persistence and an in-memory cache for fast repeat visits.
- Separates presentation, domain use cases, data sources, repositories, and dependency injection.

## Run it locally

1. Open the project in Android Studio.
2. Provide a TMDB API key without committing it to the repository:

   ```bash
   export TMDB_API_KEY=your_tmdb_api_key
   ```

   Android Studio users can also add `TMDB_API_KEY=your_tmdb_api_key` to their user-level Gradle properties file.

3. Sync the project and run the `app` configuration on an Android 8.0+ device or emulator.

The project uses JDK 17, Gradle 9.7.1, Android Gradle Plugin 9.3.0, and compile/target SDK 37.

## Architecture

The app follows a one-way dependency direction:

```text
Presentation → Domain use cases → Repository interfaces ← Data implementations
                                      ↑
                         Dagger binds the implementation
```

The ViewModels receive use cases. The use cases depend on repository interfaces from the domain layer. Only the data/DI graph knows about `MovieRepositoryImpl`, `TvShowRepositoryImpl`, and `ActorRepositoryImpl`.

### Reusable details screen

Movies, shows, and artists all map into one presentation-level `DetailsContent` model and open the same `DetailsActivity`. This keeps the navigation and layout reusable while allowing each content type to provide the information it has available:

- Movies show the poster, full overview, and release date.
- Shows show the poster, full overview, and first air date.
- Artists show the profile image and TMDB popularity score.

The selected item comes from the app's cached or persisted collection, so opening details does not require another API request. List and detail images use the same TMDB `w500` URL builder. Glide can reuse a cached image because both screens request the same URL.

### Launch experience

The launcher uses AndroidX SplashScreen. The starting theme displays the app background and icon during startup, then `postSplashScreenTheme` applies the regular theme to `HomeActivity`. There is no separate splash activity or timed loading delay.

## Stack

- Kotlin and Android Views with Data Binding
- MVVM and LiveData
- Dagger 2 with KSP
- Retrofit, OkHttp, and Gson
- Room
- Glide
- Material Components

## Attribution

Movie and television data and imagery are provided by [TMDB](https://www.themoviedb.org/). This project is not endorsed or certified by TMDB.

## License

This repository does not include a license file.
