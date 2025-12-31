package Mathmatics;

public class PrimeNumber {

    public static void main(String[] args) {
        System.out.println(checkPrime3(113
        ));
    }

    /**
     * Navie Method
     *
     * O(n)
     */
    static boolean checkPrime1(int num) {
        if (num == 1) return false;// 1 is not a prime number
        for(int i = 2; i < num; i++)
        {
            if (num%i == 0) return false;
        }
        return true;
    }

    /**
     * Effective Method
     *
     * O(root(n))
     */
    static boolean checkPrime2(int num) {
        if (num == 1) return false;// 1 is not a prime number
        for(int i = 2; i * i <= num; i++) { // Instead of i <= root(num), we are doing i*i < num , both are sames, we can use Math.sqrt()
            if (num%i == 0) return false;
        }
        return true;
    }

    /**
     * More Effective Solution
     */
    static boolean checkPrime3(int num) {
        if (num == 1) return false;// 1 is not a prime number
        if (num == 2 || num == 3) return true; // 2 and 3 are prime number ,
        if ((num % 2 == 0) || (num % 3 == 0)) return false;  // By doing this we can skip 2,3,4,6,8,9,12,14,15,16,18,20.........

        for(int i=5; i * i <= num; i=i+6) {   // Remaining number is check by this 5,11,13,17,19......
            if (num % i == 0 || num % (i+2) == 0) return false; // Here we are check i and i+2
        }
        return true;
    }


}
