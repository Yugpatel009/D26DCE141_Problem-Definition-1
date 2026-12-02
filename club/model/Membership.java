package club.model;

public abstract class Membership {
    private static int counter = 1000;
    private String id;
    private String name;
    private int months;

    public Membership(String name, int months) throws InvalidDurationException {
        if (months < 1 || months > 24) {
            throw new InvalidDurationException("Invalid duration: " + months + " (allowed 1 to 24)");
        }
        this.id = "FC" + String.format("%03d", counter++);
        this.name = name;
        this.months = months;
    }

    public Membership(String name) throws InvalidDurationException {
        this(name, 1);
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getMonths() {
        return months;
    }

    public abstract String type();

    public abstract double monthlyFee();

    public double totalFee() {
        return monthlyFee() * months;
    }

    public String receipt() {
        return id + " " + name + " " + type() + " " + months + " month(s) Rs. " + String.format("%.2f", totalFee());
    }

    public static int getCreated() {
        return counter - 1000;
    }
}