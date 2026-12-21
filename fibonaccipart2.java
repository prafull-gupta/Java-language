import java.util.Scanner;
public class fibonaccipart2 {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.print("Enter number upto do you want series: ");
        int n = in.nextInt();
        int a=0,b=1,sum=1;
        if(n==1){
            System.out.println(a);
            System.out.println(b);
            System.out.println(b);
        }   
        else if(n>=2){
            System.out.println(a);
            System.out.println(b);
            while(n>=sum){
                sum = a+b;
                if(n>=sum){// do this because it will print before then check the while condition 
                    // for eg. if i entered 4 then it is printing 0 1 1 2 3 5 means it prints 5 also 
                    // to not print 5 we check the condition by if condition.
                    System.out.println(sum);
                }
                a=b;
                b=sum;
            }
        }
        else{
            System.out.println("Enter valid n.");
        }
        in.close();

            
        

    }
    
}
