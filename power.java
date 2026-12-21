import java.util.Scanner;

public class power {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int num = in.nextInt();
        int powe = in.nextInt();
        System.out.println(exponent(num, powe));
        in.close();
    }

    static int exponent(int a, int b) {
        int product = 1;
        while (b > 0) {
            product = product * a;
            b--;
        }
        return product;// if we enter 0 as powe then while k andr ki condition nh kaam kregi 
        // to product 1 hi rhega tb bhi and power zero krne pr bhi one hi aata
    }
}
