package parrot;

public class EuropeanParrot implements Parrot {

    public double getSpeed() {
        return getBaseSpeed();
    }

    protected double getBaseSpeed() {
        return 12.0;
    }

    public String getCry() {
        return "Sqoork!";
    }
}
