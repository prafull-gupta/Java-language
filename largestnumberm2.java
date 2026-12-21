import java.util.Scanner;
public class largestnumberm2 {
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
        System.out.println("greatest number is : "+ max);
        int big = Math.max(a,Math.max(b,c));
        System.out.println("greatest number is : "+ big);

        // we can also use built in function: Math.max(a,b) but it compares only two values 
        // we can't do that Math.max(a,b,c)
        // so we can do this Math.max(a,Math.max(b,c))

        input.close();

    }
    
}
