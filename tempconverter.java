import java.util.Scanner;
public class tempconverter {
    public static void main(String[] args){
        Scanner in= new Scanner(System.in);
        System.out.print("Enter temp. in celsius: ");
        Float cel = in.nextFloat();
        Float farh= cel*9/5+32;
        System.out.println("Temp. in fahrenheit: " + farh);
        System.out.println(cel*9/5+32);
        in.close();

    }

    
}
