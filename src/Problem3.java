
public class Problem3 {
    public static void main(String[] args) {

        int[] arr = {0, 14, 0, 28, 9, 0, 35};

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] != 0) {

                for (int j = i; j > 0; j--) {

                    if (arr[j - 1] == 0) {
                        int temp = arr[j];
                        arr[j] = arr[j - 1];
                        arr[j - 1] = temp;
                    }
                }
            }
        }

        System.out.print("Compacted Row: ");

        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}

