
public class Problem1 {
    public static void main(String[] args) {

        int usage = 65;
        double usageCharge = 0;
        double rebate = 0;
        double levy = 0;
        double totalBill = 0;

        // Progressive slab calculation
        if (usage <= 20) {
            usageCharge = usage * 15;
        }
        else if (usage <= 50) {
            usageCharge = (20 * 15) + (usage - 20) * 28;
        }
        else {
            usageCharge = (20 * 15) + (30 * 28)
                    + (usage - 50) * 42;
        }

        // Rebate calculation
        if (usage < 15) {
            rebate = 100;
        }

        // Levy calculation
        if (usage > 60) {
            levy = usageCharge * 0.12;
        }

        // Final bill
        totalBill = usageCharge + levy - rebate;

        System.out.println("Usage Charge: Rs " + usageCharge);
        System.out.println("Levy (12%): Rs " + levy);
        System.out.println("Total: Rs " + totalBill);
    }
}

