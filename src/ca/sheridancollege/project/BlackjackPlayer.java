/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ca.sheridancollege.project;

/**
 *
 * @author anthb
 */
public class BlackjackPlayer extends Player {

//    Variable to store whether player is standing in the current round
    private boolean standing = false;

    /**
     * A constructor that allows you to set the player's unique ID
     *
     * @param playerName the unique ID to assign to this player.
     * @param hand the player's hand for the card game
     */
    public BlackjackPlayer(String playerName, Hand hand) {
        super(playerName, hand);
    }

    /**
     * Method to hit (add card to player's hand from deck)
     *
     * @param deck the deck the player is getting cards into their hand from
     */
    public void hit(Deck deck) {
        getHand().addCard(deck.dealCard());
    }

//    Method to set standing to true
    public void stand() {
        standing = true;
    }

    /**
     * Method to access the standing variable
     *
     * @return returning the standing variable
     */
    public boolean getStanding() {
        return standing;
    }

    /**
     * Method to set the standing boolean's condition
     *
     * @param standing the player's standing condition
     */
    public void setStanding(boolean standing) {
        this.standing = standing;
    }
}
