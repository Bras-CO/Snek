# 🐍 Snek: The Devlog

*A look inside my head while building a Snake game from scratch.*
*Updated as I go with all late nights, dumb bugs and "IT WORKS! BUT HOW??" moments included.*

---

## 📖 Table of contents

- [Prologue: The Plan](#-prologue-the-plan)
- [Chapter 1: A Square That Moves](#-chapter-1-a-square-that-moves)
- [Chapter 2: Temples and States](#-chapter-2-temples-and-states)
- [Chapter 3: The Flicker](#-chapter-3-the-flicker)
- [Chapter 4: The Snake Gets a Body](#-chapter-4-the-snake-gets-a-body)
- [Chapter 5: Death, Done Properly](#-chapter-5-death-done-properly)
- [Chapter 6: Christmas Eve Drop](#-chapter-6-christmas-eve-drop)
- [Intermission](#-intermission)
- [🧠 Learning Experiences](#-learning-experiences)
- [📊 Status Board](#-status-board)

---

## 🌱 Prologue: The Plan

I had just finished my first game, a console Rock, Paper, Scissors, and I wanted something with actual graphics. Something I could *see* move.

So: Snake. The Nokia one. Everyone knows it, the rules fit in one sentence, and it sounded easy.

*(It was not easy.)*

Before writing a single line of code, I wrote the whole thing out in a text file: every class, what it knows, what it does, and a build order:

1. Grid
2. Direction enum
3. A 1-block snake moving on its own
4. Wrap-around (no walls, go off one side and come back on the other)
5. Keyboard controls
6. Food
7. Grow when eating
8. Game over when the snake bites itself
9. My own music in the game

Also in that file, under future ideas: *"Make the snake head Big Shaq's head and make it shout his iconic noises after x eats in a row."* That one's still pending. 😂

---

## 🟩 Chapter 1: A Square That Moves
**Fri, 11 Dec**

1:36 AM, first push: Grid, Direction, Position, Snake, GameKeyboard, Game. A little block moving around a checkerboard and wrapping around the edges. All this had already been being worked on for a couple days before I finally created the repo.

Then I kept going. By 2:57 AM the food was spawning, respawning when eaten, and the snake was growing. First PR merged.

Of course, that evening I noticed eating food made the game lag, so: first bug fix of the project. Welcome to game dev.

**What was on my mind:** *"Position is just dumb data. It only knows where it is."* That idea carried the whole project. And if two Positions aren't `equal` when col and row match, the snake can never eat anything.

---

## 🏛️ Chapter 2: Temples and States
**Mon, 14 Dec**

Honestly? After my bootcamp group project (Windborne aka JetpackDuel), I almost scrapped Snek. It felt too small.

But I decided I wasn't leaving it until it was a real, playable game. So I went big instead:

- 🏛️ A new **Aztec temple arena** instead of a plain checkerboard
- 🍎 Food that never spawns in the corners
- 🧩 The beginning of a **State system**, so the menu, gameplay and game over screens can each be their own thing

The commit message just says *"Lots of changes."* It was a lot of changes.

---

## 👻 Chapter 3: The Flicker
**Wed, 16 Dec**

First job: food was spawning **on top of the snake**. I fixed it with a reroll loop: pick a spot, and if it's a corner or the snake is there, pick again. While building that I wrote a `while` where I needed an `if` and made my first infinite loop of the project. 🙃

Then the big moment: **real sprites.** No more rectangles. A real snake head.

And immediately... it flickered. Every single move.

Why? Every move I was **deleting the picture and creating a brand new one.** The screen would show *nothing* for a split second in between. That's the flicker.

I pushed it anyway, with the bug written right there in the commit message, because the next session was going to fix it.

---

## 🐍 Chapter 4: The Snake Gets a Body
**Fri, 18 Dec**, *the big one*

**3 AM:** fixed the flicker. Keep **one** head picture, *slide* it with `translate`, and just swap its image when the direction changes. Swap the image *before* moving it, so both happen in the same frame. Also: a `SnakeSprites` enum so each sprite knows its own file path.

**The evening session:**

- **7:54 PM: "Finally fixed game stuttering."** I rebuilt the game loop to tick every 16ms, with the snake moving on its own timer. It still stuttered on Linux. The fix ended up being one line: forcing the screen to sync after every update. Hours of thinking, one line of code. Classic.
- **8:26 PM:** the snake grows with the right body sprite.
- **9:23 PM: corners.** The trick was realising a corner is decided by *where you came from* and *where you're going*. You need **two** directions, the last one and the current one, not one.
- **9:40 PM: the tail.** *"Snake is now complete."* 🎉

Side quest: my first corner sprites didn't match the rest of the snake at all. Instead of patching it, I regenerated the **whole** snake sprite set so everything matched. Sometimes starting over might be faster than fixing.

---

## 💀 Chapter 5: Death, Done Properly
**Wed, 23 Dec**

**6 PM:** Self-collision. Loop through the body, skip the head, and if any piece equals the head, you're dead.

**7:12 PM: GameOverState.** I wanted the board to **freeze** under a Game Over overlay instead of going black. That meant thinking about *who cleans up what*:

- The game over screen keeps a reference to the old game
- It draws its overlay on top, and Esc restarts
- When it leaves, it deletes its overlay **and** tells the old game to clean up its snake, food and arena

Big lesson here: `list.clear()` does **not** remove pictures from the screen. It only forgets them. You have to `delete()` every picture first, *then* clear the list.

Two PRs merged in the same minute. Productive night.

---

## 🎄 Chapter 6: Christmas Eve Drop
**Thu, 24 Dec**, *1 AM to 2:30 AM*

**The menu.** A new menu screen with an arrow that moves between options and wraps around from bottom to top. About **1h15m** of work.

The best bug of the night: pressing Enter on Play worked... once. After that, the menu was *stuck* thinking Enter was pressed. I was resetting the flag on the line **after** the `return`, so that line never ran. Moving the reset to the top fixed it. Code after a `return` doesn't exist.

**The music.** This is where my two worlds met. I've been producing beats for years, so I took three of my instrumentals and **mixed them into one ~8-minute track in FL Studio**, so the transitions are seamless instead of hard cuts. Plus a separate menu theme.

I reused the SoundManager I wrote for Windborne, hit Run and got a **NullPointerException.**

I was *sure* the file path was wrong. It wasn't. I had **declared** the SoundManager in every state and never actually **created** one. Classic past 2am mistake 🤦‍♂️

The fix: create **one** SoundManager in `Game` and pass it from state to state (Menu → Playing → Game Over → Playing), so there's only ever one thing playing music.

**2:25 AM: "IT WORKS."** My own game, playing my own music. 🔊

---

## 🚧 Intermission

Snek is in a really good spot: menu, gameplay, game over, collision and music all work. It's a real playable game now.

So I'm pausing it to finish my bootcamp assignment (due **4 Jan**), and I'll come back for the polish.

*To be continued...*

---

## 🧠 Learning Experiences

*The walls I hit and how I got over them.*

| # | The wall 🧱 | What I thought | What was actually going on | What I took from it |
|---|---|---|---|---|
| 1 | Sprite flickered every move | "Sprites are just glitchy" | I deleted and re-created the picture every move, so the screen showed nothing for a split second | Keep **one** picture alive, then move it and swap its image |
| 2 | Movement stuttered on Linux | "My loop timing is wrong" | The loop was fine. Linux was buffering screen updates | Sometimes the problem is the platform, not your logic |
| 3 | Food spawned on the snake | "Just pick a random spot" | Random doesn't care where the snake is | Reroll until the spot is valid, and override `equals` + `hashCode` so `contains()` actually works |
| 4 | Infinite loop in the food code | "The loop is fine" | I wrote `while` where I meant `if` | Read loop conditions out loud: *"while this is true, keep going..."* |
| 5 | The snake could reverse into itself | "Just block the opposite key" | Pressing two keys fast between moves could still flip it | Check against the direction you **last moved**, not the last key pressed *(fix still pending)* |
| 6 | Corners looked wrong | "One direction is enough" | A corner depends on where you came from **and** where you're going | Track `lastDirection` **and** `currentDirection` |
| 7 | The tail pointed the wrong way | "Use the snake's direction" | The tail is one move behind, and it has its own direction | Keep a list of directions next to the list of positions |
| 8 | Old pictures stayed on screen | "`clear()` removes them" | `clear()` only empties the list. The pictures were still drawn | Screen and memory are separate: `delete()` first, then `clear()` |
| 9 | Only one arrow key worked | "I registered all the keys" | One keyboard event was being overwritten again and again | Every key needs its **own** event object |
| 10 | Game crashed on a state switch | "Returning `null` means do nothing" | The game loop tried to run the `null` state | `return this` means *stay here*. Never `return null` |
| 11 | Menu stuck after the first Enter | "I'm resetting the flag" | The reset line came after a `return`, so it never ran | Reset flags **first**, before any `return` |
| 12 | Things drawn in the wrong place | "Col 5 is at x = 5" | A grid cell isn't a pixel | Always convert with `colToX` / `rowToY` |
| 13 | Music threw an NPE | "The path is wrong" | The SoundManager was declared but never created | Declaring a variable ≠ creating an object. Check for `new` before checking paths |
| 14 | Lag after restarting | "Something's leaking in my code" | Profiling showed the loop got *faster* after restarts and nothing was left behind on screen | Measure before you blame your code *(still investigating)* |
| 15 | Audio too big for GitHub | "50MB is the limit" | 50MB only warns you. 100MB is the actual block | Know the real limits. Git LFS exists for big files |

### Patterns I actually understand now
- **State pattern:** each screen runs itself, and `update()` returns who's next
- **Game loop:** update → draw → sleep, at a fixed rate, with the snake on its own timer
- **Passing things down instead of making new ones:** one SoundManager and one game handed from state to state

---

## 📊 Status Board

### ✅ Done
- [x] Grid + wrap-around movement
- [x] Keyboard controls
- [x] Food (never on the snake, never in corners)
- [x] Growing + speed ramp-up
- [x] Full sprite snake: sliding head, body, corners, tail
- [x] Tick-based game loop + stutter fix
- [x] Self-collision → Game Over with a frozen board
- [x] Main menu (Play + Exit)
- [x] Original soundtrack + menu theme

### 🔜 Next
- [ ] Sound effects (Snek-specific, replacing the Windborne ones)
- [ ] Fix the double-tap reverse bug
- [ ] Score + highscores
- [ ] Sound / How to Play / Credits screens
- [ ] Smooth movement (interpolation), head first
- [ ] Clean-up pass + runnable JAR on GitHub Releases

### 💭 Someday
- [ ] The Big Shaq head 😂
