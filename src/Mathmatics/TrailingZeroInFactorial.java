package Mathmatics;

/**
 * Detail in notes
 */
public class TrailingZeroInFactorial {

    public static void main(String[] args) {

        System.out.println(trailingZero1(10));
        System.out.println(trailingZero1(20));
        System.out.println(trailingZero1(28));
        System.out.println(trailingZero1(5));
    }

    //This solution has overflow issue mean if we give input as 20
    //then the factorial of 20 can't be stored into int
    static int trailingZero(int num) {
        int fact = 1;
        int trailingZero = 0;
        for(int i = 2; i <= num ; i++) {
            fact = fact * i;
        }
        System.out.println(fact);
        while ((fact % 10) == 0) {
            trailingZero++;
            fact =fact /10;
        }
        return trailingZero;
    }

    /**
     * Better Solution
     */
    //time = o(logn) as loop has i = i*5
    static  int trailingZero1(int num) {
        int sum = 0;
        for (int i = 5; i <=num; i = i * 5)
        {
            sum = sum + (num/i);
        }
        return sum;
    }

    static int trailingZero2(int num) {
        int divisor = 5;
        int count = 0;
        while (num >= divisor) {
            count = count + num/divisor;
            divisor =divisor*5;
        }
        return count;
    }

}
