import java.util.Arrays;
public class VarargsVariableArguments {
    public static void main(){
        fun(2,3,4,5,56,87,23,45,65);// also i can give empty numbers then it will print an empty array [].
        multiple(2,5,"kuanl","dgjd","sffe");

    }   
    static void fun(int ...v){// This means it is taking array of integers 
        System.out.println(Arrays.toString(v));// it prints a array of integers.

    }
    static void multiple(int a,int b,String ...v){//we can take multiple strings input.
        System.out.println(Arrays.toString(v));//it prints a array of Strings.
        // variable length arguments must be at last. 
        //for eg. static void multiple(int a,String ...v,int b) is wrong in java
    }
}
