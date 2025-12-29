package Mathmatics;

/**
 * Detail in notes
 */
public class Factorial {

    public static void main(String[] args) {
        System.out.println(factorial1(6));
        System.out.println(factorial2(6));
    }

    //Time = o(n)
    //Space = o(n)
    static  int factorial1(int num) {
        if (num == 1)
            return 1;
        return num * factorial1(num - 1);
    }

    /**
    Better
     */
    //Time = o(n)
    //Space = o(1)
    static int factorial2(int num) {
        int res = 1;
        for(int i=2; i<=num; i++) {
            res = res * i;
        }
        return res;
    }

}
