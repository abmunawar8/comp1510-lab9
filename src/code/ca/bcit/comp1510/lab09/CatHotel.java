package ca.bcit.comp1510.lab09;

import java.util.ArrayList;
import java.util.Iterator;

/**
 * This creates the cat hotel object for the cat hotel.
 * 
 * @author Abdullah Munawar
 * @version 1.0
 */
public class CatHotel {
    /** Name of the cat hotel. */
    private String name;

    /** List of cat guests. */
    private ArrayList<Cat> guests;

    /**
     * Constructs a CatHotel with the given name.
     * 
     * @param n hotel name
     */
    public CatHotel(String n) {
        name = n;
        guests = new ArrayList<>();
    }

    /**
     * Adds a cat to the hotel.
     * 
     * @param c cat to add
     */
    public void addCat(Cat c) {
        guests.add(c);
    }

    /** Removes all guests. */
    public void removeAllGuests() {
        guests.clear();
    }

    /**
     * return total cats.
     * @return how many cats are currently in the hotel
     */
    public int guestCount() {
        return guests.size();
    }

    /**
     * Removes cats older than the given age.
     *
     * @param maxAge cats older than this are removed
     * @return number of cats removed
     */
    public int removeOldGuests(int maxAge) {
        int removed = 0;

        Iterator<Cat> catIterator = guests.iterator();
        while (catIterator.hasNext()) {
            Cat c = catIterator.next();
            if (c.getAge() > maxAge) {
                catIterator.remove();
                removed++;
            }
        }

        return removed;
    }

    /** Prints all cats currently staying in the hotel. */
    public void printGuestList() {
        System.out.println("Cat Hotel: " + name);
        for (Cat c : guests) {
            System.out.println(" - " + c);
        }
    }
}
