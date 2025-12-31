package Mathmatics;

public class PrimeFactor {
    public static void main(String[] args) {
        primeFactor3(84);
    }

    /**
     * Here we are using extra space "val"
     * And we are iterating from 2 to root(num)
     */
    public static void primeFactor1(int num) {
        if (num <=1) return;
        int val = num;
        for (int i = 2 ; i * i <= num; i++) {
            // A composite number cannot divide "num" unless its prime factors have already divided n.
                while(val % i == 0){  // We don't have to check if "i" is a prime number or not , Detail in notes
                    System.out.println(i);
                    val = val / i;
                }
        }

        // If a number is a prime number
        if (val == num) System.out.println(num);
    }

    /**
     * no extra space
     * As we are reducing num the iteration also reduces
     */
    public static void primeFactor2(int num) {
        if (num <=1) return;

        for (int i = 2 ; i * i <= num; i++) {
            // A composite number cannot divide "num" unless its prime factors have already divided n.
            while(num % i == 0){  // We don't have to check if "i" is a prime number or not , Detail in notes
                System.out.println(i);
                num = num / i;
            }
        }

        if (num > 1) {
            System.out.println(num); // Print last remaining prime num ;
        }
        // For 12: - 12/2 = 6
        //           6/2 = 3
        // now num = 3 and i =2   for i * i <= num its fail and get out of for loop
    }


    /**
     * More Efficient
     */
    public static void primeFactor3(int num) {
        if (num == 1) return;
        while (num % 2 ==0) {
             System.out.println(2);
             num = num/2;
         }
        while (num % 3 ==0) {
            System.out.println(3);
            num = num/3;
        }
        // By doing above we can skip 2,3,4,6,8,9,12,14,15,16,18,20.........

        for (int i =5; i * i <= num; i = i+6) {
            while(num % i == 0) {
                System.out.println(i);
                num = num /i;
            }
            while(num % (i+2) == 0) {
                System.out.println(i + 2);
                num = num / (i+2);
            }
        }

        if (num > 3) System.out.println(num);
    }
}
