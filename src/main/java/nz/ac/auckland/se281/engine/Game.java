package nz.ac.auckland.se281.engine;

import nz.ac.auckland.se281.Main.Difficulty;
import nz.ac.auckland.se281.cli.MessageCli;
import nz.ac.auckland.se281.cli.Utils;
import nz.ac.auckland.se281.model.Colour;

public class Game {
  public static String AI_NAME = "HAL-9000";
  private int numRounds;
  private int currentRound = 0;

  public Game() {}

  public void newGame(Difficulty difficulty, int numRounds, String[] options) {
    this.numRounds = numRounds;

    // Prints welcome message
    String namePlayer = options[0];
    MessageCli.WELCOME_PLAYER.printMessage(namePlayer);
  }

  public void play() {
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
      coloursChosen = playerInput.split(" ");

      colourChoose = Colour.fromInput(coloursChosen[0]);
      colourGuess = Colour.fromInput(coloursChosen[1]);

      // Checks for valid colour inputs
      if (colourChoose == null || colourGuess == null) {
        MessageCli.INVALID_HUMAN_INPUT.printMessage();
        MessageCli.ASK_HUMAN_INPUT.printMessage();
      }
    }
  }

  public void showStats() {}
}
