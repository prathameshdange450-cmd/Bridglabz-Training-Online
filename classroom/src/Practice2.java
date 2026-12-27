
import java.util.Scanner;
import java.util.Arrays;

public class Practice2 {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        // Problem 1
        employeeBonus();

        // Problem 2
        youngestAndTallest();

        // Problem 3
        largestAndSecondLargest();

        // Problem 4
        reverseNumber();

        // Problem 6: BMI using separate arrays
        calculateBMI();

        // Problem 7: BMI using 2D array
        calculateBMIUsing2D();

        // Problem 8: Student Marks and Grades
        studentGrades();

        // Problem 9: Student Marks using 2D array
        studentGradesUsing2D();

        // Problem 10: Frequency of Digits
        digitFrequency();
    }

    // 1. Employee Bonus Calculation
    static void employeeBonus() {

        System.out.println("\n--- Problem 1: Employee Bonus ---");

        double[][] employee = new double[10][2];

        double[] bonus = new double[10];
        double[] newSalary = new double[10];

        double totalBonus = 0;
        double totalOldSalary = 0;
        double totalNewSalary = 0;

        for (int i = 0; i < 10; i++) {

            while (true) {

                System.out.print("Enter salary of employee " + (i + 1) + ": ");
                double salary = sc.nextDouble();

                System.out.print("Enter years of service: ");
                double years = sc.nextDouble();

                if (salary <= 0 || years < 0) {
                    System.out.println("Invalid input. Enter again.");
                }
                else {
                    employee[i][0] = salary;
                    employee[i][1] = years;
                    break;
                }
            }
        }

        for (int i = 0; i < 10; i++) {

            double salary = employee[i][0];
            double years = employee[i][1];

            if (years > 5) {
                bonus[i] = salary * 0.05;
            }
            else {
                bonus[i] = salary * 0.02;
            }

            newSalary[i] = salary + bonus[i];

            totalBonus += bonus[i];
            totalOldSalary += salary;
            totalNewSalary += newSalary[i];
        }

        System.out.println("\nEmployee Details:");

        for (int i = 0; i < 10; i++) {

            System.out.println("Employee " + (i + 1));
            System.out.println("Old Salary: " + employee[i][0]);
            System.out.println("Bonus: " + bonus[i]);
            System.out.println("New Salary: " + newSalary[i]);
        }

        System.out.println("\nTotal Bonus = " + totalBonus);
        System.out.println("Total Old Salary = " + totalOldSalary);
        System.out.println("Total New Salary = " + totalNewSalary);
    }

    // 2. Youngest and Tallest Friend
    static void youngestAndTallest() {

        System.out.println("\n--- Problem 2: Youngest and Tallest ---");

        String[] names = {"Amar", "Akbar", "Anthony"};

        int[] age = new int[3];
        double[] height = new double[3];

        for (int i = 0; i < 3; i++) {

            System.out.print("Enter age of " + names[i] + ": ");
            age[i] = sc.nextInt();

            System.out.print("Enter height of " + names[i] + ": ");
            height[i] = sc.nextDouble();
        }

        int youngest = 0;
        int tallest = 0;

        for (int i = 1; i < 3; i++) {

            if (age[i] < age[youngest]) {
                youngest = i;
            }

            if (height[i] > height[tallest]) {
                tallest = i;
            }
        }

        System.out.println("Youngest friend: " + names[youngest]);
        System.out.println("Age: " + age[youngest]);

        System.out.println("Tallest friend: " + names[tallest]);
        System.out.println("Height: " + height[tallest]);
    }

    // 3. Largest and Second Largest Digit
    // Dynamic array increases by 10 when full
    static void largestAndSecondLargest() {

        System.out.println("\n--- Problem 3: Largest and Second Largest ---");

        System.out.print("Enter a number: ");
        long number = sc.nextLong();

        long tempNumber = Math.abs(number);

        int maxDigit = 10;
        int[] digits = new int[maxDigit];

        int index = 0;

        if (tempNumber == 0) {
            digits[index++] = 0;
        }

        while (tempNumber != 0) {

            int digit = (int)(tempNumber % 10);

            if (index == maxDigit) {

                maxDigit = maxDigit + 10;

                int[] temp = new int[maxDigit];

                for (int i = 0; i < digits.length; i++) {
                    temp[i] = digits[i];
                }

                digits = temp;
            }

            digits[index] = digit;
            index++;

            tempNumber = tempNumber / 10;
        }

        int largest = -1;
        int secondLargest = -1;

        for (int i = 0; i < index; i++) {

            if (digits[i] > largest) {
                secondLargest = largest;
                largest = digits[i];
            }
            else if (digits[i] < largest && digits[i] > secondLargest) {
                secondLargest = digits[i];
            }
        }

        System.out.println("Digits: ");

        for (int i = 0; i < index; i++) {
            System.out.print(digits[i] + " ");
        }

        System.out.println("\nLargest digit = " + largest);

        if (secondLargest == -1) {
            System.out.println("No distinct second largest digit.");
        }
        else {
            System.out.println("Second largest digit = " + secondLargest);
        }
    }

    // 4. Reverse Number Using Array
    static void reverseNumber() {

        System.out.println("\n--- Problem 4: Reverse Number ---");

        System.out.print("Enter a number: ");
        long number = sc.nextLong();

        long tempNumber = Math.abs(number);

        int count = 0;

        long temp = tempNumber;

        if (temp == 0) {
            count = 1;
        }

        while (temp != 0) {
            count++;
            temp = temp / 10;
        }

        int[] digits = new int[count];
        int[] reverse = new int[count];

        for (int i = 0; i < count; i++) {

            digits[i] = (int)(tempNumber % 10);
            tempNumber = tempNumber / 10;
        }

        for (int i = 0; i < count; i++) {
            reverse[i] = digits[count - 1 - i];
        }

        System.out.println("Original Digits:");

        for (int i = 0; i < count; i++) {
            System.out.print(digits[i] + " ");
        }

        System.out.println("\nReversed Array:");

        for (int i = 0; i < count; i++) {
            System.out.print(reverse[i] + " ");
        }

        System.out.println();
    }

    // 6. BMI Calculation Using Separate Arrays
    static void calculateBMI() {

        System.out.println("\n--- Problem 6: BMI Calculation ---");

        System.out.print("Enter number of persons: ");
        int number = sc.nextInt();

        if (number <= 0) {
            System.out.println("Invalid number of persons.");
            return;
        }

        double[] weight = new double[number];
        double[] height = new double[number];
        double[] bmi = new double[number];

        String[] weightStatus = new String[number];

        for (int i = 0; i < number; i++) {

            while (true) {

                System.out.print("Enter weight in kg for person " + (i + 1) + ": ");
                weight[i] = sc.nextDouble();

                System.out.print("Enter height in meters: ");
                height[i] = sc.nextDouble();

                if (weight[i] <= 0 || height[i] <= 0) {
                    System.out.println("Enter positive values.");
                }
                else {
                    break;
                }
            }
        }

        for (int i = 0; i < number; i++) {

            bmi[i] = weight[i] / (height[i] * height[i]);

            if (bmi[i] <= 18.4) {
                weightStatus[i] = "Underweight";
            }
            else if (bmi[i] <= 24.9) {
                weightStatus[i] = "Normal";
            }
            else if (bmi[i] <= 39.9) {
                weightStatus[i] = "Overweight";
            }
            else {
                weightStatus[i] = "Obese";
            }
        }

        System.out.println("\nPerson Details:");

        for (int i = 0; i < number; i++) {

            System.out.println("Person " + (i + 1));
            System.out.println("Height = " + height[i]);
            System.out.println("Weight = " + weight[i]);
            System.out.println("BMI = " + bmi[i]);
            System.out.println("Status = " + weightStatus[i]);
        }
    }

    // 7. BMI Calculation Using 2D Array
    static void calculateBMIUsing2D() {

        System.out.println("\n--- Problem 7: BMI Using 2D Array ---");

        System.out.print("Enter number of persons: ");
        int number = sc.nextInt();

        if (number <= 0) {
            System.out.println("Invalid number of persons.");
            return;
        }

        // Column 0 = Weight
        // Column 1 = Height
        // Column 2 = BMI

        double[][] personData = new double[number][3];

        String[] weightStatus = new String[number];

        for (int i = 0; i < number; i++) {

            while (true) {

                System.out.print("Enter weight in kg: ");
                personData[i][0] = sc.nextDouble();

                System.out.print("Enter height in meters: ");
                personData[i][1] = sc.nextDouble();

                if (personData[i][0] <= 0 || personData[i][1] <= 0) {
                    System.out.println("Enter positive values.");
                }
                else {
                    break;
                }
            }
        }

        for (int i = 0; i < number; i++) {

            double weight = personData[i][0];
            double height = personData[i][1];

            double bmi = weight / (height * height);

            personData[i][2] = bmi;

            if (bmi <= 18.4) {
                weightStatus[i] = "Underweight";
            }
            else if (bmi <= 24.9) {
                weightStatus[i] = "Normal";
            }
            else if (bmi <= 39.9) {
                weightStatus[i] = "Overweight";
            }
            else {
                weightStatus[i] = "Obese";
            }
        }

        System.out.println("\nPerson Details:");

        for (int i = 0; i < number; i++) {

            System.out.println("Person " + (i + 1));
            System.out.println("Weight = " + personData[i][0]);
            System.out.println("Height = " + personData[i][1]);
            System.out.println("BMI = " + personData[i][2]);
            System.out.println("Status = " + weightStatus[i]);
        }
    }

    // 8. Student Marks, Percentage and Grade
    static void studentGrades() {

        System.out.println("\n--- Problem 8: Student Grades ---");

        System.out.print("Enter number of students: ");
        int number = sc.nextInt();

        if (number <= 0) {
            System.out.println("Invalid number of students.");
            return;
        }

        int[] physics = new int[number];
        int[] chemistry = new int[number];
        int[] maths = new int[number];

        double[] percentage = new double[number];

        String[] grade = new String[number];

        for (int i = 0; i < number; i++) {

            while (true) {

                System.out.println("\nStudent " + (i + 1));

                System.out.print("Enter Physics marks: ");
                physics[i] = sc.nextInt();

                System.out.print("Enter Chemistry marks: ");
                chemistry[i] = sc.nextInt();

                System.out.print("Enter Maths marks: ");
                maths[i] = sc.nextInt();

                if (physics[i] < 0 || chemistry[i] < 0 || maths[i] < 0) {
                    System.out.println("Negative marks are invalid. Enter again.");
                }
                else {
                    break;
                }
            }
        }

        for (int i = 0; i < number; i++) {

            int total = physics[i] + chemistry[i] + maths[i];

            percentage[i] = total / 3.0;

            if (percentage[i] >= 80) {
                grade[i] = "A";
            }
            else if (percentage[i] >= 70) {
                grade[i] = "B";
            }
            else if (percentage[i] >= 60) {
                grade[i] = "C";
            }
            else if (percentage[i] >= 50) {
                grade[i] = "D";
            }
            else if (percentage[i] >= 40) {
                grade[i] = "E";
            }
            else {
                grade[i] = "R";
            }
        }

        System.out.println("\nStudent Results:");

        for (int i = 0; i < number; i++) {

            System.out.println("\nStudent " + (i + 1));
            System.out.println("Physics = " + physics[i]);
            System.out.println("Chemistry = " + chemistry[i]);
            System.out.println("Maths = " + maths[i]);
            System.out.println("Percentage = " + percentage[i]);
            System.out.println("Grade = " + grade[i]);
        }
    }

    // 9. Student Marks Using 2D Array
    static void studentGradesUsing2D() {

        System.out.println("\n--- Problem 9: Grades Using 2D Array ---");

        System.out.print("Enter number of students: ");
        int number = sc.nextInt();

        if (number <= 0) {
            System.out.println("Invalid number of students.");
            return;
        }

        // Column 0 = Physics
        // Column 1 = Chemistry
        // Column 2 = Maths

        int[][] marks = new int[number][3];

        double[] percentage = new double[number];

        String[] grade = new String[number];

        for (int i = 0; i < number; i++) {

            while (true) {

                System.out.println("\nStudent " + (i + 1));

                System.out.print("Enter Physics marks: ");
                marks[i][0] = sc.nextInt();

                System.out.print("Enter Chemistry marks: ");
                marks[i][1] = sc.nextInt();

                System.out.print("Enter Maths marks: ");
                marks[i][2] = sc.nextInt();

                if (marks[i][0] < 0 || marks[i][1] < 0 || marks[i][2] < 0) {
                    System.out.println("Negative marks are invalid. Enter again.");
                }
                else {
                    break;
                }
            }
        }

        for (int i = 0; i < number; i++) {

            int total = 0;

            for (int j = 0; j < 3; j++) {
                total = total + marks[i][j];
            }

            percentage[i] = total / 3.0;

            if (percentage[i] >= 80) {
                grade[i] = "A";
            }
            else if (percentage[i] >= 70) {
                grade[i] = "B";
            }
            else if (percentage[i] >= 60) {
                grade[i] = "C";
            }
            else if (percentage[i] >= 50) {
                grade[i] = "D";
            }
            else if (percentage[i] >= 40) {
                grade[i] = "E";
            }
            else {
                grade[i] = "R";
            }
        }

        System.out.println("\nStudent Results:");

        for (int i = 0; i < number; i++) {

            System.out.println("\nStudent " + (i + 1));

            System.out.println("Physics = " + marks[i][0]);
            System.out.println("Chemistry = " + marks[i][1]);
            System.out.println("Maths = " + marks[i][2]);

            System.out.println("Percentage = " + percentage[i]);
            System.out.println("Grade = " + grade[i]);
        }
    }

    // 10. Frequency of Each Digit
    static void digitFrequency() {

        System.out.println("\n--- Problem 10: Digit Frequency ---");

        System.out.print("Enter a number: ");
        long number = sc.nextLong();

        long tempNumber = Math.abs(number);

        int count = 0;

        long temp = tempNumber;

        if (temp == 0) {
            count = 1;
        }

        while (temp != 0) {
            count++;
            temp = temp / 10;
        }

        int[] digits = new int[count];

        for (int i = 0; i < count; i++) {

            digits[i] = (int)(tempNumber % 10);

            tempNumber = tempNumber / 10;
        }

        int[] frequency = new int[10];

        for (int i = 0; i < digits.length; i++) {

            int digit = digits[i];

            frequency[digit]++;
        }

        System.out.println("\nDigit Frequency:");

        for (int i = 0; i < frequency.length; i++) {

            if (frequency[i] > 0) {
                System.out.println(i + " occurs " + frequency[i] + " times.");
            }
        }
    }
}

