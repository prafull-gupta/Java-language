import java.util.Scanner;
public class hcfof2numbers {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int a = in.nextInt();
        int b = in.nextInt();
        if(a==b){
            System.out.println(a);
        }
        else{
            for(int i=b;i>=1;i--){
                if((b%i==0)&&(a%i==0)){
                    System.out.println(i);
                    break;
                }
            }
        }
        in.close();
    }
    
}
