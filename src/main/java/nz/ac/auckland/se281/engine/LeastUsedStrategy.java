package nz.ac.auckland.se281.engine;

import java.util.ArrayList;
import nz.ac.auckland.se281.model.Colour;

public class LeastUsedStrategy implements AiStrategy {
  @Override
  public Colour getColourChoose() {
    return Colour.getRandomColourForAi();
  }

  @Override
  public Colour getColourGuess(ArrayList<Colour> coloursChosen) {
    // Return random colour if no colours have been chosen
    if (coloursChosen.isEmpty()) {
      return Colour.getRandomColourForAi();
    }

    // Colours labelled in order red, green, blue yellow
    Integer[] colourCounts = {0, 0, 0, 0};

    // Increments the colour if they are used
    for (Colour colour : coloursChosen) {
      if (colour.equals(Colour.RED)) {
        colourCounts[0]++;
      } else if (colour.equals(Colour.GREEN)) {
        colourCounts[1]++;
      } else if (colour.equals(Colour.BLUE)) {
        colourCounts[2]++;
      } else if (colour.equals(Colour.YELLOW)) {
        colourCounts[3]++;
      }
    }

    int lowestColourCount = colourCounts[0];
    int lowestColourPosition = 0;

    // Finds the minimum colour count in the colour order
    for (int colourPosition = 1; colourPosition < colourCounts.length; colourPosition++) {
      if (colourCounts[colourPosition] < lowestColourCount) {
        lowestColourCount = colourCounts[colourPosition];
        lowestColourPosition = colourPosition;
      }
    }

    // Returns the colour based off the minimum colour position
    switch (lowestColourPosition) {
      case 0:
        return Colour.RED;
      case 1:
        return Colour.GREEN;
      case 2:
        return Colour.BLUE;
      case 3:
        return Colour.YELLOW;
      default:
        return Colour.RED;
    }
  }
}
