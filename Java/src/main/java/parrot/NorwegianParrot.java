package parrot;

public class NorwegianParrot implements Parrot {

    protected double voltage;
    protected boolean isNailed;

    public NorwegianParrot(double voltage, boolean isNailed) {
        this.voltage = voltage;
        this.isNailed = isNailed;
    }

    public double getSpeed() {
        return (isNailed) ? 0 : getBaseSpeed(voltage);
    }

    protected double getBaseSpeed(double voltage) {
        return Math.min(24.0, voltage * getBaseSpeed());
    }

    protected double getBaseSpeed() {
        return 12.0;
    }

    public String getCry() {
        return voltage > 0 ? "Bzzzzzz" : "...";
    }
}
