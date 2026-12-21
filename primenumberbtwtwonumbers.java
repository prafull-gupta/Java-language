import java.util.Scanner;
public class primenumberbtwtwonumbers {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int a = in.nextInt();
        int b = in.nextInt();
        if(a>b){
            int temp = a;
            a=b;
            b=temp;}
        for(int i=a;i<=b;i++){
            int count =0;
            for(int j=2;j<=i/2;j++){
                if(i%j!=0){
                    count++;   }}
            if(count==(i/2-1)){
                System.out.println(i);}}
        in.close();}  }
