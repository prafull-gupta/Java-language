import java.util.Scanner;
public class infiniteloopcalculator {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        while(true){
            System.out.println("Enter operator : ");
            char o = input.next().charAt(0);// if you want to take char as a input then you have to write this
            // Although you can take char input from input.next() but it didn't work here bcz 
            // tum char k SATH sath another data type jaise int ka bhi input le rhe ek sath. 
            if((o=='+')||(o=='-')||(o=='*')||(o=='^')||(o=='/')||(o=='%')){
                System.out.println("Enter first number : ");
                int a = input.nextInt();
                System.out.println("Enter second number : ");
                int b = input.nextInt();
                if(o=='+'){// also we can do this if(o.equls('+')) this is the alternate version of the "==".
                //let say if x is pointing kunal and y is pointing that kunal too then a==b gives true
                // But what if both kunal are of other class then a==b may give false 
                // But in both cases o.equals() give true that's why it is more accurate
                //  we'll discuss in oops.
                    System.out.println(a+b);  
                }
                else if(o=='-'){
                    System.out.println(a-b);
                }
                else if(o=='*'){
                    System.out.println(a*b);
                }
                else if(o=='/'){
                    System.out.println(a/b);    
                }
                else if(o=='%'){
                    System.out.println(a%b);
                }
                else if(o=='^'){// it is not taking ** in place of ^ bcz ** is string 
                // also we can't use " "(double quotes).
                    System.out.println(Math.pow(a,b));}
                }
            else{
                break;
            }   
                
        }
        input.close();
    }
}
