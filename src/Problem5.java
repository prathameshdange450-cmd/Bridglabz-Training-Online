
import java.util.Arrays;

public class Problem5 {
    public static void main(String[] args) {

        int[] a = {10, 20, 20, 30, 50};
        int[] b = {20, 30, 30, 40, 50};

        int i = 0;
        int j = 0;

        int[] result = new int[a.length];
        int k = 0;

        while (i < a.length && j < b.length) {

            if (a[i] == b[j]) {

                // Avoid duplicate common elements
                if (k == 0 || result[k - 1] != a[i]) {
                    result[k] = a[i];
                    k++;
                }

                i++;
                j++;
            }
            else if (a[i] < b[j]) {
                i++;
            }
            else {
                j++;
            }
        }

        System.out.print("Unique Shared Codes: [");

        for (int x = 0; x < k; x++) {
            System.out.print(result[x]);

            if (x < k - 1) {
                System.out.print(", ");
            }
        }

        System.out.println("]");
    }
}

