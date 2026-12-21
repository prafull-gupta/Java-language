import java.util.Scanner;
public class subtractproductandsumofdigits {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int num = in.nextInt();
        int n1=num;
        int sum = 0,product=1;
        while(n1>0){
            int rem = n1%10;
            sum=sum+rem;
            product=product*rem;
            n1=n1/10;
        }
        System.out.println(product-sum);
        in.close();
    }
    
}
