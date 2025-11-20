import java.util.Scanner;
import java.util.InputMismatchException;

public class BlackJack {
    PlayerHand playerHand = new PlayerHand();
    DealerHand dealerHand = new DealerHand();
    PlayerHandAdd = addPlayerHand = new PlayerHandAdd();
    DealerHandAdd = addDealerHand = new DealerHandAdd();

    public BlackJack() {
        Scanner scanner = new Scanner(System.in);
        boolean hit = Scanner.nextInt() = 1;

        System.out.println("Welcome to BlackJack!");
        System.out.println("Your hand is:" + PlayerHand);
        System.out.println("The dealer's hand is:" + DealerHand);
        System.out.println("Press 1 to hit or 2 to stay:");
        try {
            hitOrStay = Scanner.nextInt();//fix scanner not being a boolean and make it change hit to true. 
        } catch (InputMismatchException e) {
            System.out.println("Invalid input. Please enter 1 to hit or 2 to stay.");
        }
        if(hit == true) {
            PlayerHand.set(PlayerHand + addPlayerHand); //add a playerhand object that is affected by playerHand??
        }    else {
            //add card checking function 
        }
    }

}
