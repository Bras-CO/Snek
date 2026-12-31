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
- [Chapter 7: So Much for the Intermission](#-chapter-7-so-much-for-the-intermission)
- [Chapter 8: Click Me!](#-chapter-8-click-me)
- [Chapter 9: The Food Factory](#-chapter-9-the-food-factory)
- [Chapter 10: Racing the Clock](#-chapter-10-racing-the-clock)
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

## 🌙 Chapter 7: So Much for the Intermission
**Sat, 26 Dec**, *1:45 AM to 4 AM*

I said I was pausing Snek. That lasted two days.

**The ghost corner.** Every now and then, a corner would just go missing and the tail would point the wrong way. Only *sometimes*, which is the worst kind of bug.

It turned out to be my first **race condition**. Key presses run on a different thread from the game loop, so if I pressed a key at the exact moment the snake was moving, the direction changed *halfway through the move*. The snake went down but wrote "right" in its diary. The fix: copy the direction once at the start of `move()` and only use that copy.

**InfoState.** One class that shows a picture and goes back with Esc. Give it a different image and it's a different screen, so Highscores and How to Play both came out of the same class.

Two bugs came with it:

- 🎶 The menu song restarted every time I came back. Now it checks if the song is already playing first
- 👻 The "Press ESC" picture was never deleted. I couldn't even see it, because the next screen was covering it, but the copies kept piling up underneath

**SoundSettingsState.** The big one of the night: its own screen, with an arrow to pick Music or Effects, and left and right to change the volume. The menus also got their own sounds for selecting, confirming and going back.

It's not merged yet. The review caught two things: a missing `.png` in a file path, and my volume bars being drawn on top of the gold frame.

**What I'm proud of:** I asked for less help tonight and wrote most of it myself. I had already built similar classes, and I had my sound settings from Windborne as a reference, but that's kind of the point. The things I struggled with before are now things I can reuse.

**The ideas.** I was already on my way to bed when they started coming. The game keeps growing! 🌱

*Coming soon:*

- 🐢 **Slow the game down** a little bit
- 🏭 **New foods, built with the Factory pattern**, that spawn every once in a while. The good one multiplies your points. The bad one was going to take a chunk off the snake's body, but that didn't really make sense, so...
- ❤️❤️ **Hearts!** Every bad food takes one away. I started with 3, then figured 2 is enough. Lose both and it's game over
- 🏆 **A real score**, with points for every food and highscores that actually get saved
- 🧹 **Enums for all my file paths**, because I'm tired of copy-pasting them

*Further down the road:*

- 🏛️ **A shrinking arena:** after a certain amount of points, the arena gets smaller
- 🎤 **Big Shaq voicelines** when you eat, maybe even with sound combos. His head doesn't fit the theme at all, but his voice? Maybe 🤣

But first, the bootcamp assignment. For real this time. 😅

---

## 🖱️ Chapter 8: Click Me!
**Mon, 28 Dec**, *1:20 AM to 3:35 AM*

The assignment is done, a week early, so I came back with zero guilt: **Snek time!**

**The curse of the missing `.png`.** First job: finish the Sounds screen. I moved the volume bars inside the gold frame, wrote "fix ESC overlay path" in the commit, pushed it... and never fixed the path. It took a second commit, called *"Overlay fixed fr now"*. This time it was. The Sounds screen is finally in the game.

**The enums.** That missing `.png` is exactly why I wanted these. The same paths were typed out in class after class, so one of them was bound to be wrong. Now every image lives in `ImagePaths` and every sound in `SoundPaths`.

The best part is the small one. Every sound also knows if it's an effect or music, so the `SoundManager` just loops through the enum and loads all the effects by itself. A new sound effect is now **one line**.

**The credits.** I got a pixel version of me, earring and hoodie included, standing in the middle of an Aztec temple. 😂 Under it there's my GitHub and a little hand saying *"Click Me!"*

Which means it had to actually be clickable, and I had never used the mouse in code before.

It works a lot like the keyboard: you tell it who's listening, and it calls you when something happens. The hard part was knowing if the click was **inside the box**. I had one `if` for the x that printed `here`, and another for the y that printed `also here`, and it kept saying `here` when I was nowhere near the button.

Each `if` was only answering half the question. The x alone is a tall strip across the whole screen, and the y alone is a wide one. The button is only where they **cross**. So: one `if`, four checks, all joined with `&&`.

Now you click it and my GitHub opens in your browser. 🎉

**The art drop.** Then I went a bit crazy with new images: hearts, a score plaque, a golden maize with a countdown ring around it, +1 and +3 popups, a pause panel, a red flash for when you get hurt, and even torches that move.

None of it is in the game yet. But I can see where this is going, and I can't wait. 🌽

*To be continued...*

---

## 🌽 Chapter 9: The Food Factory
**Tue, 29 Dec**, *1:33 AM to 4:35 AM*

Proud, in the zone, and having fun. That was the whole night.

**Warm-up.** The snake's top speed went from 20 cells a second to 10, so long games are actually playable now. Then I organized the whole project into packages, because everything was sitting in one big pile.

**The score.** I came up with the counting myself: keep track of how many times the snake eats, check it early, and every 10th food pays double.

My first version had a small problem, though. I wasn't properly thinking about it yet, I was just trying to lay down my idea, and it **multiplied the whole score** every time I ate. By the 11th cacao, I would've had **-1,474,836,480 points**. 💀 An `int` can only count so high before it flips to negative.

Now the food's points get multiplied, not the total.

**The plaque.** Next, a gold score plaque up in the corner. It gave me trouble twice. First it was `null`, and I knew why as soon as I checked the logs: I never instantiated the HUD. Then it showed up, but stayed on `00000000` while I was eating, because I only told it the score **once**, when the game started. The plaque doesn't watch the score. Every time the points change, I have to tell it.

**Inheritance.** This is the one I'm most proud of. I could've done the foods with just an enum, but I wanted inheritance, to practice it and because it made more sense to me. So `Food` became **abstract**, and `Cacao`, `GoldenMaize` and `RedPill` are its children. I hadn't used `super` in a good while!

**The factory.** To me, a factory was the place where the actual things get created, in this case the food. That's right, but I got a bit lost on the way: *"doesn't FoodFactory need to extend Food?"* Nope. A maize **is a** food. A bakery isn't bread.

Now the game just says "give me a food" and has no idea which one it's getting. And every time you eat, the factory rolls the dice:

- 🌽 20% chance of a **golden maize**: +500 points
- 🔴 15% chance of a **red pill**: -200 points
- And the rest of the time, nothing

**The best moment:** finally seeing the different foods spawn, and watching the score go up. 🔥

**On doing it alone:** if 1 is my first nights on Snek and 10 is a different person, tonight I'm an **8**.

Next up: the maize timer, hearts, saved highscores, moving torches, sound effects... I want all of it.

*To be continued...*

---

## ⏰ Chapter 10: Racing the Clock
**Thu, 31 Dec**, *1:27 AM to 3:40 AM*

The mission: special food that disappears if you don't eat it in time. Frustrating while I was stuck, and just pure relief when it finally worked, if I'm keeping it a buck. 😅

**The plan I got right.** Each food carries its own timer, and each one decides how long it lasts. That idea was there from the start and it never changed.

**The part I didn't.** I couldn't get the counting to work. First I counted ticks, and got stuck because nothing was actually doing the counting. Then I took the time the food was born and added 1 to it, waiting for it to match how long the food lasts. That number was in the **trillions**, and I was waiting for it to be 6000. 💀

Two things made it click: writing it wrong a few times, and looking at `snakeLastMove`. I had already built a timer in this game! The snake doesn't count anything. It remembers **when** it last moved, then checks the clock again to see how long ago that was.

The food does the same now: the time it is, minus the time it was born.

**Then it crashed.** I read the error and knew `specialFood` was `null`, but I couldn't figure out *why*, so I tried moving the `if` further down. Same crash. Turns out the `null` wasn't a mistake. Most of the time there's just no special food out there, and I have to check for that **before** I ask it anything.

**Balancing.** I played up to around 15,000 points, for science, and changed the numbers:

- 🌽 Golden maize: 25% chance, gone in **5 seconds**
- 🌶️ The bad one: 20% chance, gone in **7.5 seconds**

**No more sharing a tile.** Special food could land on top of the cacao. The first idea was to make another list for it, but I already have so many lists. There had to be a simpler way. And there was: one `if` after they spawn. If they're on the same tile, the special one goes away and the factory rolls again.

I also typed `&` instead of `&&` in that `if`, which would've crashed the game. I call that one 3:30 AM syndrome.

**The new food.** This is what I'm most proud of tonight. The cacao and the maize got new art, and the red pill is gone. It's a **chilli pepper** now. 🌶️

It just makes sense with the Aztec theme. Cacao, maize and chilli were all a big part of their culture, and in the myths, it's the feathered serpent who brings maize to the people. So a snake chasing corn around a temple fits better than I thought. 🐍

**On doing it alone:** tonight was a **6.5**.

Next up: the countdown ring on the maize. And I want to **record my own sounds** for the game, like the snake eating, and maybe a slither that plays every once in a while, so you really feel it moving.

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
| 5 | The snake could reverse into itself | "Just block the opposite key" | Pressing two keys fast between moves could still flip it | Check against the direction you **last moved**, not the last key pressed |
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
| 16 | Corners went missing, but only sometimes | "It's random" | A key press changed the direction in the middle of `move()`, because input runs on another thread | Copy the value **once** at the start and use the copy until the end |
| 17 | The menu song kept restarting | "Entering the menu starts the song" | It was still playing, and I was starting it again on top | Check if it's already playing before you play it |
| 18 | Invisible overlays piling up | "Nothing's left on screen" | The picture was a local variable in `enter()`, so `exit()` couldn't reach it to delete it | If `exit()` has to clean it up, it needs to be a **field** |
| 19 | Couldn't check for Esc inside `update()` | "I'll just read the key there" | The key event only exists inside `keyPressed` | `keyPressed` flips a flag, `update()` reads it |
| 20 | Fixed a path in the commit message, but not in the code | "Done, push it" | I changed everything else and missed that one line | Run it and **look** before pushing, and read the diff |
| 21 | The same path typed out in 3 different classes | "Copy, paste, done" | Every copy is one more chance to get it wrong | Write it **once** in an enum and use it everywhere |
| 22 | The button reacted to clicks far away from it | "One `if` for x, one for y" | Each `if` only checked half of the box | All four sides have to be true **at the same time**: one `if` with `&&` |
| 23 | Clicks landed lower than they should | "The mouse uses the same coordinates as my pictures" | The mouse counts from the top of the window, title bar included | Leave some room for it when checking the y |
| 24 | Opening a browser could crash the game | "Every computer can do this" | Not every system supports Java's `Desktop` | Ask first with `isDesktopSupported()` |
| 25 | The score exploded and then went negative | "I'm just laying down the idea" | I was multiplying the whole total, and an `int` flips to negative when it gets too big | Multiply what the **food** is worth, then add it |
| 26 | The plaque stayed on zero while I was eating | "I didn't instantiate the HUD" | That was the first bug. After fixing it, I was only updating it once, in `enter()` | Drawing something doesn't make it watch your data. Tell it every time it changes |
| 27 | Mixed up the factory and the food | "Doesn't `FoodFactory` need to extend `Food`?" | A factory makes food, it isn't one | Only extend when one thing **is a** kind of the other |
| 28 | The special food got mixed up with the normal one | "Pass it from one variable to the other" | The cacao ended up in the wrong variable, and the other one could be `null` and crash the game | Two different things, two variables that never touch each other |
| 29 | The score could still go below zero | "If it's below 0, set it to 0" | I was checking **before** adding the points | Change the value first, check it after |
| 30 | The food timer never ran out | "Add 1 every time and wait until it matches" | The time it was born isn't a counter, it's a moment on the clock | Remember **when** it started, then do *now* minus *then* |
| 31 | Waiting for an exact time with `==` | "It'll get to 6000 at some point" | The game only checks every so often, so it can jump right over that number | Use `>=` for anything that has to do with time |
| 32 | The game crashed asking the special food if it had expired | "It's `null` at a point where it shouldn't be" | It's `null` most of the time, and that's normal | Don't fight the `null`, check for it **first** |
| 33 | One `&` instead of two | Nothing, it was 3:30 AM | `&` always checks both sides, so my `null` check wasn't protecting anything | `&&` stops as soon as the first part is false |

### Patterns I actually understand now
- **State pattern:** each screen runs itself, and `update()` returns who's next
- **Game loop:** update → draw → sleep, at a fixed rate, with the snake on its own timer
- **Passing things down instead of making new ones:** one SoundManager and one game handed from state to state
- **Enums that carry data:** each constant knows its own path, and looping through `values()` does the boring work for me
- **Listeners:** the keyboard and the mouse work the same way, I say what I care about and they call me
- **Inheritance:** the parent does what every food has in common, and each child only says what's different
- **Factory pattern:** one class decides what gets created, and the rest of the game doesn't need to know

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
- [x] Double-tap reverse bug fixed
- [x] Mid-move turning bug fixed (missing corners + wrong tail)
- [x] How to Play screen + Highscores screen (empty for now)
- [x] Menu music keeps playing between screens
- [x] Sounds screen with music and effects volume
- [x] Menu sound effects
- [x] All image and sound paths moved into enums
- [x] Credits screen with a clickable GitHub button
- [x] Slower top speed
- [x] Project organized into packages
- [x] Score, with double points on every 10th food
- [x] Score plaque
- [x] Food factory with inheritance: cacao, golden maize and chilli pepper *(RIP red pill)*
- [x] Special food disappears if you don't eat it in time
- [x] Special food never shares a tile with the cacao
- [x] New food art

### 🔜 Next
- [ ] ⏱️ Countdown ring on the maize
- [ ] ❤️❤️ Two hearts: the chilli pepper takes one, lose both and it's game over
- [ ] Saved highscores on the Highscores screen, with a New High Score panel
- [ ] In-game sound effects, recorded by me: eating, a slither every once in a while...
- [ ] Smooth movement (interpolation), head first
- [ ] Polish: moving torches, spawn sparkles, floating x2 and x5, red flash when hurt, pause
- [ ] Runnable JAR on GitHub Releases

### 💭 Someday
- [ ] The arena gets smaller after a certain amount of points
- [ ] Big Shaq voicelines when you eat food, with sound combos 🤣

### 🪦 Probably Never
- [ ] The Big Shaq head 😂 *(doesn't fit the theme at all)*
