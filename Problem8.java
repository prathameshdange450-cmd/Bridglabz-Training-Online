
public class Problem8 {
    public static void main(String[] args) {

        char room = 'D';
        int nights = 3;

        boolean peak = true;
        boolean weekend = true;
        boolean breakfast = true;

        double rate = 0;

        if (room == 'S') {
            rate = 2500;
        }
        else if (room == 'D') {
            rate = 4000;
        }
        else if (room == 'U') {
            rate = 7000;
        }

        if (peak == true) {
            rate = rate + (rate * 25 / 100);
        }

        if (weekend == true) {
            rate = rate + 500;
        }

        if (breakfast == true) {
            rate = rate + 350;
        }

        double total = rate * nights;

        System.out.printf("Nightly Rate : Rs %.2f%n", rate);
        System.out.printf("3-Night Total: Rs %.2f%n", total);
    }
}

