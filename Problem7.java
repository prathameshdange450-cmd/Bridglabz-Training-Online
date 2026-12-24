
public class Problem7 {
    public static void main(String[] args) {

        int a = 1;
        int b = -5;
        int c = 6;

        double D = b * b - 4 * a * c;

        System.out.println("Discriminant: " + D);

        if (D > 0) {

            double root1 = (-b + Math.sqrt(D)) / (2 * a);
            double root2 = (-b - Math.sqrt(D)) / (2 * a);

            System.out.println("Nature: Two Real Roots");
            System.out.printf("Root 1: %.2f%n", root1);
            System.out.printf("Root 2: %.2f%n", root2);

        } else if (D == 0) {

            double root = -b / (2.0 * a);

            System.out.println("Nature: One Repeated Root");
            System.out.printf("Root: %.2f%n", root);

        } else {

            System.out.println("Nature: Complex (No Real Roots)");

        }
    }
}
