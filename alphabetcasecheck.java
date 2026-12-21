import java.util.Scanner;
public class alphabetcasecheck {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.print("Enter character: ");
        char a = in.next().charAt(0);
        if((65<=a)&&(a<=90)){
            System.out.println("Entered alphabet is in uppercase.");

        }
        if((97<=a)&&(a<=122)){
            System.out.println("Entered alphabet is in lowercasecase.");
        }
        in.close();
        // there is a difference of 32 in ascii code of uppercase and lowercase of same letter.
        // like "A" = 65 then 65 + 32 = 97 which is "a".
        String b = "Hello";
        System.out.println(b.charAt(0));// output is H
        // if i write charAt(2) then output is l.
        String c = "Hello world";
        System.out.println(c.trim().charAt(2));// it trims all the characters except index number 2 and convert 
        // the string into char


    }
    
}
