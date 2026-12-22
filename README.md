# Assignment-2.Playlist# Assignment 2: Playlist

## 1. About the Program

This project implements the core data model of a music application in Java, focusing on encapsulation and object relationships. An `Artist` is an immutable object whose fields never change after creation, while a `Song` belongs to one `Artist` and tracks its plays and likes (enforcing at most one like per play). A `Playlist` manages `Song` references in a fixed-size array, allowing the same song to exist in multiple playlists simultaneously, supporting reordering, gap-free removal, playback statistics, and defensive copying.

![UML Class Diagram](docs/classes.png)

## 2. How to Compile and Run

### Using the Terminal (Required)

Open a terminal in the root folder of the repository and run:

```bash
javac -d out src/*.java
java -cp out Main
java -cp out LabTests
```

### Using IntelliJ IDEA

1. Open the `assignment2-playlist` project folder in IntelliJ IDEA (with JDK 17+ selected and **no package line** in any `.java` file).
2. Open `src/Main.java` and click the green Run arrow next to `public static void main` to run the demo.
3. Open `src/LabTests.java` and click the green Run arrow to execute all unit tests.

### Screenshots

#### Main Output
![Main Output](docs/screenshots/main_output.jpg)

#### LabTests Output
![LabTests Output](docs/screenshots/tests_output.jpg)

## 3. Design Questions & Reflection

* **Why may `getArtist()` return the object itself, while `getSongs()` must return a new array?**
  `Artist` is immutable (all its fields are `private final` and it has no setters), so returning the `Artist` reference directly lets callers read its data safely without any way to modify it. By contrast, a Java array is mutable: if `getSongs()` returned the internal `songs` array directly, external code could overwrite elements (e.g., `playlist.getSongs()[0] = null;`) and break the playlist's internal state. Returning a new array copy protects the playlist's array structure while still sharing the `Song` objects inside.

* **Why is the link between `Playlist` and `Song` an aggregation?**
  A `Song` has an independent lifecycle outside of any `Playlist`. Removing a song from a playlist (or deleting the playlist entirely) does not destroy the song, and the exact same `Song` object can be shared across multiple playlists at the same time.

* **One bug I met and how I fixed it:**
  In `likeRate()`, writing `likes / plays` directly performed integer division, which truncated any fraction to `0` (so `1 / 2` returned `0.0` instead of `0.5`). Casting `(double) likes / plays` and returning `0.0` when `plays == 0` fixed both the truncation and division-by-zero issues.

## 4. AI Use

Used Gemini to review the assignment requirements, double-check edge cases (such as `==` duplicate checking and defensive copying in `getSongs()`), and structure the `LabTests.java` checks. AI code completion in IntelliJ IDEA was turned off, and all code was compiled and tested locally.
