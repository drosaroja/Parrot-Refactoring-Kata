package parrot;

public class AfricanParrot extends Parrot {

    private final int numberOfCoconuts;

    protected AfricanParrot(int numberOfCoconuts, double voltage, boolean isNailed) {
        super();
        this.numberOfCoconuts = numberOfCoconuts;
    }

    @Override
    public double getSpeed() {
        return Math.max(0, getBaseSpeed() - getLoadFactor() * numberOfCoconuts);
    }

    @Override
    public String getCry() {
        return "Sqaark!";
    }

    protected double getBaseSpeed() {
        return 12.0;
    }

    protected double getLoadFactor() {
        return 9.0;
    }
}
