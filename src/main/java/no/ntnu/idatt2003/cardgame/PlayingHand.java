package no.ntnu.idatt2003.cardgame;

import java.util.ArrayList;
import java.util.Random;

public class PlayingHand {
  private final Random random = new Random();
  private ArrayList<PlayingCard> cardsInHand = new ArrayList<>();
  private final DeckOfCards deck = new DeckOfCards();

  public PlayingHand() {
  }

  public void dealHand(int n) {
    ArrayList<PlayingCard> hand = new ArrayList<>();

    for (int iterator = 0; iterator < n; iterator++) {
      int cardNr = random.nextInt(deck.getDeck().size());
      hand.add(deck.getDeck().get(cardNr));
      deck.getDeck().remove(cardNr);
    }
    this.cardsInHand = hand;
  }

  public boolean checkIfFlush() {
    int amoutOfSuit = 0;
    for(int iterator = 1; iterator < cardsInHand.size(); iterator++) {
      if (cardsInHand.get(iterator).getSuit() == (cardsInHand.get(iterator - 1).getSuit())) {
        amoutOfSuit += 1;
      }
    }
    return amoutOfSuit == cardsInHand.size();
  }
}
