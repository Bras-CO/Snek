# 🐍 Snek

A Snake game built from scratch in **Java 17**, inspired by the old Nokia phones and set in an Aztec temple, with an original soundtrack.

Made by **Joel Araújo** during the Code for All_ Software Engineering & AI bootcamp, as a practice project to get better at Java, OOP and game loops.

> Want the story behind it? Read **[PROGRESS.md](PROGRESS.md)**: every bug, breakthrough and "IT WORKS" moment, in order.

---

## ✨ Features

- 🎮 Smooth tick-based game loop (~60 updates per second)
- 🐍 Sprite-based snake with a sliding head, proper corners and a tail that follows the body
- 🌀 No walls: go off one side and you come back on the other
- 🍫 Three foods, each with its own points, and two of them disappear if you're too slow (see below)
- 🏆 A live score, with double points on every 10th cacao
- ⚡ Speed goes up as the snake grows
- 💀 Game over when you bite yourself: the board freezes under a Game Over overlay
- 📜 Main menu with a selector arrow, plus How to Play, Highscores and Credits screens
- 🔊 Sound settings, with separate volume for music and effects
- 🖱️ Clickable GitHub button on the Credits screen
- 🎶 Original menu theme and an ~8-minute in-game soundtrack, produced by me in FL Studio

> The Highscores screen is there, but scores aren't saved yet. That's coming soon.

## 🍽️ The food

| Food | Points | When it shows up |
|---|---|---|
| 🍫 Cacao | +100 | There's always one in the arena |
| 🌽 Golden maize | +500 | 25% chance each time you eat a cacao, gone after 5 seconds |
| 🌶️ Chilli pepper | -200 | 20% chance each time you eat a cacao, gone after 7.5 seconds |

Only one special food can be out at a time, and your score never goes below zero. Only cacao makes the snake grow.

## 🕹️ Controls

| Key | Action |
|---|---|
| ⬆️ ⬇️ ⬅️ ➡️ | Move the snake / move through the menu |
| Enter | Select a menu option |
| ⬅️ ➡️ | Change the volume in the sound settings |
| Esc | Go back to the main menu |
| Mouse click | Open my GitHub from the Credits screen |

## 🚀 How to run

**Requirements:** Java 17 and IntelliJ IDEA (the project uses IntelliJ's project format, no Maven/Gradle).

1. Clone the repo:
   ```bash
   git clone https://github.com/Bras-CO/Snek.git
   ```
   ⚠️ Heads-up: the soundtrack WAVs are ~100MB together, so the clone takes a moment.
2. Open the folder in IntelliJ.
3. **File → Project Structure:**
   - **Project:** set the SDK to Java 17
   - **Modules → Sources:** mark `src` as *Sources* and `resources` as *Resources*
   - **Modules → Dependencies:** add `lib/simple-graphics-0.2.2-SNAPSHOT.jar`
4. Run `com.brasCO.snek.Main`.

## 🗂️ Project structure

```
src/com/brasCO/snek/
├── Main.java                 → entry point
├── Game.java                 → the game loop + state switching
├── food/
│   ├── Food.java             → abstract parent: position, picture and points
│   ├── Cacao.java
│   ├── GoldenMaize.java
│   ├── ChilliPepper.java
│   ├── FoodType.java         → the image and points of each food
│   └── FoodFactory.java      → decides which food gets created
├── input/
│   └── GameKeyboard.java     → arrow-key input for gameplay
├── movement/
│   ├── Direction.java        → UP / DOWN / LEFT / RIGHT + their keys
│   └── Position.java         → a cell on the grid (col, row)
├── paths/
│   ├── ImagePaths.java       → every image and its file path
│   ├── SnakeSprites.java     → every snake sprite and its file path
│   └── SoundPaths.java       → every sound, and if it's music or an effect
├── score/
│   └── Score.java            → counts the points
├── snake/
│   └── Snake.java            → movement, growing and sprites
├── states/
│   ├── State.java            → enter / update / exit contract
│   ├── MenuState.java
│   ├── PlayingState.java     → the game itself: moving, eating, colliding
│   ├── GameOverState.java
│   ├── InfoState.java        → How to Play and Highscores
│   ├── SoundSettingsState.java
│   └── CreditsState.java
└── ui/
    ├── Grid.java             → the 28×14 board and cell → pixel math
    ├── ScoreHUD.java         → draws the score plaque
    └── SoundManager.java     → music, sound effects and volume
resources/
├── images/                   → arena, menus, food, snake, HUD and effects
└── sounds/                   → music and sound effects
```

## 🧠 What I practiced

- **State pattern:** each screen is its own class with `enter()`, `update()` and `exit()`, and `update()` returns the next state
- **Factory pattern:** `FoodFactory` decides which food to create, and the rest of the game only knows it got a `Food`
- **Inheritance and abstract classes:** `Food` does what every food has in common, and each child says what's different
- **Tick-based game loop:** fixed update rate, with the snake moving on its own timer so speed can ramp up
- **OOP and encapsulation:** Position as plain data with `equals`/`hashCode`, enums carrying data, each class owning its own job
- **Collections:** `LinkedList` for the snake body, adding to the front and removing from the back
- **Cleaning up after myself:** deleting pictures from the screen vs clearing lists in memory, removing keyboard listeners between states
- **Listeners:** reacting to the keyboard and the mouse, and removing them when a screen closes
- **Java Sound API:** loading, looping and changing the volume of audio with `Clip`

## 🛣️ Roadmap

- [ ] Countdown ring on the golden maize
- [ ] Two hearts: the chilli pepper takes one, lose both and it's game over
- [ ] Saved highscores
- [ ] In-game sound effects
- [ ] Smooth (interpolated) movement instead of cell-by-cell steps
- [ ] Moving torches, spawn effects and a pause screen
- [ ] Runnable JAR on GitHub Releases

## 🙏 Credits

- **Code, game design & music:** Joel Araújo
- **Art:** generated with AI image tools, then cleaned up and resized for the game
- **Graphics library:** Code for All_ `simplegraphics`
