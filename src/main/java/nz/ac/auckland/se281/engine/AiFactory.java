package nz.ac.auckland.se281.engine;

import nz.ac.auckland.se281.Main.Difficulty;

public class AiFactory {
  public static Ai createAi(Difficulty difficulty) {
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
