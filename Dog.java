// AI generated (cursor) and reviewed by Ms Morris's TA 
//Dog is the "model" for this project: it stores the pet's data and
// changes that data when the player takes an action.
//
// This class does NOT draw the window. PetApp.java creates the buttons
// and labels, then calls these methods when the user clicks.
//
// Stats (health, energy, happiness) are ints from 0 to 100.
// If health reaches 0, the pet is dead and actions do nothing.

public class Dog {

    // Name shown at the top of the GUI window
    private String name;

    // 0 means dead; higher is healthier
    private int health;

    // Used up by playing; restored by sleeping / eating
    private int energy;

    // Goes up when playing; dips a little when sleeping
    private int happiness;

    // Starts the pet in a middle range so students can raise or lower
    // stats with the buttons and clearly see the numbers change.
    public Dog(String name) {
        this.name = name;
        this.health = 70;
        this.energy = 70;
        this.happiness = 70;
    }

    // Feed the pet: health goes up a lot, energy a little.
    // Early return if dead so clicks after death cannot revive the pet.
    public void eat() {
        if (!isAlive()) {
            return;
        }
        health = clamp(health + 15);
        energy = clamp(energy + 5);
    }

    // True only if the pet is alive AND still has energy left to play.
    // PetApp checks this before calling play(). If false, it shows a popup.
    public boolean canPlay() {
        return isAlive() && energy > 0;
    }

    // Play: happiness goes up, but energy and health go down.
    // Returns true if the pet actually played.
    // Returns false if the pet is dead or has no energy (stats stay the same).
    // Clicking Play many times when health is already low can kill the pet.
    public boolean play() {
        if (!canPlay()) {
            return false;
        }
        happiness = clamp(happiness + 20);
        energy = clamp(energy - 20);
        health = clamp(health - 10);
        return true;
    }

    // Sleep: energy recovers; happiness drops slightly (a bit boring).
    public void sleep() {
        if (!isAlive()) {
            return;
        }
        energy = clamp(energy + 25);
        happiness = clamp(happiness - 5);
    }

    // PetApp uses this to decide whether buttons stay enabled
    // and what status message to show.
    public boolean isAlive() {
        return health > 0;
    }

    // Helper so no stat can go below 0 or above 100.
    // Called after every change in eat / play / sleep.
    private int clamp(int value) {
        if (value < 0) {
            return 0;
        }
        if (value > 100) {
            return 100;
        }
        return value;
    }

    // Getters let PetApp read the current numbers to put on the labels.
    // The fields stay private so only Dog methods can change them.
    public String getName() {
        return name;
    }

    public int getHealth() {
        return health;
    }

    public int getEnergy() {
        return energy;
    }

    public int getHappiness() {
        return happiness;
    }
}
