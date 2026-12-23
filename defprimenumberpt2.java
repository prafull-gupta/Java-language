import java.util.Scanner;
public class defprimenumberpt2 {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        boolean ans = isprime(n);
        System.out.println(ans);
        in.close();
    }
    static boolean isprime(int n){
        if(n<=1){
            return false;
        }
        int c = 2;
        while (c*c<=n){ // this means c<=(n)^1/2 [underroot n].
            //visualize in chrome
            if(n%c==0){ 
                return false;
            }
            c++;
        }
        return c*c>n;// when c*c>n then it gives true.
    }
}
