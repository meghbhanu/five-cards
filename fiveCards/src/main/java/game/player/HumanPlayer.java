package game.player;

import game.model.*;
import game.move.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class HumanPlayer extends Player {
    private static final Scanner scanner = new Scanner(System.in);
    
    public HumanPlayer(String name) {
        super(name);
    }

    @Override
    public Move selectMove(DiscardPile discardPile) {
        System.out.println("\n" + getName() + "'s turn. Your hand: " + hand);
        System.out.println("1. Play single");
        System.out.println("2. Play twins");
        System.out.println("3. Play triple");
        System.out.println("4. Declare");
        
        int choice = Integer.parseInt(scanner.nextLine().trim());
        return switch (choice) {
            case 1 -> {
                System.out.println( "Enter card index (0-based): " );
                int idx = Integer.parseInt(scanner.nextLine().trim());
                yield new PlaySingleMove(hand.getCards().get(idx));
            }
            case 2 -> {
                System.out.println( "Enter two card indices (0-based, separated by space): " );
                String[] parts = scanner.nextLine().trim().split("\\s+");
                int idx1 = Integer.parseInt(parts[0]);
                int idx2 = Integer.parseInt(parts[1]);
                yield new PlayTwinsMove(hand.getCards().get(idx1), hand.getCards().get(idx2));
            }
            case 3 -> {
                System.out.println( "Enter three card indices (0-based, separated by space): " );
                String[] parts = scanner.nextLine().trim().split("\\s+");
                List<Card> cards = new ArrayList<>();
                for( String part : parts ) {
                    int idx = Integer.parseInt(part);
                    cards.add(hand.getCards().get(idx));
                }
                yield new PlaySequenceMove(cards);
            }
            case 4 -> {
                yield new DeclareMove();
            }
            default -> throw new IllegalArgumentException("Invalid move choice: " + choice);
        };
    }

    @Override
    public boolean wantsDiscardPileCard(DiscardPile discardPile) {
        Optional<List<Card>> top = discardPile.peekTopCards();
        if (top.isPresent()) {
            System.out.println("Top discard pile cards:");
            List<Card> topCards = top.get();
            for (int i = 0; i < topCards.size(); i++) {
                System.out.println(i + ": " + topCards.get(i));
            }
        } else {
            System.out.println("Discard pile is empty.");
        }

        System.out.println("Do you want to take a card from the discard pile? (y/n)");
        String input = scanner.nextLine().trim().toLowerCase();
        return input.equals("y") || input.equals("yes");
    }

    @Override
    public Card chooseDiscardPileCard(DiscardPile discardPile) {
        List<Card> topCards = discardPile.peekTopCards()
            .orElseThrow(() -> new IllegalStateException("Discard pile is empty"));

        System.out.println("Top discard pile cards:");
        for (int i = 0; i < topCards.size(); i++) {
            System.out.println(i + ": " + topCards.get(i));
        }
        System.out.println("Enter the index of the card you want to take:");
        int index = Integer.parseInt(scanner.nextLine().trim());
        return discardPile.takeTopCard(index);
    }

    @Override   
    public boolean wantsToDeclare() {
        if(hand.getScore() >= 20) return false;
        System.out.println("Your hand score is " + hand.getScore() + ". Do you want to declare? (y/n)");
        String input = scanner.nextLine().trim().toLowerCase();
        return input.equals("y") || input.equals("yes");
    }
}
