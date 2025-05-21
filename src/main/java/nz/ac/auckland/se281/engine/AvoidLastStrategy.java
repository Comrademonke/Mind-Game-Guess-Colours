package nz.ac.auckland.se281.engine;

import java.util.ArrayList;
import nz.ac.auckland.se281.model.Colour;

public class AvoidLastStrategy implements AiStrategy {
  @Override
  public Colour getColourChoose() {
    return Colour.getRandomColourForAi();
  }

  @Override
  public Colour getColourGuess(ArrayList<Colour> coloursChosen) {
    // If arraylist is empty then pick a random colour
    if (coloursChosen.isEmpty()) {
      return Colour.getRandomColourForAi();
    }
    // Avoids the last colour in the ArrayList
    return Colour.getRandomColourExcluding(coloursChosen.get(coloursChosen.size() - 1));
  }
}
