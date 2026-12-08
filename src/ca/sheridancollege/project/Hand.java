/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ca.sheridancollege.project;

/**
 *
 * @author anthb
 */
public class Hand extends GroupOfCards {

    /**
     * Hand constructor
     *
     * @param handSize the maximum number of cards that can be held in the hand
     */
    public Hand(int handSize) {
        super(handSize);
    }

    /**
     * Calculating the total value of cards in hand and handling whether an Ace should count for 1 or 11
     *
     * @return the total value for blackjack of the cards in the hand
     */
    public int calculateHandValue() {
//        variables to hold the total to be returned later and the number of aces in hand
        int totalValue = 0;
        int numAces = 0;
//        Creating PlayingCard and Value instances
        Value cardValue;
        PlayingCard card;
//        Assigning a Value to each card in the hand
        for (int i = 0; i < showCards().size(); i++) {
            card = (PlayingCard) showCards().get(i);
            cardValue = card.getValue();
            switch (cardValue) {
                case ACE:
                    totalValue += 11;
                    numAces++;
                    break;
                case TWO:
                    totalValue += 2;
                    break;
                case THREE:
                    totalValue += 3;
                    break;
                case FOUR:
                    totalValue += 4;
                    break;
                case FIVE:
                    totalValue += 5;
                    break;
                case SIX:
                    totalValue += 6;
                    break;
                case SEVEN:
                    totalValue += 7;
                    break;
                case EIGHT:
                    totalValue += 8;
                    break;
                case NINE:
                    totalValue += 9;
                    break;
                case TEN:
                case JACK:
                case QUEEN:
                case KING:
                    totalValue += 10;
                    break;
            }
        }

//        If the player's hand total is above 21 and they have one or more aces then the ace is counted as 10 instead of 11
        if (totalValue > 21) {
            if (numAces > 0) {
                totalValue -= 10;
                numAces--;
            }
        }
        return totalValue;
    }

    /**
     * Checking if the player has busted
     *
     * @return whether the player has busted or not
     */
    public boolean busted() {
        if (calculateHandValue() > 21) {
            return true;
        } else {
            return false;
        }
    }

    /**
     * Checking if the player has a blackjack from their initial hand
     *
     * @return whether the player has an initial blackjack
     */
    public boolean isBlackjack() {
        if (showCards().size() == 2) {
            if (calculateHandValue() == 21) {
                return true;
            } else {
                return false;
            }
        } else {
            return false;
        }
    }

    //Emptying the player's hand of whatever cards remain
    public void clearHand() {
        showCards().clear();
    }
}
