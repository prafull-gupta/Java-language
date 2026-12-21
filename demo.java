import java.util.Scanner;
public class demo { /*in this code i write this file name "demo" so i write main just after the class 
     I wrote public so this class can be accessed from anywhere. */ 
     // Class is the name group of properties and functions.
     public static void main(String [] args){//I can also write String args[].
        System.out.println("Hello world! ");//System.out means system output. and system means your computer.
        Scanner ip = new Scanner(System.in);// Syestem.in means taking input from the system / keyboard.
        // ip  is variable.
        // scanner is used for taking input. // if i write Scanner(file) then it will take input from the file.
        System.out.println(ip.nextInt());// nextInt() is used to take integer input.
        Scanner ip1 = new Scanner(System.in);
        // ip1 is variable.
        System.out.println(ip1.next());// next() is used for takin string input.
        //But if you give line then it will take only first word of the line. means it stops when space comes.
        // and prints only first word.
        Scanner ip2 = new Scanner(System.in);
        System.out.println(ip2.nextLine());// nextLine() is used for taking line input.
        // It will print whole line.

        /* After taking input we should close the scanner because
        We close a Scanner to free up computer memory and prevent a "resource leak"
        just like closing a door or turning off a tap when you're done using it.
When you create a Scanner, Java opens a connection to your keyboard (or a file) and 
holds onto a small piece of memory to listen for input. If you never call .close(), 
Java keeps that connection open until the entire program finishes, which wastes memory in larger programs.
         */
        ip.close();
        ip1.close();
        ip2.close();

// if we don't close the scanner then it will give warning but our code will still run.
     }
}

/*
public static void main(String [] args){// I can also write String args[].
        System.out.println("Hello world! ");

//this above function is present in the class. And functions present in the class is called methods.

// main function is the entry point of the java program. It is the first function which will be 
executed when we run program.

// void so anything will not be returned from this function.

// We are using static keyword because we can call this function without creating the object of the class.


*/