public class returningstring {
    public static void main(String[] args){
        String message  = greet();
        System.out.print(message);
    }

    static String greet(){// We can also return String like this
        return "hello";
    }
    
}
