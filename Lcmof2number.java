import java.util.Scanner;
public class Lcmof2number {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int answ=0;
        System.out.print("Enter first number : ");
        int a = in.nextInt();
        System.out.print("Enter second number : ");
        int b = in.nextInt();
        if(a>b){
            int i = 1;
            while(true){
                answ = a*i;
                if(answ%b==0){
                    System.out.println(answ);
                    break;
                }
                i++;
            }
        }
        // is line me kch nh likh skta bcz else if y else. if ki statement k just baad aata h agr maine bich me 
        // kuchh likh diya to error aa jayega sirf comments likh skta hu 
        else if(a==b){
            System.out.println(a);
        }
        else{
            int i =1;
            while(true){
                answ =b*i;
                if(answ%a==0){
                    System.out.println(answ);
                    break;
                }
                i++;
            }
        }
        in.close();
    }  
}
