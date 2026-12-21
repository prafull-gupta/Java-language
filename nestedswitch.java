import java.util.Scanner;
public class nestedswitch {
    public static void main(String [] args){
        Scanner in = new Scanner(System.in);
        int empid = in.nextInt();
        String department = in.next();
        switch(empid){
            case 1:
                System.out.println("Kunal kushwaha");
                break;
            case 2:
                System.out.println("Prafull gupta");
                break;
            case 3:
            //although if i press 1 or 2 it will ask for department but it will not print below statements then.
                switch(department){
                    case "It":
                        System.out.println("Prafull gupta");
                        break;
                    case "Cse":
                        System.out.println("Prafull gupta");
                        break;
                }
        }
        in.close();
    }
}
