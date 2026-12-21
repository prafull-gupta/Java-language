import java.util.Scanner;
public class fibonacci {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.print("Enter number how much do you want: ");
        int n = in.nextInt();
        int a = 0, b = 1;
        int sum=0;
        if(n==1){
            System.out.println(a);
        }
        else if(n==2){
            System.out.println(b);
        }
        else if(n>2){
            int i = 3;
            System.out.println(a);
            System.out.println(b);
            while(n>=i){
                sum = a+b;
                //System.out.println(sum);// this is when we want whole series 
                a=b;
                b=sum;
                i++;     
            }
            System.out.println(sum);//this is when we want that element/number
            // for eg. if i enter 7 then it prints 8 because 8 is the 7th element of fibonacci series.
        }
        else{
            System.out.println("Enter valid number. ");
        }
        in.close();
    }   
}
