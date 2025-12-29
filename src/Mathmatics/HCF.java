package Mathmatics;

public class HCF {
    public static void main(String[] args) {
        System.out.println(navieSolution(21,35));
        System.out.println(hcf1(21,35));
        System.out.println(gcd(21,35));
        System.out.println(gcd(105,35));
    }

    static int navieSolution(int num1, int num2) {
        int res = Math.min(num1, num2);
        while(res != 0) {
            if (num1 % res == 0 && num2 % res == 0)
                return res;
            res--;
        }
        return 1;
    }

    //Euclidiean algoritm
    //Using Subtraction
    static int hcf1(int a, int b) {
        while (a != b) {
            if (a < b) {
                b = b - a;
            } else {
                a = a - b;
            }
        }
        return a;
    }

    //Euclidiean algoritm
    //Using Division
    static int gcd(int a, int b) {
        if (b == 0) return a;
        return gcd(b, a % b);
    }
}
