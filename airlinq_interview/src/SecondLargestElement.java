import java.util.Arrays;

public class SecondLargestElement {
    public static void main(String[] args) {
        int[] arr = {7,2,6,3,8,9,10};
        Arrays.sort(arr);
        int len = arr.length;
        System.out.println(arr[len-2]);
    }
}
