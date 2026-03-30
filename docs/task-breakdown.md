# Suggested Group Task Breakdown

This breakdown is for coordination only. It does not assign implementation details or write the solution.

## Recommended Workstreams

### 1. Rules And Board Logic

Owner suggestion: 1 person

- Define board representation using `char[][]` or `int[][]`
- Handle move validation
- Check rows, columns, and diagonals for wins
- Detect draw state
- Keep this logic independent from user input code

### 2. Game Flow And User Input

Owner suggestion: 1 person

- Build the command-line menu
- Handle mode selection
- Prompt for names and symbols
- Prompt for row and column input
- Handle invalid input and re-prompt cleanly

### 3. AI Logic

Owner suggestion: 1 person

- Implement recursive minimax
- Evaluate terminal states: win, loss, draw
- Connect the AI move choice to the one-player game loop
- Test that the AI blocks losses and takes winning moves

### 4. Testing And Submission Packaging

Owner suggestion: 1 person

- Run manual tests for both modes
- Verify edge cases and error handling
- Prepare the final submission document
- Confirm names and student IDs appear in every Java file
- Make sure only the created Java source files are submitted

## Suggested Team Process

### Phase 1: Agree On Design

- Decide on file names and class responsibilities before coding
- Keep the board as a simple array-based model
- Agree on method names so work can merge cleanly

### Phase 2: Work In Parallel

- One person focuses on board and rule checking
- One person focuses on user interaction and game flow
- One person focuses on minimax
- One person handles testing and final assembly

### Phase 3: Integration

- Merge the board logic first
- Merge the two-player loop next
- Integrate AI last
- Test after each merge

## Suggested Minimal File Plan

- `TicTacToeApp.java`: entry point
- `TicTacToeGame.java`: game loop and mode control
- `Board.java`: board state and win/draw checks
- `MinimaxAI.java`: AI logic
- optional helper class for input/player data if the group wants it

## Suggested Review Checklist

- Is the board represented with a basic array only?
- Does `X` always go first?
- Does the game reject invalid or occupied moves?
- Are wins detected in rows, columns, and diagonals?
- Is draw detection correct?
- Does the AI use recursive minimax rather than random choice?
- Are prompts and board display clear enough for the marker?
- Are the files ready for submission format requirements?
