import java.util.Scanner;
public class armsstrongnumberbtw2numbers {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int a = in.nextInt();
        int b = in.nextInt();      
        while(b>=a){
            int digit = 0,sum=0;// agr mai iss line ko aur niche wali line ko while loop k bahar likhta hu
            // to hame output kch nh milega bcz 
            //The main bug is that digit and sum are declared outside your outer while loop
            //  and are never reset to 0, causing their values to pile up across iterations.
//Because they keep accumulating from previous numbers, 
// every check after the first number gets calculated using the wrong digit count and a corrupted sum.
            int rem=0;
            int n1=a,n2=a;
            while(n1>0){
                n1 = n1/10;
                digit++;
            }
            while(n2>0){
                rem=n2%10;
                sum=sum+(int)Math.pow(rem,digit);
                n2=n2/10;
            }
            if(sum==a){
                System.out.println(a);
            }
            a++;
        }
        in.close();
    }   
}
