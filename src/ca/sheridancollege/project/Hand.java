/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ca.sheridancollege.project;

/**
 *
 * @author anthb
 */
public class Hand extends GroupOfCards{
    
    public Hand(int handSize)
    {
        super(handSize);
    }
    
    public void addCard(Card card)
    {
        
    }
    
    public int calculateHandValue(){
        return 0;
    }
    
    public boolean busted() {
        return false;
    }
    
    public boolean isBlackjack() {
        return false;
    }
}
