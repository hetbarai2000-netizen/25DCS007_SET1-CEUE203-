package club.app;

import club.model.*;

public class Main {
     
    public static void main(String[] args) {

        Membership[] m = new Membership[4];

        try {
            m[0] = new BasicMembership("Asha", 3);
            m[1] = new BasicMembership("Ravi");
            m[2] = new PremiumMembership("Meera", 6);
            m[3] = new PremiumMembership("Karan", 12);

            for (Membership x : m) {
                System.out.println("Created: " + x.receipt());
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        try {
            BasicMembership b = new BasicMembership("Tina", 0);
        } catch (InvalidDurationException e) {
            System.out.println("Rejected: " + e.getMessage());
        }

        Membership[] members = m;
        Membership[] freezeTargets = {
                members[2], members[2], members[3], members[0]
        };
        int[] days = {20, 15, 30, 10};

        for (int i = 0; i < freezeTargets.length; i++) {

            Membership obj = freezeTargets[i];

            if (obj instanceof Freezable) {

                try {
                    ((Freezable) obj).freeze(days[i]);
                    System.out.println(obj.getName() +
                            ": frozen " + days[i] + " day(s)");

                } catch (FreezeLimitException e) {
                    System.out.println(obj.getName() +
                            ": " + e.getMessage());
                }

            } else {

                System.out.println(obj.getName() +
                        ": freezing not available for " +
                        obj.type());
            }
        }

        double total = 0;

        for (Membership x : m)
            total += x.totalFee();

        System.out.println("Memberships created: "
                + Membership.getCreated());

        System.out.println("Total fees: Rs. "
                + String.format("%.2f", total));
    }
}