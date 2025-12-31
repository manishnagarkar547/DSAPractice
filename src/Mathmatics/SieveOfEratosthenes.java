package Mathmatics;

import java.util.Arrays;

public class SieveOfEratosthenes {
    public static void main(String[] args) {
        primeNumberToThatNumber2(10);
    }

    /**
     *  Navie way
     */
    public static void primeNumberToThatNumber(int num) {

        for(int i = 2; i<=num; i++) {
            if (isPrime(i)) System.out.println(i);
        }

    }

    static boolean isPrime(int num) {
        if (num == 1) return false;// 1 is not a prime number
        if (num == 2 || num == 3) return true; // 2 and 3 are prime number ,
        if ((num % 2 == 0) || (num % 3 == 0)) return false;  // By doing this we can skip 2,3,4,6,8,9,12,14,15,16,18,20.........

        for(int i=5; i * i <= num; i=i+6) {   // Remaining number is check by this 5,11,13,17,19......
            if (num % i == 0 || num % (i+2) == 0) return false; // Here we are check i and i+2
        }
        return true;
    }

    public static void primeNumberToThatNumber2(int num) {
        boolean[] arr = new boolean[num + 1];
        Arrays.fill(arr, true);

        for(int i =2; i * i <= num; i++) {
            if (arr[i] == true) {
                for(int j = i *2; j <= num; j=j+i) {
                    arr[j] = false;
                }
            }
        }

        for(int i= 2; i<=num; i++) {
            if(arr[i] == true) System.out.println(i);
        }
    }
}


