package nz.ac.auckland.se281.engine;

import java.util.ArrayList;
import nz.ac.auckland.se281.model.Colour;

public interface Ai {

  public void setStrategy(AiStrategy newStrategy);

  public Colour aiColourChoose();

  public Colour aiColourGuess(ArrayList<Colour> coloursChosen);
}
