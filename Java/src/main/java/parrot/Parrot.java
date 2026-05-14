package parrot;

public abstract class Parrot {

    private final int numberOfCoconuts;
    private final double voltage;
    private final boolean isNailed;

    public Parrot(int numberOfCoconuts, double voltage, boolean isNailed) {
        this.numberOfCoconuts = numberOfCoconuts;
        this.voltage = voltage;
        this.isNailed = isNailed;
    }

    abstract public double getSpeed();

    protected double getBaseSpeed() {
        return 12.0;
    }

    abstract public String getCry();
}
