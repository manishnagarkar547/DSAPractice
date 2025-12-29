package Mathmatics;

//O(n)
public class CountDigit {

    public static void main(String[] args) {
        System.out.println(countDigit(123456678));
    }

    static int countDigit(int num) {
        int res = 0;
        while (num > 0) {
            res++;
            num = num / 10;
        }
        return res;
    }
}
