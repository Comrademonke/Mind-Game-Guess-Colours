package nz.ac.auckland.se281.engine;

import java.util.ArrayList;
import nz.ac.auckland.se281.model.Colour;

public class AiBot implements Ai {
  private AiStrategy strategy;

  public AiBot(AiStrategy initialStrategy) {
    this.strategy = initialStrategy;
  }

  @Override
  public void setStrategy(AiStrategy newStrategy) {
    this.strategy = newStrategy;
  }

  @Override
  public Colour aiColourChoose() {
    return strategy.getColourChoose();
  }

  @Override
  public Colour aiColourGuess(ArrayList<Colour> coloursChosen) {
    return strategy.getColourGuess(coloursChosen);
  }
}
