package parrot;

public abstract class Parrot {

    abstract public double getSpeed();

    protected double getBaseSpeed() {
        return 12.0;
    }

    abstract public String getCry();
}
