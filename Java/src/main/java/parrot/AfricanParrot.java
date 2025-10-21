package parrot;

public class AfricanParrot implements Parrot {

    private final int numberOfCoconuts;

    public AfricanParrot(int numberOfCoconuts) {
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
