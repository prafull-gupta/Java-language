import java.util.Scanner;
public class largestnumber {
    public static  void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter number 1: ");
        float num1 = input.nextFloat();
        System.out.print("Enter number 2: ");
        float num2 = input.nextFloat();
        System.out.print("Enter number 3: ");
        float num3 = input.nextFloat();
        float greater;
        if((num1>=num2)&&(num1>=num3)){
            greater = num1;
        }
        else if ((num2>=num3)&&(num2>=num1)){
            greater = num2;
        }
        else{
            greater = num3;
        }
        if(greater%1==0){// here if given number is int then it will print int value
            // I'm declaring variables as a float above but i can also give int input but then for eg.
            // if 6 is the greatest number among the 3 input numbers then it will print 6.0 that's why 
            // we have to do this  
            System.out.println((int)greater +" is greater number." );
            // here we wrote above float while declaring variables instead Float see the f letter we use small f
            //We use (int) for float because float is a primitive data type,
            //  while we use .intValue() for Float because Float is an object (wrapper class).
            //A primitive data type is a basic, built-in data type in Java 
            // that stores a simple, raw value directly in memory.
            //  so we can use (int)greater for typecasting
            // if we used Float then we have to use greater.intValue()
        }
        else{
            System.out.println(greater +" is greater number." );
        }
        input.close();
    }
}
/*
logic behind greater%1==0:
    if greater number is int for example 6 then it take it as 6.0 bcz i i mentioned  float above 
    then 6.0 gives 0 remainder so we convert it into 6 by typecasting
    if greater number is 6.7 then remainder is 0.7 so it means entered number is float then we print it as it is.

*/
