import java.util.Scanner;
public class defsump2 {
    public static void main(String[] args){
        int ans = sum();
        System.out.print(ans);

    }
    
    static int sum(){// here we mentioned int so it must be return int
        Scanner i = new Scanner(System.in);
        System.out.print("Enter first  number: ");
        int a = i.nextInt();
        System.out.print("Enter Second number: ");
        int b = i.nextInt();
        i.close();
        return a+b;
        
    }
}
