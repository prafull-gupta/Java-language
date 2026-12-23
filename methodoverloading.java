public class methodoverloading {
    // Method overloading means when a single class has multiple methods with the exact same name,
    //  but different parameters.
    // Our code is valid when either the number of arguments different of both the fxns 
    // or the type of arguments should be different.
    public static void main(String[] args){
        fun(8);
        fun("kunal");
        sum(8,9);
        sum(8,9,7); 
    }  
    static void fun(int a){
        System.out.println("First one");
        System.out.println(a);}
    static void fun(String name){
        System.out.println("Second one");
        System.out.println(name);}
    // How does Java know that which function(fun) take 8 and which take kunal ?
    // Java do it in compiling time by the help of parameters.
    // if let i comment out the 8th line then it will only execute first one 
    // And if i comment out the 7th line then it will only execute second one 
    static int sum(int a , int b){
        return a+b; }
    static int sum(int a , int b,int c){
        return a+b+c;}
    // See here Both fxns have same name but both have different numbers of arguments So they are different.
    // if i write sum() only then it will give error. To prevent from error we must have to write arguments.
    
}
 