package Mathmatics;

//O(n)
public class Palimdrome {

    public static void main(String[] args) {
        System.out.println(checkPalimdrome(1112111));
    }

    static boolean checkPalimdrome(int num) {
        int sum=0;
        int num1 = num;

        while (num1 > 0) {
            sum = sum * 10 + (num1 % 10);
            num1 = num1 / 10;
        }
        return sum == num;
    }
}
