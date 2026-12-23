
import java.util.Vector;

public class Problem2 {
    public static void main(String[] args) {

        Vector<Integer> primes = new Vector<Integer>();

        for (int num = 10; num <= 30; num++) {

            int flag = 0;

            for (int i = 2; i < num; i++) {

                if (num % i == 0) {
                    flag = 1;
                    break;
                }
            }

            if (flag == 0) {
                primes.add(num);
            }
        }

        System.out.println("Primes (10-30): " + primes);
        System.out.println("Count: " + primes.size());
    }
}

