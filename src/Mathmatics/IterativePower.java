package Mathmatics;

public class IterativePower {
    public static void main(String[] args) {

        /**
         * First way
         */
        System.out.println(Math.pow(3,4));


        System.out.println(iterativePower(3,4));

        System.out.println(iterativePower3(3,4));
    }

    /**
     * Navie way
     */
    public static int iterativePower(int x, int n) {
        int res = 1;
        for(int i = 0; i < n; i++) {
            res = res * x;
        }
        return res;
    }

    /**
     * Effective Way
     */
    public static int iterativePower3(int x, int n) {
        int result = 1;
        while (n > 0) {
            if (n % 2 != 0) { // Check for odd
                result = result * x;
            }
            x = x * x;
            n = n/2;
        }
        return result;
    }
}

