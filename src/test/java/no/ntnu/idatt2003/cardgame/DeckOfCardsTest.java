package no.ntnu.idatt2003.cardgame;


import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

class DeckOfCardsTest {
  @Nested
  class GenerateDeckTest {
    @Test
    void TestGenerateDeck() {
      DeckOfCards test = new DeckOfCards();
      assertEquals(test.getDeck().size(), 52);
    }
  }
}