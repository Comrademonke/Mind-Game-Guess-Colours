package nz.ac.auckland.se281.engine;

import nz.ac.auckland.se281.model.Colour;

public class RandomStrategy implements AiStrategy {
  @Override
  public Colour getColourChoose() {
    return Colour.getRandomColourForAi();
  }

  @Override
  public Colour getColourGuess() {
    return Colour.getRandomColourForAi();
  }
}
