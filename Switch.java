import java.util.Scanner;
public class Switch {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        String day = input.next();// here day is expression
        switch(day){
            case "Sunday" :
                System.out.println(1);
                break;
            case "Monday" :
                System.out.println(2);
                break;
            case "Tuesday" :
                System.out.println(3);
                break;// if i didn't use this break then it will print next case output too. but only if 
               // i entered Tuesday bcz if i entered Monday then it goes to case 2 and 
               // it executes print statement first then break statement aur uske baad loop se bahar aa jayenge hum
               // so agle case me jaa hi nh paayenge 
            case "Wednesday" :
                System.out.println(4);
                break;
            default:
                System.out.println(0);// in default there's no break is used
        }
        input.close();
    }
}
/* Rules :
1. jo type expression ka hoga whi type case ka bhi hona chahiye like upr day string tha to case k aage 
string hi likhi jayegi int y float nh.
2. cases me repetiton allowed nh h like maine ek case me Sunday likh diya to dusre case me Sunday nh 
likh skta
3. break is used to terminate the loop if it is not used then it will move to the next case
4. default is used at last like else
5. if there is no default conditon then use break after it or don't write it.

*/ 

