public class Problem5 {
    public static void main(String[] args) {

        int arr[] = {-2, 1, -3, 4, -1, 2, 1, -5};

        int maxSum = arr[0];

        for (int i = 0; i < arr.length; i++) {

            int sum = 0;

            for (int j = i; j < arr.length; j++) {

                sum = sum + arr[j];

                if (sum > maxSum) {
                    maxSum = sum;
                }
            }
        }

        System.out.println("Best Unbroken Streak Total: " + maxSum);
    }
}
