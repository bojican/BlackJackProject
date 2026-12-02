/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ca.sheridancollege.project;

/**
 *
 * @author anthb
 */
public class PlayingCard extends Card {
    private Suit suit;
    private Value value;
    
public PlayingCard(Suit suit, Value value){
    this.suit = suit;
    this.value = value;
}

public Value getValue(){
    return value;
}

public Suit getSuit(){
    return suit;
}

@Override
public String toString(){
    return "Playing Card [suit=' + suit + ', value =' + value";   
}
}
