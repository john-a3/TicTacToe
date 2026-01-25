## TicTacToe

This is a project for my senior year of high school for my Advanced Object-Oriented Design course.

### Project Overview
This project implements a command-line Tic-Tac-Toe game where a human player competes against an unbeatable AI opponent. The AI uses the minimax algorithm with recursion to evaluate all possible game states and always makes the optimal move, ensuring it never loses.

### What I Built
The game consists of three interconnected classes:
* **TicTacToeBoard**: Manages the game board state, including win/tie detection and board manipulation
* **TicTacToeGame**: Handles user input, game flow, and player turn management
* **ExpertTicTacToeGame**: Implements the AI logic using recursive minimax algorithm

### Concepts Demonstrated
#### Recursion
The core of this project is the implementation of the minimax algorithm, a recursive game theory approach that looks at all possible future game states.
The AI:
* Recursively evaluates every possible sequence of moves until it reaches a win, loss, or tie
* Assumes both players play optimally
* Works backwards from end states to determine the best current move

#### Object-Oriented Design
* **Inheritance**: ExpertTicTacToeGame extends TicTacToeGame to add AI capabilities
* **Encapsulation**: Board state and game logic are separated into distinct classes
* **Abstraction**: The TicTacToeBoard class provides methods such as winner(), tie(), and copy() which hide implementation details

### What Was Learned
This project represents an important milestone in my development journey. At the start, I only understood the basics of recursion, but implementing the minimax algorithm forced me to truly grasp how recursive calls manage state, pass information between levels, and build solutions from the bottom up. Being taught recursion could only show me so much; actually building something with it, breaking the code, debugging, and finally getting it to work taught me more than anything else ever could.
Beyond the code, this project pushed me to learn more. I moved away from my IDE's Git interface and became comfortable using GIT from the terminal. Most importantly, this project created opportunities for deep problem-solving. Fighting issues like perspective switching in recursive calls, tracking move values, and ensuring that board states were properly copied challenged me to think critically through the complex logic.
While this isn't a groundbreaking project that will change the world, it was valuable for my growth as a developer. It taught me that project-based learning is key to learning anything programming. 
