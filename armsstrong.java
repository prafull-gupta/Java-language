import java.util.Scanner;
public class armsstrong {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int digit = 0,sum = 0,n1=n,n2=n;
        while(n1>0){
            n1=n1/10;
            digit++;
        }
        while(n2>0){
            int rem = n2%10;
            sum = sum + (int)Math.pow(rem,digit); // yha (int) mention krna jruri h
            // bcz Math.pow(a,b) gives double value and we can't add int and double so we convert Math.pow into int 
            n2=n2/10;
        }
        if(sum==n){
            System.out.println(n+" is Armstrong number.");

        }
        else{
            System.out.println(n+" is not Armstrong number.");

        }
        in.close();
    }
    
}
