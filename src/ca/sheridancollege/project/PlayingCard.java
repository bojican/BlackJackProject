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

//    Private enum variables
    private Suit suit;
    private Value value;

    /**
     * Constructor
     *
     * @param suit the playing card's suit
     * @param value the playing card's face
     */
    public PlayingCard(Suit suit, Value value) {
        this.suit = suit;
        this.value = value;
    }

    /**
     * Getting a playing card's value
     *
     * @return the playing card's face
     */
    public Value getValue() {
        return value;
    }

    /**
     * Getting a playing cards suit
     *
     * @return the playing card's suit
     */
    public Suit getSuit() {
        return suit;
    }

    /**
     * Overriding the inherited toString method to print a playing card
     *
     * @return a string of the playing card's info
     */
    @Override
    public String toString() {
        return "Playing Card [suit = " + suit + ", value = " + value + "]";
    }
}
