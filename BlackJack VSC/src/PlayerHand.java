import java.util.Random;

public class PlayerHand {
    Random playerHand1 = new Random();
    Random playerHand2 = new Random();

    PlayerHand() {
        int playerCard1 = playerHand1.nextInt(12) + 1;
        int playerCard2 = playerHand2.nextInt(12) + 1;
        int playerTotal = playerCard1 + playerCard2;
    }
}