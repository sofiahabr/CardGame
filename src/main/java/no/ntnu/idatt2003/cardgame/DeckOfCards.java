package no.ntnu.idatt2003.cardgame;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Random;

public class DeckOfCards {

  private ArrayList<PlayingCard> deck =  new ArrayList<>();
  private final char[] suit = {'S', 'H', 'D', 'C' };
  private final Random random = new Random();


  public DeckOfCards(){
    this.deck = generateDeck(deck);
  }

  public ArrayList<PlayingCard> getDeck() {
    return deck;
  }

  private ArrayList<PlayingCard> generateDeck(ArrayList<PlayingCard> newDeck){
    int i = 0;

    for(char suit : suit) {
      for (int face = 1; face <= 13; face++) {
        newDeck.add(new PlayingCard(suit, face));
        i++;
      }
    }
    return newDeck;
  }

  @Override
  public String toString() {
    String string = "";
    for( PlayingCard card : deck ){
      string += card.toString();
    }
    return string;
  }
}
