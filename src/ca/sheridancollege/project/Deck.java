/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ca.sheridancollege.project;

/**
 *
 * @author anthb
 */
public class Deck extends GroupOfCards {

//    Constructor
    public Deck() {
//        Adding 52 cards to deck to start
        super(52);
//        Looping through the suits and values for the cards
        for (Suit suit : Suit.values()) {
            for (Value value : Value.values()) {
//                Creating a PlayingCard with the appropriate suit and value
                PlayingCard card = new PlayingCard(suit, value);
//                Adding cards to the Deck's ArrayList
                addCard(card);
            }
        }
//        Shuffling the cards in the deck
        shuffle();
    }

    /**
     * Method to deal a card from the deck
     *
     * @return card that is being dealt
     */
    public Card dealCard() {
        if (!showCards().isEmpty()) {
            Card card = showCards().remove((0));
            return card;
        }
        return null;
    }
}
