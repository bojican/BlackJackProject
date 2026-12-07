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

//    Constructor
    public BlackjackDealer(String dealerName, Hand hand) {
        super(dealerName, hand);
    }

//    Reveals the dealer's hand when they begin their turn
    public void revealHand() {
        System.out.println(getHand().showCards());
    }

    public void playTurn(Deck deck) {
        while (getHand().calculateHandValue() < 17) {
            getHand().addCard(deck.dealCard());
        }
    }
}
