package Mathmatics;

import java.util.TreeSet;

public class DivisorOfNumber {

    public static void main(String[] args) {
        divisorOfNumber3(100);
    }

    /**
     * Naive Approach
     *
     * O(n)
     */
    public static void divisorOfNumber(int num) {
        for (int i = 1; i <= num ; i++) {
            if(num % i == 0) {
                System.out.println(i);
            }
        }
    }

    /**
     * Efficient way
     */
    public static void divisorOfNumber2(int num) {
        for(int i = 1; i * i <= num ; i++) {
            if ( num % i ==0) {
                System.out.println(i);

                if (i != num / i) {               // This Condition because for ex: 25 = 5 * 5 ; 5 would print 2 times
                    System.out.println(num / i);
                }
            }
        }
    }

    /**
     * Print in sorted order
     */
    public static void divisorOfNumber3(int num) {
        // First print divisor from 1 to root(num)
        for(int i =1; i * i < num; i++) {
            if(num % i == 0)
            {
                System.out.println(i);
            }
        }
        // Then print divisor from root(num) to num
        for(int i = (int)Math.sqrt(num); i >=1 ; i--) {  // To find square root in java use Math.sqrt()
            if (num % i==0){
                System.out.println(num/i);
            }
        }

    }

    /**
     * Print in sorted order Java way
     */
    public static void divisorOfNumber4(int num) {
        TreeSet<Integer> set = new TreeSet<>();
        for(int i =1; i * i <= num; i++) {
            if(num % i == 0)
            {
                set.add(i);
                set.add(num/i);
            }
        }
        System.out.println(set);

    }

}
