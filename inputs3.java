import java.util.Scanner;
public class inputs3 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter number: ");
        int number = input.nextInt();
        System.out.println("Your entered number is " + number);
        input.nextLine();     //  #8th line
        String line = input.nextLine();
        System.out.println("Your entered line is " + line);
        input.nextFloat();
        Float f = input.nextFloat();
        System.out.println("Your entered float is " + f);
        input.close();  
    }    
}
/* if i don't use the 8th line then if i use next() then it will take another input  but 
if i use nextLine() then it will take the previous input and take enter as the second input.
Because nextInt() reads only the number and 
leaves the newline character (\n from pressing Enter) in the input buffer.
next(): Skips any leading whitespace (including leftover \n characters) and 
waits until you type actual text, stopping at the next space.
• nextLine(): Reads everything up to and including the next \n character. 
Because nextInt() left a \n sitting in the buffer, nextLine() immediately grabs that leftover \n 
as an empty line and moves on without waiting for your input.

//that's why next works while nextLine() doesn't.

// To solve this problem, we can add an extra input.nextLine() after reading the integer.

*/