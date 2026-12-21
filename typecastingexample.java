public class typecastingexample {
    public static void main(String [] args){
        byte b  = 42;
        char c = 'a';
        short s = 1024;
        int i = 50000;
        float f = 5.67f;
        double d = 0.1234;
        double result = (f * b) + (i / c) - (d * s);
        System.out.println((f * b) + " + " + (i / c) + " - " + (d * s));
        //                 float       +     int         -       double   =   double
        System.out.println("result = " + result);
        // result is also double because in above expression higher data type is double.
        
    }
    
}
/*

    in f*b b converts into float and 
    in i/c c converts into int and
    in d*s s converts into double 
    
    from here we can say that java automatically typecasted the smaller data type into larger data type and
    also result is of higher data type.



*/