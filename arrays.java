// Syntax:
     //  datatype[] variable name = new datatype[size] 
     // We can't add String here.
public class arrays {
    public static void main(String[] args){
     //   int[] ros = new int[5];
        // or directly:
     //  int[] ros = {2,3,4,5,6};
     // this reference variable indicates this int array.

     int[] arr;// declaration of array.
     arr = new int[5];// initialisation : here object is actually created in the memory(heap).
     //Heap memory is a large, flexible region of your computer's RAM used for dynamic memory allocation
     //meaning your program requests memory space while it is running,
     // rather than deciding the exact size before it starts.
     // Array objects are in heap.
     // heap objects aren't continuos.
     // Hence array objects of java may not be continuos even though the definiton of array says it is continuos .
     // so continuity depends on JVM.
     System.out.println(arr[2]);// It prints zero because i didn't enter any number so it will be like :
     // arr = [0,0,0,0,0] that's why it is print 0.
     String[] arr1 = new String[4];
     System.out.println(arr1[2]);// it will print null.
     // null means it doesn't have any data type. It is same as none of python.
     //null is a special literal that means "no object" or "pointing to nothing."
     //We can assign null to non primitive data type like String but not to primitive datatype like int,char etc.
     //primitive types are the basic building blocks that store simple, raw values directly in memory, 
     //byte, short, int, long, float, double, char, boolean (true or false) are primitives.
     // while non-primitive types (also called reference types) are complex data types
     //  that store a reference (memory address) pointing to an object in heap memory.
     //Non primitive ex: String, Arrays (int[]), Scanner, Wrapper classes (Integer, Float),
     //  and any custom classes you write.
     String str = null;// It is valid // int str = null gives error bcz int is primitive.
     System.out.println(str);// It prints null.




    }
    
}
