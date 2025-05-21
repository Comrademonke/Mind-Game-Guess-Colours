package nz.ac.auckland.se281.engine;

import nz.ac.auckland.se281.Main.Difficulty;
import nz.ac.auckland.se281.cli.MessageCli;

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

    MessageCli.ASK_HUMAN_INPUT.printMessage();
  }

  public void showStats() {}
}
