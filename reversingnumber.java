import java.util.Scanner;
public class reversingnumber {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter number: ");
        float n = input.nextFloat();
        if (n%1==0){// it means it is integer
            int n1 = (int)n;
            int length=0;
            while(n1>0){
                n1=n1/10;
                length++;
            }
            length -=1;
            int reverse=0;
            int n2 = (int)n;
            while(n2>0){
                reverse = (n2%10)*(int)Math.pow(10,length) + reverse;//we use (int)Math.pow(10,length) becuase 
                // unlike python, java doesn't have any exponent operator (**)
                length--;
                n2/=10;
            }
            System.out.println(reverse);
        }
        
        input.close();

    }
    
}
