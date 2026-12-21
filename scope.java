// scope means the region where the variables can be accessed or used.
public class scope {
    public static void main(String[] args){
        int a = 2;
        int b = 8;
    }
    static void random(){
        //System.out.println(a);// You can't use here "a" bcz "a" is defined in another fxn.
        int nums = 5;
        System.out.println(nums);// we can use here nums bcz nums is defined over here.
        // this is known as function scope bcz variable is defined here. and it is only be called in this function.
        // this is also applicable for arguments.
        {
            int c =9;// this variable is defined in this block so it is block scope.
            //int nums = 7;// we can't initialize same variable again but we can modify it.
            // this is known as block scope.
            // but it can be initialize in another fxn.
        }
        int c = 9;//see here i can initialize same variable c again.
        // but if variable is initialize outside the block then it can't be initialize again inside the block.
    }
}
// loop scope mtlb variables jo loop k andr initialize hote h 
// for(int i =0;i<9;i++){
//       body                         } here i is loop scope. we can't use this i outside the loop.