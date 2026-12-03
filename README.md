# Casino Lounge (Group 3)

Java OOP Final Project: Eduardo Castro, Macon Glass, Alex Martinez, Aldo Ozuna

A Java Swing app where you pick a casino minigame from a lobby and play it. Wins are tracked as a hi-score. The sketches and proposal are in [docs/](docs/).

## What the app should do

**Lobby**
- Title screen with a button for each game: Blackjack, Poker, Memory Match, Roulette
- Shows the hi-score (for example "Hi-Score: 5 wins (Blackjack)")
- When a game ends, it goes back to the lobby

**Blackjack**
- Shows the card you were dealt, your total and the dealer's total
- **Hit** draws a card. Going over 21 is a bust
- **Stand** lets the dealer play, then the totals are compared

**Poker** (simple rules)
- Shows your 2 cards, the community cards and the pot
- **Bet** (with an amount box), **Fold** and **Check** buttons

**Memory Match**
- Enter how many cards you want (must be even)
- The cards are shown face up, count down 3, 2, 1, then flip face down
- Click two cards to find a pair. The game ends after 2 wrong guesses

**Roulette**
- Bet on odd reds (1-35), even blacks (2-36), or only red / only black
- The wheel flashes random numbers from 1 to 36, then stops on the outcome
- Shows the outcome and whether you won

## OOP concepts we need to show

| Concept | Where it should show up |
|---|---|
| Classes and objects | Every game, card, deck, player and so on is its own class |
| Encapsulation | Private fields with getters/setters. Game logic is kept separate from the GUI code |
| Inheritance | Every game extends one shared parent class (for example `MiniGame`) |
| Polymorphism | The lobby treats every game as the parent type and calls the same methods on each |
| Abstraction | The shared parent is an abstract class or interface |
| Composition | For example, a Deck *has* Cards and a game *has* a Deck or a Wheel |

## Who's doing what

| Person | Part | Folder |
|---|---|---|
| Aldo | Blackjack | `src/games/blackjack/` |
| Macon | Poker + shared Card/Deck classes | `src/games/poker/`, `src/cards/` |
| Alex | Memory Match | `src/games/memorymatch/` |
| Eduardo | Roulette | `src/games/roulette/` |
| TBD | Lobby / title screen | `src/lobby/` |
| TBD | Hi-score tracking | `src/scores/` |

## To decide as a team (before coding much)

- [ ] The shared parent class: its name and the methods every game must have
- [ ] How a game tells the lobby it's finished
- [ ] How wins are counted: one overall score or one per game, saved to a file or not
- [ ] UML class diagram (goes in `docs/uml/`)

## Getting started

You need a JDK (Java 17 or newer) and Git. In VS Code, also install the "Extension Pack for Java".

### Installing Git

1. **Install it:**
   - **Windows:** download from [git-scm.com](https://git-scm.com/download/win) and run the installer (the default options are fine).
   - **Mac:** open Terminal and run `git --version`. If Git is missing, the Mac offers to install it.
   - **Linux:** `sudo apt install git` (Ubuntu) or `sudo pacman -S git` (Arch).
2. **Check it worked:** open a new terminal and run `git --version`.
3. **Tell Git who you are** (once per computer, using your GitHub email):
   ```bash
   git config --global user.name "Your Name"
   git config --global user.email "you@example.com"
   ```
4. **Get access:** make a [GitHub](https://github.com) account, and accept the collaborator invite email.
5. **Log in:** the first time you push, sign in to GitHub when asked. The easiest way is in VS Code: click the Accounts icon (bottom left) and choose "Sign in with GitHub".

### Getting the code

```bash
git clone https://github.com/Eddie2313/Final-Project-Java-OOP.git
cd Final-Project-Java-OOP
```

Put each class in the folder for its package. For example, `src/games/roulette/RouletteGame.java` starts with `package games.roulette;`.

To compile and run from the terminal (replace the last part with the class that has `main`):

```bash
javac -d out $(find src -name "*.java")
java -cp out games.roulette.RoulettePanel
```

## GitHub workflow

1. Get the latest code: `git checkout main` then `git pull`
2. Work on your own branch: `git checkout -b roulette` (use your game's name)
3. Commit often: `git add .` then `git commit -m "Add spin button"`
4. Push your branch: `git push -u origin roulette`
5. On GitHub, open a **Pull Request** into `main` and let the team know

Tips:
- Only change files in your own folder unless you've told the team
- Pull `main` often so you don't fall behind
- Never commit `.class` files (`.gitignore` already skips them)
