import java.util.Scanner;
public class alphabetcasecheckm2 {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.print("Enter word: ");
        char s = in.next().trim().charAt(0);
        if((s>='a')&&(s<='z')){
            System.out.println("lowercase");
        }
        if((s>='A')&&(s<='Z')){
             System.out.println("Uppercase");

        }
        in.close();

    }
    
}
