import java.util.Arrays;

public class changevalue {
    public static void main(String[] args){
        // here we're using Arrays so they get changed.
        int[] arr = {0,1,2,3,4};
        change(arr);
        System.out.println(Arrays.toString(arr));

    }

    static void change(int[] nums){
        nums[0]=99;// if you wanna change arr then it will change by this bcz arr are immutable.
    }
}