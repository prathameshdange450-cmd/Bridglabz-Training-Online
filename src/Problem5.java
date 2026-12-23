
public class Problem5 {
    public static void main(String[] args) {

        int[] arr = {10, 20, 30, 40, 50, 60};

        int k = 2;
        int n = arr.length;

        k = k % n;

        int[] temp = new int[n];

        int j = 0;

        for (int i = k; i < n; i++) {
            temp[j] = arr[i];
            j++;
        }


        for (int i = 0; i < k; i++) {
            temp[j] = arr[i];
            j++;
        }


        for (int i = 0; i < n; i++) {
            arr[i] = temp[i];
        }

        System.out.print("Updated Shelf: [");

        for (int i = 0; i < n; i++) {
            System.out.print(arr[i]);

            if (i < n - 1) {
                System.out.print(", ");
            }
        }

        System.out.println("]");
    }
}

