import java.util.Scanner;
import java.util.InputMismatchException;

public class BlackJack {
    PlayerHand PlayerHand = new PlayerHand();
    DealerHand DealerHand = new DealerHand();

    public BlackJack() {
        Scanner scanner = new Scanner(System.in);
        boolean hitOrStay = Scanner.nextInt();

        System.out.println("Welcome to BlackJack!");
        System.out.println("Your hand is:" + PlayerHand);
        System.out.println("The dealer's hand is:" + DealerHand);
        System.out.println("Press 1 to hit or 2 to stay:");
        try {
            hitOrStay = Scanner.nextInt();
        } catch (InputMismatchException e) {
            System.out.println("Invalid input. Please enter 1 to hit or 2 to stay.");
        }
    }
}