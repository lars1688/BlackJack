import java.util.ArrayList;

public class Player {
    ArrayList<Card> hand =  new ArrayList<Card>();
    int sum = 0;
    int aceCount = 0;

    public int reduceAce() {
        while (sum > 21 && aceCount > 0) {
            sum -= 10;
            aceCount--;
        }
        return sum;
    }
}
