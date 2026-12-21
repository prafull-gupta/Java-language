import java.util.Scanner;
public class printingnumbers {
    public static void main(String[] args){
        Scanner i1 = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = i1.nextInt();
        for(int i=1;i<=n;i=i+1){
            System.out.print(i);
            //System.out.print(i + " ");
        }
        System.out.println(" ");
        for(int i=1;i<=n;i=i+1){
            //System.out.print(i);
            System.out.print(i + " ");
        }
        
        i1.close();


    }
    
}
