import java.util.Scanner;
public class factorsofanynumber {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int i =1;
        while(n/2>=i){
            if(n%i==0){
                System.out.println(i);
            }
            i++;
        }
        System.out.println(n);
        in.close();
    }
}
