package com.pluralsight;

import java.util.Scanner;

public class BlackJack {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Deck deck = new Deck();
        Hand player = new Hand();
        Hand dealer = new Hand();

        // Deal initial cards
        player.addCard(deck.dealCard());
        player.addCard(deck.dealCard());
        dealer.addCard(deck.dealCard());
        dealer.addCard(deck.dealCard());

        System.out.println("=== Your hand ===");
        player.showHand();

        System.out.println("\nDealer shows:");
        System.out.println(dealer.getCards().get(0) + " and [hidden card]");

        // Player turn
        while (true) {
            System.out.print("\nHit or Stand? (h/s): ");
            String choice = scanner.nextLine().toLowerCase();

            if (choice.equals("h")) {
                player.addCard(deck.dealCard());
                System.out.println("\nYou drew:");
                player.showHand();

                if (player.isBust()) {
                    System.out.println("You busted! Dealer wins.");
                    return;
                }
            } else if (choice.equals("s")) {
                break;
            } else {
                System.out.println("Invalid choice!");
            }
        }

        // Dealer turn
        System.out.println("\n=== Dealer's hand ===");
        dealer.showHand();

        while (dealer.getTotalValue() < 17) {
            System.out.println("\nDealer hits...");
            dealer.addCard(deck.dealCard());
            dealer.showHand();
        }

        if (dealer.isBust()) {
            System.out.println("Dealer busted! You win!");
            return;
        }

        // Compare totals
        int playerTotal = player.getTotalValue();
        int dealerTotal = dealer.getTotalValue();

        System.out.println("\n=== Final Results ===");
        System.out.println("Your total: " + playerTotal);
        System.out.println("Dealer total: " + dealerTotal);

        if (playerTotal > dealerTotal) {
            System.out.println("You win!");
        } else if (playerTotal < dealerTotal) {
            System.out.println("Dealer wins!");
        } else {
            System.out.println("It's a tie!");
        }
    }
}
