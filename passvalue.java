public class passvalue {
    public static void main(String[] args){
        String name = "Kunal Kushwaha";//String is immutable that's why it is not changed.
        // if array is present here then vo change  ho jati.
        greet(name);
    }
    
    static void greet(String naam){// here name becomes naam
        System.out.println(naam);// output is kunal kushwaha
    }  
}
/*
 Reason : java doesn't support pass by reference it only supports pass by value means greet(name) only pass
 a copy of value i.e copy of kunal kushwaha and it will not pass the variable name. 
So, in function defining name ki jgh naam ho y aur kch bhi ho tb bhi 
uss variable ki value kunal kushwaha ho jayegi isi wjh se idhr output kunal kushwaha hi aa rhahai.

*/