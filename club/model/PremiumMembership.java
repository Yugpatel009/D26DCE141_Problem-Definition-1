package club.model;

public class PremiumMembership extends Membership implements Freezable {
    private static final int MAX_FREEZE_DAYS = 30;
    private int frozenDays = 0;

    public PremiumMembership(String name, int months) throws InvalidDurationException {
        super(name, months);
    }

    public PremiumMembership(String name) throws InvalidDurationException {
        super(name);
    }

    @Override
    public String type() {
        return "PREMIUM";
    }

    @Override
    public double monthlyFee() {
        return 2500;
    }

    @Override
    public double totalFee() {
        double total = super.totalFee();
        if (getMonths() >= 6) {
            total -= total * 0.10;
        }
        return total;
    }

    @Override
    public void freeze(int days) throws FreezeLimitException {
        if (frozenDays + days > MAX_FREEZE_DAYS) {
            throw new FreezeLimitException(
                    "Freeze limit exceeded: only " + (MAX_FREEZE_DAYS - frozenDays) + " day(s) left");
        }
        frozenDays += days;
    }

    @Override
    public int getFrozenDays() {
        return frozenDays;
    }
}
