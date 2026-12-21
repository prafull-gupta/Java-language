import java.util.Scanner;
public class defswapnumbers {
    public static void main(String[] args){
        Scanner i = new Scanner(System.in);
        int a = i.nextInt();
        int b = i.nextInt();
        swap(a,b);// here it will swap the numbers bcz here i wrote the print statement inside the swap function.
        i.close();

    }
    // static int swap(int a, int b){  // we can't write int here bcz then it have to return int
                                       // but here we have to written two values and java doesn't return 
                                       // more than one value. 
    //     int temp =a;
    //     a = b;
    //     b = temp;
    //     return a,b;// it will give  error.

        static void swap(int a , int b){
            int temp = a;
            a=b;
            b=temp;
            System.out.println(a+" "+b);
        }
    }
    

