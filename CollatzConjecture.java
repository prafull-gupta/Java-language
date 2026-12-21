import java.util.Scanner;
public class CollatzConjecture {
    public static void main(String[] args){
        Scanner i = new Scanner(System.in);
        long n = i.nextLong();// small l like nextlong() is undefined for the type Scanner.
        int step=0;
        while(true){
            if(n==1){
                System.out.println(step);
                break;    
            }
            else if(n%2==0){
                    n=n/2;
                }
            else{
                    n=n*3+1;}
            step++;
        }
        i.close();
    }  
}
