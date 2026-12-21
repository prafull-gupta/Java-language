import java.util.Scanner;
public class reversingnumberp2 {
    public static void main(String [] args){
        Scanner input = new Scanner(System.in);
        int num = input.nextInt();
        int rev = 0;
        while(num>0){
            int num2 = num%10;
            rev = rev*10 + num2;// this is the another approach for reversing the number
            num = num/10;

        }
        System.out.println(rev);
        input.close();

    }
    
}
