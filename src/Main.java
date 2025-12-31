public class Main {
    public static void main(String[] args) {

        System.out.println(hcf(48, 12));

    }

  static int hcf(int a, int b) {
        if (b == 0) return a;

        return hcf(b,a%b);
  }
}