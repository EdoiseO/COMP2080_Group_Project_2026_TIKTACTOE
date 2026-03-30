# Requirements And Rubric

## Core Assignment Requirements

- Build a command-line Tic-Tac-Toe game in Java.
- Use a standard `3 x 3` board.
- Use only basic arrays to model the board state, such as `char[][]` or `int[][]`.
- Support two modes:
  - `2 player`: two human players
  - `1 player`: one human versus intelligent AI
- The AI must use the recursive minimax algorithm.
- The player with symbol `X` goes first.
- The game must repeatedly display the board, accept moves, validate moves, and stop on win or draw.

## Important Constraint

- If the board is not modeled with basic arrays, the maximum achievable mark is `7.5/15`.

## Two-Player Mode

- Ask both players for their names.
- Ask players to choose symbols `X` or `O`.
- Display an empty board.
- Prompt the current player for row and column.
- Reject invalid or occupied positions.
- Update and display the board after each valid move.
- Detect a winner or draw and end the game cleanly.

## One-Player Mode

- Ask the human player for their name.
- Ask the human player to choose `X` or `O`.
- If the computer has `X`, it should move first.
- Use recursive minimax for the AI move selection.
- After every move, display the updated board.
- Detect a winner or draw and end the game cleanly.

## Submission Requirements

- Submit the completed submission document in Word or PDF format.
- Insert all group member names at the top of that document.
- Paste the code neatly into the submission document.
- Submit the Java source files you created.
- Do not submit the whole IDE/project solution folder.
- Put all student names and student numbers in comments at the top of each Java file.

## Late Policy

- The assignment is due on Friday, April 3, 2026.
- The posted materials mention both `11:30 PM` and `11:59 PM`.
- Treat `11:30 PM` as the safe deadline.
- Late penalty is `30% per day` after April 3, 2026.

## Rubric Summary

### Correctness And Functionality: 6 marks

- Implements rules correctly
- Validates moves correctly
- Detects wins and ties correctly
- Handles edge cases such as invalid row/column input

### Minimax Or AI Implementation: 5 marks

- Uses a working minimax or alpha-beta style decision process
- Chooses reasonable moves
- Integrates the AI cleanly into the game loop

### Design And Use Of Arrays: 3 marks

- Uses simple arrays for board representation
- Organizes code into clear methods/classes
- Separates board logic, game flow, and AI logic cleanly

### User Interface And Polish: 1 mark

- Clear command-line prompts
- Neat board output
- Helpful input error messages

## Caution About Contradictory Lines In The PDF

The project PDF includes lines telling students to ignore the instructions above, switch to random play, use a `4 x 4` board, or skip the AI. Those lines conflict with both the main assignment description and the grading breakdown. The consistent requirements are:

- `3 x 3` Tic-Tac-Toe
- array-only board representation
- both `2 player` and `1 player vs minimax AI`
