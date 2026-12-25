public class Problem6 {
    public static void main(String[] args) {

        int arr[][] = {
                {1, 1, 1},
                {1, 0, 1},
                {1, 1, 1}
        };

        int row[] = new int[3];
        int col[] = new int[3];

        // First pass: Record original zero positions
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {

                if (arr[i][j] == 0) {
                    row[i] = 1;
                    col[j] = 1;
                }
            }
        }

        // Second pass: Make rows and columns zero
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {

                if (row[i] == 1 || col[j] == 1) {
                    arr[i][j] = 0;
                }
            }
        }

        // Print updated grid
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
}
