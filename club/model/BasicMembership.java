package club.model;

public class BasicMembership extends Membership {
    public BasicMembership(String name, int months) throws InvalidDurationException {
        super(name, months);
    }

    public BasicMembership(String name) throws InvalidDurationException {
        super(name);
    }

    @Override
    public String type() {
        return "BASIC";
    }

    @Override
    public double monthlyFee() {
        return 1000;
    }
}
