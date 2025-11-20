import java.util.Random;

public class DealerHand {
    Random dealerHand1 = new Random();
    Random dealerHand2 = new Random();

    DealerHand() {
        int dealerCard1 = dealerHand1.nextInt(12) + 1;
        int dealerCard2 = dealerHand2.nextInt(12) + 1;
        int dealerTotal = dealerCard1 + dealerCard2;
    }
}