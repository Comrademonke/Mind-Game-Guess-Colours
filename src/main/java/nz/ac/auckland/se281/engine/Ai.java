package nz.ac.auckland.se281.engine;

import nz.ac.auckland.se281.model.Colour;

public class Ai {
  private AiStrategy strategy;

  public Ai(AiStrategy initialStrategy) {
    this.strategy = initialStrategy;
  }

  public void setStrategy(AiStrategy newStrategy) {
    this.strategy = newStrategy;
  }

  public Colour aiColourChoose() {
    return strategy.getColourChoose();
  }

  public Colour aiColourGuess() {
    return strategy.getColourGuess();
  }
}
