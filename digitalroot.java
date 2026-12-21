import java.util.Scanner;
public class digitalroot {// google kr lo
    public static void main(String[]args){
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        while(true){
            int sum=0;
            while(n>0){
                int rem =  n%10;
                sum=sum+rem;
                n=n/10;
            }
            if(sum>9){
                n=sum;
            }
            else{
                System.out.println(sum);
                break;
            }
        }
        in.close();// if i don't use break in else statement then in.close() is unreachable because while loop 
        // never terminates.
    }   
}
