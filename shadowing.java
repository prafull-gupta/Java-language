public class shadowing {
    static int x = 90;// x is initialize in this block then this will be true in this block
    public static void main(String[] args){
        System.out.println(x);// it will print 90
        int x = 40;// we can initialize again it 
        System.out.println(x);// it will print 40
        // and this time x=90 is shadowed by x= 40;
        // Shadowing starts when local variable declared.
        fun();
    }
    static void fun(){
        System.out.println(x);// it will print 90
        // it will not print 40 bcz that 40 is initialize btw main block so it can't be use here
    }
    
}
