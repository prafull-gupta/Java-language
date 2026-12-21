import java.util.Scanner;
public class nestedswitchp2 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int empid = in.nextInt();
        String department = in.next();
        switch (empid) {
            case 1 -> System.out.println("Kunal kushwaha");
            case 2 -> System.out.println("Prafull gupta");
            case 3 -> {// case k andr switch lgane pr curly brackets use krna hoga
                switch (department) {
                    case "It" -> System.out.println("Prafull gupta");
                    case "Cse" -> System.out.println("Prafull gupta");
                    default -> System.out.println("No department entered");
                }
            }
            default -> System.out.println("Enter correct EmpID");
        }
        in.close();
    }
}
