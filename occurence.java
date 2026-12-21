import java.util.Scanner;
public class occurence {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.print("Enter number : ");
        int n = in.nextInt();// let say number = 12727457
        System.out.print("Enter number whose occurence you want : ");
        int n1 = in.nextInt();// let say n1 = 7
        int count = 0;
        while(n>0){
            int r = n%10;
            if(r==n1){
                count++;
            }
            n=n/10;
        }
        System.out.println(count);// it will print 3
        in.close();




    }
    
}
