package ca.bcit.comp1510.lab09;

/**
 * This flips the coin 100 times to find the longest heads streak.
 * 
 * @author Abdullah Munawar
 * @version 1.0
 */
public class CoinRunner {
    /** This variable holds the number of coin flips. */
    private static final int FLIP_COUNT = 100;

    /**
     * The method that drives the program.
     * @param args unused
     */
    public static void main(String[] args) {

        Coin coin = new Coin();

        int longestRun = 0;
        int currentRun = 0;

        for (int i = 0; i < FLIP_COUNT; i++) {
            coin.flip();
            System.out.println(coin.getFace());

            if (coin.isHeads()) {
                currentRun++;
                if (currentRun > longestRun) {
                    longestRun = currentRun;
                }
            } else {
                currentRun = 0;
            }
        }

        System.out.println("The longest run of heads is " + longestRun);
    }
}
