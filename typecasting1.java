import java.util.Scanner;
public class typecasting1 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        float num = input.nextFloat();/*
        here if i give int input then it will be automatically typecasted to float */
        // int num1 = input.nextInt(); /* here if i give float input then
        // it will give error because float can't be automatically typecasted to int */
        System.out.println("The number is: " + num);

        // type casting 

        int num1 = (int)(45.67f);// here it removes the decimal part and gives the only integer part 45.
        System.out.println("The number is: " + num1);

        int a = 257;
        byte b = (byte)(a);// here it will give the remainder of 257/256 = 1
        /* because byte can only store values from -128 to 127 and 257 is out of this range 
        so it will give the remainder of 257/256 = 1
        It outputs 1 because a Java byte only has 8 bits of memory, 
        meaning it can only hold 256 possible values (from -128 to 127). 
        When you force a larger int (32 bits) into a byte, Java truncates (chops off) the extra bits and
         only keeps the lowest 8 bits.

         In binary, the integer 257 requires 9 bits to represent:
• 257 as a 32-bit int: 00000000 00000000 00000001 00000001
• Casting to an 8-bit byte: Java drops everything except the last 8 digits on the right, leaving 00000001.
• Result: 00000001 in binary equals 1 in decimal. 
        */
        System.out.println("The number is: " + b);

        byte c = 40;
        byte d = 50;
        byte e =100;
        int f = c*d/e;// output is 20 
        /* because 40 * 50 = 2000 which easily exceeds the range of byte then java will automatically 
        convert byte into integer and then perform the operation and f can easily store them*/
        System.out.println("The number is: " + f);

        // byte y = 40;
        //y = y*2  then it will become int and perform operation but if it is int now then how can it be store in y
        // so it will give error because y is byte and y*2 is int so we have to typecast it into byte externally.

        int character = 'A';
        System.out.println(character); // it will give the ascii value of A which is 65
        // here java automatically typecasted char into int because 
        // char is 2 bytes and int is 4 bytes so it can be easily typecasted into int.
        input.close();
    }
    
}


/*
     type caste will done by java/internally when
     it is going to convert from less bytes to more bytes or i can say from smaller data type to larger data type.
      like int to float or char to int etc.
      for example in above left side is int and right side is char and char have 2 bytes and int have 4 bytes
       so it can be easily typecasted into int.
    in above in float example if i give int input then it will be automatically typecasted to float 
    bcz float have 4 bytes and int have 4 bytes  but float have more range of storing values than int.
    
*/

/*
byte c = 40;
        byte d = 50;
        byte e =100;
        int f = c*d/e;

        from here we can say that if any operand is int/float/double then 
        the whole operation will be done in that data type and the result will be in that data type.

*/