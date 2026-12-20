public class Problem4 {
    public static void main(String[] args) {

        int[] temp = {4, 6, 5, 9, 7, 11};

        boolean found = false;

        for (int i = 0; i < temp.length; i++) {

            // Skip negative glitches
            if (temp[i] < -10) {
                continue;
            }

            // Check danger temperature
            if (temp[i] > 8) {

                System.out.println("Danger Spike Detected!");
                System.out.println("Temperature: " + temp[i] + " C");
                System.out.println("Position: " + (i + 1));

                found = true;
                break;
            }
        }

        if (found == false) {
            System.out.println("All Safe");
        }
    }
}
