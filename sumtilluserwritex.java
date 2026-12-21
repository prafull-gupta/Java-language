import java.util.Scanner;
public class sumtilluserwritex {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int sum = 0;
        while(true){
            //int n = in.nextInt();
            String n = in.next();
            if(n.equals("x")){// here n.equals required and it works n=="x" or n=='x' will not work
                break;
            }
            else{
                sum = sum +Integer.parseInt(n);// here (int)n will not work so we have to use this
                //Integer.parseInt(input) turns a String like "25" into the actual integer 25
                //  so your sum is accurate.
                //(int)n adds the ASCII value, not the actual number. 
                // When n is a char like '5', casting (int)n converts it to its ASCII code (53)
                //  instead of the number 5.
            }
        }
        System.out.print(sum);
        in.close();
    }
}
