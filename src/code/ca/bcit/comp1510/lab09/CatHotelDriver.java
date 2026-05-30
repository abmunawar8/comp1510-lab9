package ca.bcit.comp1510.lab09;

import java.util.Random;

/**
 * This drives the cat hotel.
 * 
 * @author Abdullah Munawar
 * @version 1.0
 */
public class CatHotelDriver {
    /** Fixes magic number. */
    private static final int TEN = 10;
    
    /** Fixes magic number. */
    private static final int TWENTY_ONE = 21;
    
    /** Fixes magic number. */
    private static final int FIVE = 5;

    /**
     * The method that drives the program.
     * @param args unused
     */
    public static void main(String[] args) {
        CatHotel hotel = new CatHotel("Purr Palace");
        Random rand = new Random();

        // Add 5 cats with random ages 0-20
        for (int i = 0; i < FIVE; i++) {
            int age = rand.nextInt(TWENTY_ONE);
            String name = "Cat" + (i + 1);

            hotel.addCat(new Cat(name, age));
        }

        // Print initial guests
        System.out.println("Initial guests:");
        hotel.printGuestList();
        System.out.println("Guest count: " + hotel.guestCount());

        // Remove cats older than 10
        int removed = hotel.removeOldGuests(TEN);
        System.out.println("\nRemoved " + removed + " older cats.\n");

        // Print after removals
        hotel.printGuestList();
        System.out.println("Guest count: " + hotel.guestCount());

        // Clear hotel
        hotel.removeAllGuests();
        System.out.println("\nAfter clearing:");
        hotel.printGuestList();
        System.out.println("Guest count: " + hotel.guestCount());
    }
}
