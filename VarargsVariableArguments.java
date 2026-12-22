import java.util.Arrays;
public class VarargsVariableArguments {
    public static void main(){
        fun(2,3,4,5,56,87,23,45,65);// also i can give empty numbers then it will print an empty array [].

    }   
    static void fun(int ...v){// This means it is taking array of integers 
        System.out.println(Arrays.toString(v));

    }
}
