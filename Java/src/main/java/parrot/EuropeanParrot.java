package parrot;

public class EuropeanParrot implements Parrot {

    @Override
    public double getSpeed() {
        return getBaseSpeed();
    }

    @Override
    public String getCry() {
        return "Sqoork!";
    }

    private double getBaseSpeed() {
        return 12.0;
    }
}
