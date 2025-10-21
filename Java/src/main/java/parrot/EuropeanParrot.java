package parrot;

public class EuropeanParrot extends Parrot {

    protected EuropeanParrot(int numberOfCoconuts, double voltage, boolean isNailed) {
        super();
    }

    @Override
    public double getSpeed() {
        return getBaseSpeed();
    }

    @Override
    public String getCry() {
        return "Sqoork!";
    }

    protected double getBaseSpeed() {
        return 12.0;
    }
}
