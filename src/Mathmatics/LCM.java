package Mathmatics;

public class LCM {
    public static void main(String[] args) {

        System.out.println(lcm(12,32));

    }

    static int hcf(int a, int b) {
        if (b == 0) {
            return a;
        }
        return hcf(b, a%b);
    }

    static int lcm(int a, int b) {
        int hcf = hcf(a,b);
        return (a*b) / hcf;
    }
}
