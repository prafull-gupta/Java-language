import java.util.Scanner;
public class defsump3 {
    public static void main(String[] args){
        System.out.println(sum(20,30));
        Scanner i = new Scanner(System.in);
        int a = i.nextInt();
        int b = i.nextInt();
        System.out.print(sum(a,b));
        i.close();
    }
    static int sum(int a,int b){// here we pass argument under the paranthesis when 
        // we don't want the Scanner inside the function defining
        return a+b;
    }
    
}
