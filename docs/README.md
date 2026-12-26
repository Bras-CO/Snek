# 🐍 Snek

A Snake game built from scratch in **Java 17**, inspired by the old Nokia phones and set in an Aztec temple, with an original soundtrack.

Made by **Joel Araújo** during the Code for All_ Software Engineering & AI bootcamp, as a practice project to get better at Java, OOP and game loops.

> Want the story behind it? Read **[PROGRESS.md](PROGRESS.md)**: every bug, breakthrough and "IT WORKS" moment, in order.

---

## ✨ Features

- 🎮 Smooth tick-based game loop (~60 updates per second)
- 🐍 Sprite-based snake with a sliding head, proper corners and a tail that follows the body
- 🌀 No walls: go off one side and you come back on the other
- 🍎 Food that never spawns on the snake or in the corners
- ⚡ Speed goes up as the snake grows
- 💀 Game over when you bite yourself: the board freezes under a Game Over overlay
- 📜 Main menu with an animated selector arrow
- 🎶 Original menu theme and an ~8-minute in-game soundtrack, produced by me in FL Studio

## 🕹️ Controls

| Key | Action |
|---|---|
| ⬆️ ⬇️ ⬅️ ➡️ | Move the snake / move through the menu |
| Enter | Select a menu option |
| Esc | Restart after Game Over |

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
├── Main.java            → entry point
├── Game.java            → the game loop + state switching
├── Snake.java           → movement, growing, sprites, self-collision
├── Food.java            → spawning and respawning food
├── Position.java        → a cell on the grid (col, row)
├── Direction.java       → UP / DOWN / LEFT / RIGHT + their keys
├── SnakeSprites.java    → every snake sprite and its file path
├── GameKeyboard.java    → arrow-key input for gameplay
├── states/
│   ├── State.java       → enter / update / exit contract
│   ├── MenuState.java
│   ├── PlayingState.java
│   └── GameOverState.java
└── ui/
    ├── Grid.java        → the 28×14 board and cell → pixel math
    └── SoundManager.java→ music and sound effects
resources/
├── images/              → arena, menu, overlays and snake sprites
└── sounds/music/        → menu theme + gameplay soundtrack
```

## 🧠 What I practiced

- **State pattern:** each screen (menu, playing, game over) is its own class with `enter()`, `update()` and `exit()`, and `update()` returns the next state
- **Tick-based game loop:** fixed update rate, with the snake moving on its own timer so speed can ramp up
- **OOP and encapsulation:** Position as plain data with `equals`/`hashCode`, enums carrying data, each class owning its own job
- **Collections:** `LinkedList` for the snake body, adding to the front and removing from the back
- **Cleaning up after myself:** deleting pictures from the screen vs clearing lists in memory, removing keyboard listeners between states
- **Java Sound API:** loading and looping audio with `Clip`

## 🛣️ Roadmap

- [ ] Sound effects (eating, game over, menu clicks)
- [ ] Score + highscores
- [ ] Sound, How to Play and Credits screens
- [ ] Smooth (interpolated) movement instead of cell-by-cell steps
- [ ] Runnable JAR on GitHub Releases

## 🙏 Credits

- **Code, game design & music:** Joel Araújo
- **Snake sprites & art:** generated with AI image tools, then cleaned up and resized for the game
- **Graphics library:** Code for All_ `simplegraphics`
