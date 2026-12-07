# JavaFinal
Group: Alex Frieders, Treyvon Pearson, Alex Kaulfuss, Charlie Sanchez

## Murderous Puzzles 
   Murderous Puzzles is a text-based horror escape room game developed by the Team Yo gurt. The game has storytelling,    mathematical challenges, logical reasoning, and word puzzles. 

## Puzzles 
  - Number Check
  - Hangman
  - Logic Grid
  - Mathmatics
  - Knights and Knaves
at the end of each puzzle an item is given which contains a clue to the final escape code. 
## Use Documentation -- How to Play:
To play the game Download or clone the GitHub repository
1. Open the project in a java IDE
2. compile the java source files
3. Run the main file GameRunner.java
4. Enter a username
5. Start the game or resume a saved game
6. Complete all five of the puzzles and then decipher the final escape code.
## Game Features 
  - Collectible Items
  - Multiple Story Endings
  - Puzzle hints
  - Saved Progress and checkpoints
## Project Architecture
   - The project itself uses object-oriented programming across multiple files. An abstract class and interface is also          used in the program to organize the puzzles and their functionality.
   - The interface is used to add hints for puzzles
   - A method called checkAnswer(String answer); is made in the abstract puzzle class. All subclasses that is a subclass of    puzzle uses it; each puzzle has it's own implementation regarding the puzzle's specific neeeds. 
## Classes 
  - GameRunner -- the main class of the game handles game progression
  - GameHelper -- helps with gameplay and puzzle management
  - Checkpoint -- Saves and loads player's progress
  - Puzzle -- An abstract superclass for all the puzzles
  - Hintable -- interface for puzzle hints
  - Items -- collectible items at the end of each puzzle and the escape clues
  - Story -- collection of narration for the game
  - NumberChecker -- Puzzle #1 Numerical Deduction 
  - Hangman -- Puzzle #2 word guessing
  - Logic Grid -- Puzzle #3 Logical Reasoning
  - Mathematics - -Puzzle #4 mathematical questioning 
  - Knights and Knaves Puzzle -- #5 Truths-and-a-Lie.
