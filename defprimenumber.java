import java.util.Scanner;
public class defprimenumber {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        boolean ans = isprime(n);
        System.out.println(ans);
        in.close();
    }
     static boolean isprime(int n){
        int count = 0;
        for(int i = 2;i<=n/2;i++){
            if(n%i==0){
                count++;
            }
        }
        if (count>0){
            return false;
        }
        else{
            return true;
        }
     }
}
