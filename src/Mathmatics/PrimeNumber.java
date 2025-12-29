package Mathmatics;

public class PrimeNumber {

    public static void main(String[] args) {
        System.out.println(checkPrime1(225));
    }

    static boolean checkPrime1(int num) {
        if (num == 1) return false;
        if (num == 2 || num == 3) return false;
        if (num % 2 == 0 || num % 3 == 0) return true;
        for(int i=4; i * i <= num; i++) {
            if (num % i == 0) return true;
        }
        return false;
    }
}
