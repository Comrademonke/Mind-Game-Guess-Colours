package nz.ac.auckland.se281.engine;

import java.util.ArrayList;
import nz.ac.auckland.se281.Main.Difficulty;
import nz.ac.auckland.se281.cli.MessageCli;
import nz.ac.auckland.se281.cli.Utils;
import nz.ac.auckland.se281.model.Colour;

public class Game {
  public static String AI_NAME = "HAL-9000";
  private int numRounds;
  private int currentRound = 0;
  private String namePlayer;
  private AiBot ai;
  private Difficulty difficulty;
  private ArrayList<Colour> coloursChosen = new ArrayList<>();
  private AiStrategy currentStrategy = new RandomStrategy();
  private boolean aiWinLastRound = false;
  private boolean gameStarted = false;
  private int playerGameTotalPoints = 0;
  private int aiGameTotalPoints = 0;

  public void newGame(Difficulty difficulty, int numRounds, String[] options) {
    this.numRounds = numRounds;
    this.namePlayer = options[0];
    this.difficulty = difficulty;
    this.ai = AiFactory.createAi(difficulty);
    this.gameStarted = true;
    this.playerGameTotalPoints = 0;
    this.aiGameTotalPoints = 0;
    this.currentRound = 0;
    coloursChosen.clear();

    // Prints welcome message
    MessageCli.WELCOME_PLAYER.printMessage(namePlayer);
  }

  public void play() {
    // if game has not started or game has ended
    if (numRounds == 0 || numRounds == currentRound) {
      MessageCli.GAME_NOT_STARTED.printMessage();
      return;
    }

    // Prints the starting round
    currentRound++;
    MessageCli.START_ROUND.printMessage(currentRound, numRounds);

    Colour colourChoose = null;
    Colour colourGuess = null;

    MessageCli.ASK_HUMAN_INPUT.printMessage();

    // Loops until player has inputted valid colours
    while (colourChoose == null || colourGuess == null) {
      String playerInput = Utils.scanner.nextLine();

      // Split the input into two colours one for playing and the other for guessing
      String[] coloursChosen;
      coloursChosen = playerInput.trim().replaceAll("\\s{2,}", " ").split(" ");

      // Checks for 2 inputs
      if (coloursChosen.length != 2) {
        MessageCli.INVALID_HUMAN_INPUT.printMessage();
        MessageCli.ASK_HUMAN_INPUT.printMessage();
        continue;
      }

      colourChoose = Colour.fromInput(coloursChosen[0]);
      colourGuess = Colour.fromInput(coloursChosen[1]);

      // Checks for valid colour inputs
      if (colourChoose == null || colourGuess == null) {
        MessageCli.INVALID_HUMAN_INPUT.printMessage();
        MessageCli.ASK_HUMAN_INPUT.printMessage();
      }
    }

    // Ai switches strategy from round 2 onwards if set to medium difficulty
    if (currentRound > 1 && difficulty.equals(Difficulty.MEDIUM)) {
      currentStrategy = new AvoidLastStrategy();
      ai.setStrategy(currentStrategy);
    }

    // Ai switches strategy from round 3 onwards
    if (currentRound == 3 && difficulty.equals(Difficulty.HARD)) {
      currentStrategy = new LeastUsedStrategy();
      ai.setStrategy(currentStrategy);
      // Ai should dynamically switch between least used and avoid last strategy
    } else if (currentRound > 3 && difficulty.equals(Difficulty.HARD)) {
      if (!aiWinLastRound) {
        if (currentStrategy instanceof AvoidLastStrategy) {
          currentStrategy = new LeastUsedStrategy();
        } else {
          currentStrategy = new AvoidLastStrategy();
        }
        ai.setStrategy(currentStrategy);
      }
    }

    // Ai chooses and guesses a colour
    Colour aiColourChoose = ai.aiColourChoose();
    Colour aiColourGuess = ai.aiColourGuess(coloursChosen);

    // Add the colours chosen by player to an ArrayList
    coloursChosen.add(colourChoose);

    MessageCli.PRINT_INFO_MOVE.printMessage(namePlayer, colourChoose, colourGuess);
    MessageCli.PRINT_INFO_MOVE.printMessage(AI_NAME, aiColourChoose, aiColourGuess);

    int aiPoints = 0;
    int playerPoints = 0;

    // Gets random colour and sets it as the power colour every 3 rounds
    if (currentRound % 3 == 0) {
      Colour powerColour = Colour.getRandomColourForPowerColour();
      MessageCli.PRINT_POWER_COLOUR.printMessage(powerColour);

      // adds 2 bonus points if the power colour is guessed correctly
      if (powerColour.equals(aiColourGuess) && colourChoose.equals(aiColourGuess)) {
        aiPoints += 2;
        aiGameTotalPoints += 2;
      }
      if (powerColour.equals(colourGuess) && aiColourChoose.equals(colourGuess)) {
        playerPoints += 2;
        playerGameTotalPoints += 2;
      }
    }

    aiWinLastRound = false;

    // ai gets points if its guess matches the player's colour choice
    if (colourChoose.equals(aiColourGuess)) {
      aiPoints++;
      aiGameTotalPoints++;
      aiWinLastRound = true;
    }
    if (aiColourChoose.equals(colourGuess)) {
      playerPoints++;
      playerGameTotalPoints++;
    }

    MessageCli.PRINT_OUTCOME_ROUND.printMessage(namePlayer, playerPoints);
    MessageCli.PRINT_OUTCOME_ROUND.printMessage(AI_NAME, aiPoints);

    // Prints game ending and the winner of the game
    if (currentRound == numRounds) {
      MessageCli.PRINT_PLAYER_POINTS.printMessage(namePlayer, playerGameTotalPoints);
      MessageCli.PRINT_PLAYER_POINTS.printMessage(AI_NAME, aiGameTotalPoints);
      MessageCli.PRINT_END_GAME.printMessage();
      gameStarted = false;
      if (playerGameTotalPoints == aiGameTotalPoints) {
        MessageCli.PRINT_TIE_GAME.printMessage();
      } else if (playerGameTotalPoints > aiGameTotalPoints) {
        MessageCli.PRINT_WINNER_GAME.printMessage(namePlayer);
      } else {
        MessageCli.PRINT_WINNER_GAME.printMessage(AI_NAME);
      }
    }
  }

  public void showStats() {
    // Show stats if game has started
    if (!gameStarted) {
      MessageCli.GAME_NOT_STARTED.printMessage();
    } else {
      MessageCli.PRINT_PLAYER_POINTS.printMessage(namePlayer, playerGameTotalPoints);
      MessageCli.PRINT_PLAYER_POINTS.printMessage(AI_NAME, aiGameTotalPoints);
    }
  }
}
