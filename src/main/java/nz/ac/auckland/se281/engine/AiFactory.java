package nz.ac.auckland.se281.engine;

import nz.ac.auckland.se281.Main.Difficulty;

public class AiFactory {
  public static Ai createAi(Difficulty difficulty) {
    // Creates Ai based off the difficulty of the strategy
    switch (difficulty) {
      case EASY:
        return new Ai(new RandomStrategy());
      case MEDIUM:
        return new Ai(new RandomStrategy());
      case HARD:
        return new Ai(new RandomStrategy());
      default:
        return null;
    }
  }
}
