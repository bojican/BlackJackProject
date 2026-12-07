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

    private boolean standing = false;

    public BlackjackPlayer(String playerName, Hand hand) {
        super(playerName, hand);
    }

    public void hit(Deck deck) {
        getHand().addCard(deck.dealCard());
    }

    public void stand() {
        standing = true;
    }
    
    public boolean getStanding(){
        return standing;
    }
    
    public void setStanding(boolean standing){
        standing = false;
    }

//    @Override
//    public void play(Deck deck) {
//        for (int i = 0; i < getHand().showCards().size(); i++) {
//            System.out.println(getHand().showCards().get(i));
//        }
//        System.out.println(getHand().calculateHandValue());
//        System.out.println("Would you like to hit or stand?");
//        int decision = Scanner.nextInt();

//    }
}
