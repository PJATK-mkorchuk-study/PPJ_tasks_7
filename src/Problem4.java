import java.util.Arrays;

public class Problem4 {
    static void main(String[] args) {
        int[] arr = { 2,3,4,3,6,7,6,8,2,9 };

        int pos = 0;
        for(int i = 0; i < arr.length; i++) {
            if(arr[i] % 2 == 0) {
                int tmp = arr[pos];
                arr[pos] = arr[i];
                arr[i] = tmp;
                pos++;
            }
        }
        System.out.print(Arrays.toString(arr) + " count = " + pos);
    }
}
