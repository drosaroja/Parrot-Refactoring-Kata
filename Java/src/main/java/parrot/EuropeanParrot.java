package parrot;

public class EuropeanParrot extends Parrot{

    protected ParrotTypeEnum type;
    protected int numberOfCoconuts;
    protected double voltage;
    protected boolean isNailed;

    public EuropeanParrot(int numberOfCoconuts, double voltage, boolean isNailed) {
        this.type = ParrotTypeEnum.EUROPEAN;
        this.numberOfCoconuts = numberOfCoconuts;
        this.voltage = voltage;
        this.isNailed = isNailed;
    }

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
