# Tic Tac Toe (Java)
A console-based Tic Tac Toe game built in Java using object-oriented design principles, with support for a human player and a bot player.

## Features
- Console-based gameplay
- 3x3 board support
- Human player vs Bot
- Move validation
- Win detection using strategy pattern
- Draw detection
- Custom exceptions for invalid input and game setup

## Project Structure
```text
src/
├── TicTacToeMain.java
└── tictactoe/
    ├── controller/
    │   └── GameController.java
    ├── exception/
    │   ├── InvalidDimentionException.java
    │   ├── InvalidPlayerCountException.java
    │   └── InvalidSymbolCountException.java
    ├── factory/
    │   └── BotPlayingFactory.java
    ├── models/
    │   ├── Board.java
    │   ├── Bot.java
    │   ├── Cell.java
    │   ├── Game.java
    │   ├── Move.java
    │   ├── Player.java
    │   ├── Symbol.java
    │   └── constants/
    │       ├── BotDifficultyLevel.java
    │       ├── CellState.java
    │       ├── GameState.java
    │       └── Playertype.java
    └── strategy/
        ├── botplayingstrategy/
        │   ├── BotplayingStrategy.java
        │   ├── EasyStrategy.java
        │   ├── HardStrategy.java
        │   └── MediumStrategy.java
        └── gamewinningstrategy/
            ├── ColumnWinningStrategy.java
            ├── DiagonalWinningStrategy.java
            ├── GameWinningStrategy.java
            └── RowWinningStrategy.java

## How It Works
TicTacToeMain starts the game and runs the main loop.
GameController handles game actions like starting the game, showing the board, and making moves.
Game stores the board, players, moves, winner, and game state.
Board manages the grid and prints it on the console.
Player asks the user for row and column input.
Bot uses a strategy from BotPlayingFactory to decide its move.
Winning is checked using strategy classes:
RowWinningStrategy
ColumnWinningStrategy
DiagonalWinningStrategy

## Current Rules
The board size is currently fixed to 3x3
The game expects exactly 2 players
One player can be a BOT
Only one bot is allowed
Symbols must be unique for each player
Bot Difficulty
The project includes these bot difficulty levels:
EASY → implemented
MEDIUM → placeholder
HARD → placeholder
Currently, the EasyStrategy selects the first available empty cell.

## How to Run
## Prerequisites
Java 9 or later
IntelliJ IDEA, Eclipse, or any Java IDE
Run from IDE
Open the project in your IDE
Run TicTacToeMain.java
Enter move coordinates when prompted

## Sample Setup in TicTacToeMain.java :
Player p1 = new Player(1, "Manas", Playertype.HUMAN, new Symbol('0'));
Bot bot = new Bot(2, "Bot", Playertype.BOT, new Symbol('X'), BotDifficultyLevel.EASY);
List<Player> players = new ArrayList<>();
players.add(p1);
players.add(bot);
Game game = gameController.startGame(3, players);

## Sample Gameplay

<img width="1823" height="301" alt="tic-tac-toe" src="https://github.com/user-attachments/assets/84509b1f-122b-4a76-8b50-1cd99e6698aa" />
<img width="1874" height="336" alt="tic tac toe_2" src="https://github.com/user-attachments/assets/d2080d6b-f843-4df7-958c-1fba33a170f7" />

## Board Symbols
The board currently prints the symbols entered for each player.
Example:
0
X
You can change these symbols in TicTacToeMain.java when creating players.

## Game State
The game can be in one of these states:
INPROGRESS
DRAW
END

## Validation
The game validates:
Board dimension
Player count
Symbol uniqueness
Bot count
Cell availability before placing a move

## Known Limitations
Board size is currently restricted to 3x3
MediumStrategy and HardStrategy are not implemented yet
Bot move logic is currently very simple in EasyStrategy
Input is console-based only

## Future Improvements
Support for variable board sizes
Implement MediumStrategy and HardStrategy
Better bot AI
GUI version
Replay / restart game option
Score tracking








Author
Manas Mishra 






