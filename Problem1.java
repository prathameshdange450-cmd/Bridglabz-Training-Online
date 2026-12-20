public class Problem1 {
    public static void main(String[] args) {

        int[] tags = {3, 1, 3, 2, 1, 3, 4};

        for (int i = 0; i < tags.length; i++) {

            boolean found = false;

            for (int k = 0; k < i; k++) {
                if (tags[i] == tags[k]) {
                    found = true;
                    break;
                }
            }

            if (found == false) {

                int count = 0;

                for (int j = 0; j < tags.length; j++) {
                    if (tags[i] == tags[j]) {
                        count++;
                    }
                }

                System.out.println(tags[i] + " -> " + count + " player(s)");
            }
        }
    }
}