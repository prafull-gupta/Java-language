// this is code for counting digits after the decimal point
// for eg. if i  enter 76.743 then it gives 3 
// to solve this we have to convert int or float into character and counts by indexing till the dot comes.
// basically this question is based on strings so we don't solve it now 
// we'll solve it when we learn strings


import java.util.Scanner;
public class countingdigitsoffloatnumber {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int intlen=0;
        double decpart;
        float n = input.nextFloat();// eg. 163.12
        float n1 = n%1;// gives decimal part 0.12
        int n2= (int)n;// gives integer part 163
        while(n2>0){
            n2=n2/10;
            intlen++;
        }
        int count=1;
        decpart=n1*Math.pow(10,count);
        while(decpart%1!=0){
            decpart=n1*Math.pow(10,count);
            count++;

        }
        System.out.println(count);
        input.close();
    }
    
}
