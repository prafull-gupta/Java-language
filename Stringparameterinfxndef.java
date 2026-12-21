public class Stringparameterinfxndef {
    public static void main(String[]args){
        String personalised = myGreet("Kunal kushwaha");
        System.out.println(personalised);// output is HelloKunal kushwaha 
        // to get Hello kunal kushwaha we can do either " kunal kushwaha" or "Hello ".
        // means either we give space before the kunal or we give the space after the Hello
    }
    static String myGreet(String name){
        String message = "Hello" + name;
        return message;
    }  
}
