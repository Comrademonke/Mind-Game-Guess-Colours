package nz.ac.auckland.se281.engine;

import nz.ac.auckland.se281.Main.Difficulty;

public class AiFactory {
  public static AiBot createAi(Difficulty difficulty) {
    // Creates Ai based off the difficulty of the strategy
    switch (difficulty) {
      case EASY:
        return new AiBot(new RandomStrategy());
      case MEDIUM:
        return new AiBot(new RandomStrategy());
      case HARD:
        return new AiBot(new RandomStrategy());
      default:
        return null;
    }
  }
}
