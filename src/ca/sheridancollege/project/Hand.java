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

//    Hand constructor 
    public Hand(int handSize) {
        super(handSize);
    }

//   Calculating the total value of cards in hand
//    Handling whether an Ace should count for 1 or 11
    public int calculateHandValue() {
        int totalValue = 0;
        int numAces = 0;
        Value cardValue;
        PlayingCard card;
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
        if(totalValue > 21){
            if(numAces > 0){
                totalValue-=10;
                numAces--;
            }
        }
        return totalValue;
    }

//    Checking if the player has busted
    public boolean busted() {
        if (calculateHandValue() > 21) {
            return true;
        } else {
            return false;
        }
    }

//    Checking if the player has a blackjack from their initial hand
    public boolean isBlackjack() {
        if (getSize() == 2) {
            if (calculateHandValue() == 21) {
                return true;
            } else {
                return false;
            }
        } else {
            return false;
        }
    }
    
    public void clearHand(){
        showCards().clear();
    }
}
