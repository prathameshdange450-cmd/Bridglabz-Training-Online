
import java.util.Scanner;
import java.util.Arrays;

        public class Practice {

            static Scanner sc = new Scanner(System.in);

            public static void main(String[] args) {

                // Problem 1
                studentVoting();

                // Problem 2
                positiveNegativeZero();

                // Problem 3
                multiplicationTable();

                // Problem 4
                storeNumbersAndSum();

                // Problem 5
                multiplicationTable6To9();

                // Problem 6
                meanHeight();

                // Problem 7
                oddEvenArrays();

                // Problem 8
                findFactors();

                // Problem 9
                twoDToOneDArray();

                // Problem 10
                fizzBuzz();
            }

            // 1. Student Voting Eligibility
            static void studentVoting() {

                System.out.println("\n--- Problem 1: Voting Eligibility ---");

                int[] age = new int[10];

                for (int i = 0; i < age.length; i++) {
                    System.out.print("Enter age of student " + (i + 1) + ": ");
                    age[i] = sc.nextInt();
                }

                for (int i = 0; i < age.length; i++) {

                    if (age[i] < 0) {
                        System.out.println("Invalid age: " + age[i]);
                    }
                    else if (age[i] >= 18) {
                        System.out.println("The student with age " + age[i] + " can vote.");
                    }
                    else {
                        System.out.println("The student with age " + age[i] + " cannot vote.");
                    }
                }
            }

            // 2. Positive, Negative, Zero, Even and Odd
            static void positiveNegativeZero() {

                System.out.println("\n--- Problem 2: Number Classification ---");

                int[] arr = new int[5];

                for (int i = 0; i < arr.length; i++) {
                    System.out.print("Enter number " + (i + 1) + ": ");
                    arr[i] = sc.nextInt();
                }

                for (int i = 0; i < arr.length; i++) {

                    if (arr[i] > 0) {

                        System.out.print(arr[i] + " is positive");

                        if (arr[i] % 2 == 0) {
                            System.out.println(" and even.");
                        }
                        else {
                            System.out.println(" and odd.");
                        }

                    }
                    else if (arr[i] < 0) {
                        System.out.println(arr[i] + " is negative.");
                    }
                    else {
                        System.out.println("Number is zero.");
                    }
                }

                if (arr[0] == arr[4]) {
                    System.out.println("First and last elements are equal.");
                }
                else if (arr[0] > arr[4]) {
                    System.out.println("First element is greater than last element.");
                }
                else {
                    System.out.println("First element is less than last element.");
                }
            }

            // 3. Multiplication Table
            static void multiplicationTable() {

                System.out.println("\n--- Problem 3: Multiplication Table ---");

                System.out.print("Enter a number: ");
                int number = sc.nextInt();

                int[] result = new int[10];

                for (int i = 1; i <= 10; i++) {
                    result[i - 1] = number * i;
                }

                for (int i = 0; i < result.length; i++) {
                    System.out.println(number + " * " + (i + 1) + " = " + result[i]);
                }
            }

            // 4. Store Numbers and Calculate Sum
            static void storeNumbersAndSum() {

                System.out.println("\n--- Problem 4: Store Numbers and Sum ---");

                double[] numbers = new double[10];

                double total = 0.0;
                int index = 0;

                while (true) {

                    if (index == numbers.length) {
                        break;
                    }

                    System.out.print("Enter a number (0 or negative to stop): ");
                    double num = sc.nextDouble();

                    if (num <= 0) {
                        break;
                    }

                    numbers[index] = num;
                    index++;
                }

                System.out.println("Entered numbers:");

                for (int i = 0; i < index; i++) {
                    System.out.println(numbers[i]);
                    total = total + numbers[i];
                }

                System.out.println("Total sum = " + total);
            }

            // 5. Multiplication Table from 6 to 9
            static void multiplicationTable6To9() {

                System.out.println("\n--- Problem 5: Multiplication Table 6 to 9 ---");

                System.out.print("Enter a number: ");
                int number = sc.nextInt();

                int[] multiplicationResult = new int[4];

                for (int i = 6; i <= 9; i++) {
                    multiplicationResult[i - 6] = number * i;
                }

                for (int i = 6; i <= 9; i++) {
                    System.out.println(number + " * " + i + " = "
                            + multiplicationResult[i - 6]);
                }
            }

            // 6. Mean Height of Football Players
            static void meanHeight() {

                System.out.println("\n--- Problem 6: Mean Height ---");

                double[] heights = new double[11];

                double sum = 0;

                for (int i = 0; i < heights.length; i++) {
                    System.out.print("Enter height of player " + (i + 1) + ": ");
                    heights[i] = sc.nextDouble();
                }

                for (int i = 0; i < heights.length; i++) {
                    sum = sum + heights[i];
                }

                double mean = sum / heights.length;

                System.out.println("Total height = " + sum);
                System.out.println("Mean height = " + mean);
            }

            // 7. Separate Odd and Even Numbers
            static void oddEvenArrays() {

                System.out.println("\n--- Problem 7: Odd and Even Arrays ---");

                System.out.print("Enter a natural number: ");
                int number = sc.nextInt();

                if (number <= 0) {
                    System.out.println("Invalid input. Enter a natural number.");
                    return;
                }

                int[] even = new int[number / 2 + 1];
                int[] odd = new int[number / 2 + 1];

                int evenIndex = 0;
                int oddIndex = 0;

                for (int i = 1; i <= number; i++) {

                    if (i % 2 == 0) {
                        even[evenIndex] = i;
                        evenIndex++;
                    }
                    else {
                        odd[oddIndex] = i;
                        oddIndex++;
                    }
                }

                System.out.println("Even numbers:");

                for (int i = 0; i < evenIndex; i++) {
                    System.out.print(even[i] + " ");
                }

                System.out.println("\nOdd numbers:");

                for (int i = 0; i < oddIndex; i++) {
                    System.out.print(odd[i] + " ");
                }

                System.out.println();
            }

            // 8. Find Factors of a Number
            static void findFactors() {

                System.out.println("\n--- Problem 8: Find Factors ---");

                System.out.print("Enter a positive number: ");
                int number = sc.nextInt();

                if (number <= 0) {
                    System.out.println("Invalid number.");
                    return;
                }

                int maxFactor = 10;
                int[] factors = new int[maxFactor];

                int index = 0;

                for (int i = 1; i <= number; i++) {

                    if (number % i == 0) {

                        if (index == maxFactor) {

                            maxFactor = maxFactor * 2;

                            int[] temp = new int[maxFactor];

                            for (int j = 0; j < factors.length; j++) {
                                temp[j] = factors[j];
                            }

                            factors = temp;
                        }

                        factors[index] = i;
                        index++;
                    }
                }

                System.out.println("Factors of " + number + ":");

                for (int i = 0; i < index; i++) {
                    System.out.print(factors[i] + " ");
                }

                System.out.println();
            }

            // 9. Convert 2D Array into 1D Array
            static void twoDToOneDArray() {

                System.out.println("\n--- Problem 9: 2D Array to 1D Array ---");

                System.out.print("Enter number of rows: ");
                int rows = sc.nextInt();

                System.out.print("Enter number of columns: ");
                int cols = sc.nextInt();

                if (rows <= 0 || cols <= 0) {
                    System.out.println("Invalid matrix size.");
                    return;
                }

                int[][] matrix = new int[rows][cols];

                System.out.println("Enter matrix elements:");

                for (int i = 0; i < rows; i++) {

                    for (int j = 0; j < cols; j++) {

                        System.out.print("Enter element: ");
                        matrix[i][j] = sc.nextInt();
                    }
                }

                int[] array = new int[rows * cols];

                int index = 0;

                for (int i = 0; i < rows; i++) {

                    for (int j = 0; j < cols; j++) {

                        array[index] = matrix[i][j];
                        index++;
                    }
                }

                System.out.println("2D Array:");

                for (int i = 0; i < rows; i++) {
                    System.out.println(Arrays.toString(matrix[i]));
                }

                System.out.println("1D Array:");
                System.out.println(Arrays.toString(array));
            }

            // 10. FizzBuzz
            static void fizzBuzz() {

                System.out.println("\n--- Problem 10: FizzBuzz ---");

                System.out.print("Enter a positive number: ");
                int number = sc.nextInt();

                if (number <= 0) {
                    System.out.println("Invalid input. Enter a positive number.");
                    return;
                }

                String[] result = new String[number];

                for (int i = 1; i <= number; i++) {

                    if (i % 3 == 0 && i % 5 == 0) {
                        result[i - 1] = "FizzBuzz";
                    }
                    else if (i % 3 == 0) {
                        result[i - 1] = "Fizz";
                    }
                    else if (i % 5 == 0) {
                        result[i - 1] = "Buzz";
                    }
                    else {
                        result[i - 1] = String.valueOf(i);
                    }
                }

                for (int i = 0; i < result.length; i++) {
                    System.out.println("Position " + (i + 1) + " = " + result[i]);
                }
            }
        }


