/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ca.sheridancollege.project;

import java.util.Scanner;

/**
 *
 * @author anthb
 */
public class BlackjackGame extends Game {

//    Initializing some variables needed to play the game
    private Deck deck;
    private int score;
    private BlackjackPlayer player;
    private BlackjackDealer dealer;

//    Scanner to take user input
    private Scanner input = new Scanner(System.in);

    /**
     * Constructor
     *
     * @param gameName name of the game being played
     */
    public BlackjackGame(String gameName) {
        super(gameName);
        score = 0;
    }

//    Starting the game
    public void startGame() {

//        Creating hands for player and dealer. 52 because that is the max deck size
        Hand playerHand = new Hand(52);
        Hand dealerHand = new Hand(52);

//      Asking user  for their username
        System.out.println("Enter your username");
        String userName = input.nextLine();
//        input.next();

// Instantiating player and dealer with their respective hands
        player = new BlackjackPlayer(userName, playerHand);
        dealer = new BlackjackDealer("Dealer", dealerHand);

//        Starting the game (by default here because startGame triggers when they boot the application)
        int choice = 1;

//        Running the game in a while loop
        while (choice == 1) {

//           Method play() is where the gameplay logic is held
            play();

//            Asking the player if they want to continue to play the game
            System.out.println("Would you like to keep playing or end the game? Select 1 to continue and 2 to end.");
            choice = input.nextInt();
        }

//        Method endGame() is called to end the game
        endGame();
    }

//    Method to deal starting cards to player and dealer hands
    public void dealCards() {
        player.getHand().addCard(deck.dealCard());
        dealer.getHand().addCard(deck.dealCard());
        player.getHand().addCard(deck.dealCard());
        dealer.getHand().addCard(deck.dealCard());
    }

    /**
     * Updating the player's score based on the result of the round
     *
     *
     * @param result the result of the previous round (1 = win, 0 = tie, -1 = loss)
     */
    public void updateScore(int result) {
        score += result;
    }

//    Closing the input and ending the game and showing the player their final score
    public void endGame() {
        System.out.println("The game is over!");
        System.out.println(player.getPlayerID() + " final score is: " + score);
        input.close();
    }

//    Resetting hands for player and dealer and standing variable for player in anticipation of a new round
    public void newRound() {
        player.getHand().clearHand();
        dealer.getHand().clearHand();
        player.setStanding(false);
    }

//    Running the game/gameplay logic
    @Override
    public void play() {

//        Instantiating deck to play with
        deck = new Deck();

//        Making sure player and dealer hands are empty and player is in starting state
        newRound();

//        Dealing out starting cards for hands for player/dealer
        dealCards();

//        Checking if either player or dealer have a blackjack in their opening hand and skippping the rest of the round if they do
        if (player.getHand().isBlackjack() || dealer.getHand().isBlackjack()) {

//            Showing player and dealer hands if there is an initial blackjack
            for (int i = 0; i < player.getHand().showCards().size(); i++) {
                System.out.println("Your " + (i + 1) + " card is: " + player.getHand().showCards().get(i));
            }
            System.out.println("The value of your cards in hand is: " + player.getHand().calculateHandValue());
            dealer.revealHand();
            System.out.println("The value of the dealer's cards in hand is: " + dealer.getHand().calculateHandValue());

//            Handling scoring for the initial blackjack
            int result = declareWinner();
            updateScore(result);

//            Telling the player their score
            System.out.println("Your current score is: " + score);
        } else {
//            Gameplay loop for player turn while player has not chosen to stand and is not over 21
            while (!player.getStanding() && !player.getHand().busted()) {

//                Showing the player's hand
                for (int i = 0; i < player.getHand().showCards().size(); i++) {
                    System.out.println("Your " + (i + 1) + " card is: " + player.getHand().showCards().get(i));
                }

//                Telling the player their hand value and asking what they want to do/taking their input
                System.out.println("The value of your cards in hand is: " + player.getHand().calculateHandValue());
                System.out.println("Would you like to hit or stand? 1 for hit. 2 for stand.");
                int decision = input.nextInt();

//                Checking their decision and going for the appropriate action
                switch (decision) {
                    case 1:
                        player.hit(deck);
                        break;
                    case 2:
                        player.stand();
                        break;
                    default:
                        System.out.println("Please input 1 or 2 only.");
                        break;
                }
            }

//            Showing the player's hand after their turn is completed
            for (int i = 0; i < player.getHand().showCards().size(); i++) {
                System.out.println("Your " + (i + 1) + " card is: " + player.getHand().showCards().get(i));
            }

//            Showing the player the value of their hand after their turn is over
            System.out.println("The final value of your cards in hand is: " + player.getHand().calculateHandValue());

//            Running dealer's turn if the player didn't bust
            if (!player.getHand().busted()) {

//                Revealing dealer's initial hand
                dealer.revealHand();
                System.out.println("The value of the dealer's cards in hand is: " + dealer.getHand().calculateHandValue());

//                Dealer turn (hitting until 17+)
                dealer.playTurn(deck);

//                Revealing dealer's hand at end of their turn
                dealer.revealHand();

//                Showing the dealer's final hand value
                System.out.println("The final value of the dealer's cards is: " + dealer.getHand().calculateHandValue());
            }

//            Storing the result of the round
            int result = declareWinner();

//            Updating score based on the result
            updateScore(result);

//            Showing player their score
            System.out.println("Your current score is: " + score);
        }
    }

//    Logic to check whether player won or dealer won or they tied
    @Override
    public int declareWinner() {

//        Initial blackjack scoring
        if (player.getHand().isBlackjack() && dealer.getHand().isBlackjack()) {
            System.out.println("Player and dealer both have initial blackjack! Tie!");
            return 0;
        } else if (player.getHand().isBlackjack()) {
            System.out.println("You have an initial blackjack! You win!");
            return 1;
        } else if (dealer.getHand().isBlackjack()) {
            System.out.println("Dealer has initial blackjack! You lose!");
            return -1;

//            Player/dealer bust scoring
        } else if (player.getHand().busted()) {
            System.out.println("You busted! Dealer wins.");
            return -1;
        } else if (dealer.getHand().busted()) {
            System.out.println("Dealer busted! You win!");
            return 1;

//            Higher hand value scoring
        } else if (player.getHand().calculateHandValue() > dealer.getHand().calculateHandValue()) {
            System.out.println("You win!");
            return 1;
        } else if (player.getHand().calculateHandValue() < dealer.getHand().calculateHandValue()) {
            System.out.println("Dealer wins!");
            return -1;

//            Tie scoring
        } else {
            System.out.println("It's a tie!");
            return 0;
        }
    }

//    Main method to start the game
    public static void main(String[] args) {
        BlackjackGame newGame = new BlackjackGame("Blackjack");
        newGame.startGame();
    }
}
