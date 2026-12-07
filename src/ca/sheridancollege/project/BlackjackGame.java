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

    private Deck deck;
    private int score;
    private BlackjackPlayer player;
    private BlackjackDealer dealer;
    private Scanner input = new Scanner(System.in);

    public BlackjackGame(String gameName) {
        super(gameName);
        score = 0;
    }

    public void startGame() {
        Hand playerHand = new Hand(52);
        Hand dealerHand = new Hand(52);
        System.out.println("Enter your username");
        String userName = input.nextLine();
//        input.next();
        player = new BlackjackPlayer(userName, playerHand);
        dealer = new BlackjackDealer("Dealer", dealerHand);

        int choice = 1;

        while (choice == 1) {
            play();

            System.out.println("Would you like to keep playing or end the game? Select 1 to continue and 2 to end.");
            choice = input.nextInt();
        }
        endGame();
    }

    public void dealCards() {
        player.getHand().addCard(deck.dealCard());
        dealer.getHand().addCard(deck.dealCard());
        player.getHand().addCard(deck.dealCard());
        dealer.getHand().addCard(deck.dealCard());
    }

    public void updateScore(int result) {
        score += result;
    }

    public void endGame() {
        System.out.println("The game is over!");
        System.out.println("Your final score is: " + score);
        input.close();
    }

    public void newRound() {
        player.getHand().clearHand();
        dealer.getHand().clearHand();
        player.setStanding(false);
    }

    @Override
    public void play() {

        deck = new Deck();

        newRound();

        dealCards();

        if (player.getHand().isBlackjack() || dealer.getHand().isBlackjack()) {
            for (int i = 0; i < player.getHand().showCards().size(); i++) {
                System.out.println("Your " + (i + 1) + " card is: " + player.getHand().showCards().get(i));
            }
            System.out.println("The value of your cards in hand is: " + player.getHand().calculateHandValue());
            dealer.revealHand();
            int result = declareWinner();
            updateScore(result);
            System.out.println("Your current score is: " + score);
        } else {
            while (!player.getStanding() && !player.getHand().busted()) {
                for (int i = 0; i < player.getHand().showCards().size(); i++) {
                    System.out.println("Your " + (i + 1) + " card is: " + player.getHand().showCards().get(i));
                }
                System.out.println("The value of your cards in hand is: " + player.getHand().calculateHandValue());
                System.out.println("Would you like to hit or stand? 1 for hit. 2 for stand.");
                int decision = input.nextInt();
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
            for (int i = 0; i < player.getHand().showCards().size(); i++) {
                System.out.println("Your " + (i + 1) + " card is: " + player.getHand().showCards().get(i));
            }
            System.out.println("The final value of your cards in hand is: " + player.getHand().calculateHandValue());
            if (!player.getHand().busted()) {
                dealer.revealHand();
                dealer.playTurn(deck);
                dealer.revealHand();
                System.out.println("The final value of the dealer's cards is: " + dealer.getHand().calculateHandValue());
            }
            int result = declareWinner();
            updateScore(result);
            System.out.println("Your current score is: " + score);
        }
    }

    @Override
    public int declareWinner() {

        if (player.getHand().isBlackjack() && dealer.getHand().isBlackjack()) {
            System.out.println("Player and dealer both have initial blackjack! Tie!");
            return 0;
        } else if (player.getHand().isBlackjack()) {
            System.out.println("You have an initial blackjack! You win!");
            return 1;
        } else if (dealer.getHand().isBlackjack()) {
            System.out.println("Dealer has initial blackjack! You lose!");
            return -1;
        } else if (player.getHand().busted()) {
            System.out.println("You busted! Dealer wins.");
            return -1;
        } else if (dealer.getHand().busted()) {
            System.out.println("Dealer busted! You win!");
            return 1;
        } else if (player.getHand().calculateHandValue() > dealer.getHand().calculateHandValue()) {
            System.out.println("You win!");
            return 1;
        } else if (player.getHand().calculateHandValue() < dealer.getHand().calculateHandValue()) {
            System.out.println("Dealer wins!");
            return -1;
        } else {
            System.out.println("It's a tie!");
            return 0;
        }
    }

    public static void main(String[] args) {
        BlackjackGame newGame = new BlackjackGame("Blackjack");
        newGame.startGame();
    }
}
