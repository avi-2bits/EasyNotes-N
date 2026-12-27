# EasyNotes-N

Markdown notes and checklists for Android, with a Notally-inspired look.

> Modified fork of [EasyNotes](https://github.com/Kin69/EasyNotes) by avi-2bits (2026).

<p>
  <img src="screenshots/home.jpg" width="300" alt="Home grid">
  <img src="screenshots/reading.jpg" width="300" alt="Reading view">
</p>

## Features

- Markdown rendering: headings, lists, code, quotes, images, links
- Checklists from plain text, tickable in the reading view
- Nested subtasks by indentation
- Per-note colors and cover images
- Notally-style home cards and reading view
- Swipe between reading and editing
- Sharp corners and minimalist mode by default

## Checklist syntax

```markdown
## Concepts

[ ] Pointers
  [ ] Pointer arithmetic
[x] Arrays
- [Learn-C](https://www.learn-c.org/)
```

## Build

Requires JDK 21 and the Android SDK.

```sh
./gradlew assembleFdroidRelease
```

The APK is written to `app/build/outputs/apk/fdroid/release/`.

## Credits

- [EasyNotes](https://github.com/Kin69/EasyNotes) by Kin69: the app this is built on
- [Notally](https://github.com/OmGodse/Notally) by OmGodse: design inspiration

## License

[GPL-3.0](LICENSE)
