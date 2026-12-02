package club.app;

import club.model.*;

public class Main {
    public static void main(String[] args) {
        Membership[] memberships = new Membership[4];
        try {
            memberships[0] = new BasicMembership("Asha", 3);
            memberships[1] = new BasicMembership("Ravi");
            memberships[2] = new PremiumMembership("Meera", 6);
            memberships[3] = new PremiumMembership("Karan", 12);
        } catch (InvalidDurationException e) {
            System.out.println("Rejected: " + e.getMessage());
        }

        for (Membership member : memberships) {
            if (member != null) {
                System.out.println("Created: " + member.receipt());
            }
        }

        try {
            Freezable meera = (Freezable) memberships[2];
            Freezable karan = (Freezable) memberships[3];
            meera.freeze(20);
            System.out.println("Meera: frozen " + meera.getFrozenDays() + " day(s)");
            meera.freeze(15);
            System.out.println("Meera: frozen " + meera.getFrozenDays() + " day(s)");
            karan.freeze(30);
            System.out.println("Karan: frozen " + karan.getFrozenDays() + " day(s)");
        } catch (FreezeLimitException e) {
            System.out.println(e.getMessage());
        }

        if (memberships[0] instanceof Freezable) {
            try {
                Freezable asha = (Freezable) memberships[0];
                asha.freeze(10);
                System.out.println("Asha: frozen " + asha.getFrozenDays() + " day(s)");
            } catch (FreezeLimitException e) {
                System.out.println("Asha: " + e.getMessage());
            }
        } else {
            System.out.println("Asha: freezing is available only for Premium memberships");
        }

        System.out.println("Memberships created: " + Membership.getCreated());
        double totalFees = 0;
        for (Membership member : memberships) {
            if (member != null) {
                totalFees += member.totalFee();
            }
        }
        System.out.printf("Total fees: Rs. %.2f%n", totalFees);
    }
}
