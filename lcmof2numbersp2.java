// ye uss trh ka code h jaise hum maths me krte h like if we take 6 and 8 
// to hum iss trh krte 
// 2|6,8
// _|___
// _|___

import java.util.Scanner;
public class lcmof2numbersp2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter two numbers: ");
        int n1 = input.nextInt();
        int n2 = input.nextInt();
        int i = 2, m = 1, p = 1;
        while (n1 > 1 || n2 > 1) {
            if (n1 % i == 0 && n2 % i == 0) {
                m = m * i;
                n1 = n1 / i;
                n2 = n2 / i;
            }
            else if (n1 % i == 0 || n2 % i == 0) {
                p = p * i;
                if (n1 % i == 0) {
                    n1 = n1 / i;
                }
                if (n2 % i == 0) {
                    n2 = n2 / i;
                }
            }
            else {
                i++;
            }
        }
        int ans = m * p;
        System.out.println("LCM is " + ans);
        input.close();
    }
}
