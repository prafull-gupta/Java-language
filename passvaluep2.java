public class passvaluep2 {
    public static void main(String[] args){
        int a = 10;
        int b = 20;
        swap(a,b);
        System.out.println(a+" "+b);// here i write print statement inside the main function that's why
        // it doesn't swap the value if i enter swap value inside the swap function then it will swap the numbers
        // like i do in another code :- defswapnumbers.java
    }
    static void swap(int num1,int num2){// now only the copies of values of a and b are passed
        int temp = num1;
        num1 = num2;
        num2 = temp;// now here value of num1 and num2 are swapped
        // but as we know the copies of values of the a and b is passed not a and b are passed
        // so their values don't swapped that's why here output is 10 20 not 20 10.
        
    }
    
}
