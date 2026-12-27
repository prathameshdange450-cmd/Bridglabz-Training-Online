public class Problem3 {
    public static void main(String[] args) {

        int[][] arr = {
                {8, 1, 6},
                {3, 5, 7},
                {4, 9, 2}
        };

        int target = 0;

        // Calculate Row 1 sum
        for (int j = 0; j < 3; j++) {
            target = target + arr[0][j];
        }

        boolean magic = true;

        // Check all row sums
        for (int i = 0; i < 3; i++) {
            int sum = 0;

            for (int j = 0; j < 3; j++) {
                sum = sum + arr[i][j];
            }

            if (sum != target) {
                magic = false;
                break;
            }
        }

        // Check all column sums
        if (magic) {
            for (int j = 0; j < 3; j++) {
                int sum = 0;

                for (int i = 0; i < 3; i++) {
                    sum = sum + arr[i][j];
                }

                if (sum != target) {
                    magic = false;
                    break;
                }
            }
        }

        // Check diagonals
        if (magic) {
            int diagonal1 = 0;
            int diagonal2 = 0;

            for (int i = 0; i < 3; i++) {
                diagonal1 = diagonal1 + arr[i][i];
                diagonal2 = diagonal2 + arr[i][2 - i];
            }

            if (diagonal1 != target || diagonal2 != target) {
                magic = false;
            }
        }

        // Print result
        if (magic) {
            System.out.println("Magic Square Check: Valid (Target Sum: " + target + ")");
        } else {
            System.out.println("Magic Square Check: Not Magic");
        }
    }
}
