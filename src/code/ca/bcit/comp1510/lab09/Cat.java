package ca.bcit.comp1510.lab09;

/**
 * This creates the cat object for the cat hotel.
 * 
 * @author Abdullah Munawar
 * @version 1.0
 */
public class Cat {
    /** Cat's name (cannot change). */
    private final String name;

    /** Cat's age in years. */
    private int age;

    /**
     * Constructs a Cat.
     * 
     * @param n the cat's name (blank or null - "Cleo")
     * @param a the cat's age (negative - 0)
     */
    public Cat(String n, int a) {
        if (n == null || n.isBlank()) {
            name = "Cleo";
        } else {
            name = n;
        }

        if (a < 0) {
            age = 0;
        } else {
            age = a;
        }
    }

    /** 
     * returns the cat's name.
     * @return cat's name
     **/
    public String getName() {
        return name;
    }

    /** 
     * returns the cat's age.
     * @return cat's age
     **/
    public int getAge() {
        return age;
    }

    /** Sets the cat's age (must be non-negative).
     * @param newAge the new age
     * */
    public void setAge(int newAge) {
        if (newAge >= 0) {
            age = newAge;
        }
    }

    /** 
     * returns formatted description.
     * @return formatted description
     **/
    public String toString() {
        return name + " (" + age + " years old)";
    }
}
