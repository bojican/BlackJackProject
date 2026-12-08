/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ca.sheridancollege.project;

/**
 *
 * @author anthb
 */
public class BlackjackDealer extends Player {

    /**
     * A constructor that allows you to set the player's unique ID
     *
     * @param dealerName the unique ID to assign to this player.
     * @param hand the dealer's hand for the card game
     */
    public BlackjackDealer(String dealerName, Hand hand) {
        super(dealerName, hand);
    }

//    Reveals the dealer's hand when they begin their turn
    public void revealHand() {
        for (int i = 0; i < getHand().showCards().size(); i++) {
            System.out.println("Dealer's " + (i + 1) + " card is: " + getHand().showCards().get(i));
        }
    }

    /**
     * Plays the dealer's turn The dealer adds cards to their hand until the value in their hand is above 17
     *
     * @param deck so the dealer can draw cards from deck to hand
     */
    public void playTurn(Deck deck) {
        while (getHand().calculateHandValue() < 17) {
            System.out.println("The dealer hits!");
            getHand().addCard(deck.dealCard());
        }
    }
}
