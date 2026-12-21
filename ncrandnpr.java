import java.util.Scanner;
public class ncrandnpr {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int r = in.nextInt();
        int product =1;
        for(int i=1;i<=n;i++){
            product=product*i;
        }
        int n1 = n-r;
        int product1=1;
        for(int j=1;j<=n1;j++){
            product1=product1*j;
        }
        int npr = product/product1;
        System.out.println("npr is "+npr);
        int product2 =1;
        for(int k=1;k<=r;k++){
            product2=product2*k;
        }
        int ncr=npr/product2;
        System.out.println("ncr is "+ncr);
        in.close();
    }
    
}
