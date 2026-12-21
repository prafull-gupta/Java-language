public class basics {
    public static void main(String[] args){

        // if conditon:
        if(true){  // True conditon so it will execute hello
            System.out.println("Hello");
        }
        // if , else if and else

        // while loop:
        int i = 0;
        while(i!=5){
            System.out.println(i);
            i++;
        }
         
        // for loop:

        // for(initialization;condition;increment/decrement){
        //       body}

        for( i =0;i!=5;i++){ // above i used int i = 0; so i is declared int before so 
        // i don't have to declare it again. if i write int i = 0 again in for loop then it will give error.

            System.out.println(i);
        }
    }
    
}
