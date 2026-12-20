public class Problem3 {
    public static void main(String[] args) {

        int[][] marks = {
            {80, 70, 90},
            {60, 80, 70},
            {100, 90, 80}
        };

        // Row Averages (Student Averages)
        for (int i = 0; i < 3; i++) {

            int total = 0;

            for (int j = 0; j < 3; j++) {
                total = total + marks[i][j];
            }

            double avg = total / 3.0;

            System.out.printf("Student " + (i + 1) + " Avg: %.2f | ", avg);
        }

        System.out.println();

        // Column Averages (Subject Averages)
        for (int j = 0; j < 3; j++) {

            int total = 0;

            for (int i = 0; i < 3; i++) {
                total = total + marks[i][j];
            }

            double avg = total / 3.0;

            System.out.printf("Subject " + (j + 1) + " Avg: %.2f | ", avg);
        }
    }
}
