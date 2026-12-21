import java.util.Scanner;
public class calculator {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        while(true){
            System.out.print("Enter operator : ");
            char o = input.next().charAt(0);// if you want to take char as a input then you have to write this
            // Although you can take char input from input.next() but it didn't work here bcz 
            // tum char k SATH sath another data type jaise int ka bhi input le rhe ek sath. 
            if((o=='+')||(0=='-')||(o=='*')||(o=='^')||(o=='/')||(o=='%')){
                System.out.print("Enter first number : ");
                int a = input.nextInt();
                System.out.print("Enter second number : ");
                int b = input.nextInt();
                if(o=='+'){
                    System.out.print(a+b);  
                }
                else if(o=='-'){
                    System.out.print(a-b);
                }
                else if(o=='*'){
                    System.out.print(a*b);
                }
                else if(o=='/'){
                    System.out.print(a/b);    
                }
                else if(o=='%'){
                    System.out.print(a%b);
                }
                else if(o=='^'){// it is not taking ** in place of ^ bcz ** is string 
                // also we can't use " "(double quotes).
                    System.out.print(Math.pow(a,b));}
                }
            else{
                break;
            }
            
            input.close();    
    
        }
        

    }
    
}
