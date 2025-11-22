# Mind Game (Guess Colours)

A mind game, where a human player competes against an Artificial Intelligence (AI) called HAL-9000 in a colour-based guessing game. This is a game of chance, but also a game of psychology! The AI will try to guess the player’s next colour.

**Game Rules**

Each round, both the human and the AI must:

- Select a colour to play.
- Make a guess about the opponent’s chosen colour.

**Scoring System**

- +1 point for each correct guess.
- +2 bonus points if:
  - The correct guess matches the Power Colour
  - The round number is a multiple of 3.

The Power Colour is a randomly selected colour that is assigned every third round. Importantly, neither the human player nor the AI knows what the Power Colour will be before choosing their colours for that round.

The game ends after a predefined number of rounds, and the winner is the player with the highest total score.

**AI Difficulty Levels**

The AI’s behavior adapts based on the selected difficulty (Uses Factory design pattern):

- EASY: Chooses and guesses completely at random.
  - Strategy design pattern: Random
- MEDIUM: Starts randomly, then switches to a strategy from round 2 onward.
  - Strategy design pattern: Avoid Last
- HARD: Starts randomly, then adapts based on the win/loss history of previous rounds.
  - Strategy design pattern: Least Used

The game is run in the terminal using the following commands:
<img width="1224" height="209" alt="image" src="https://github.com/user-attachments/assets/a4ebc3bf-f590-4577-ab3f-bff0d8b4d686" />


# Command to run:
To run the system use the following command:

For Unix/Mac OS:
- './mvnw compile exec:java@run' 

For Windows:
- '.\mvnw.cmd compile exec:java@run' 
