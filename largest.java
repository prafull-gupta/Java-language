import java.util.Scanner;
public class largest {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter number: ");
        int a = input.nextInt();
        System.out.print("Enter number: ");
        int b = input.nextInt();
        System.out.print("Enter number: ");
        int c = input.nextInt();
        int max = a;
        if(b>=max){
            max = b;
        }
        if(c>=max){
            max = c;
        }
        System.out.print("greatest number is : "+ max);
        input.close();

    }
    
}
