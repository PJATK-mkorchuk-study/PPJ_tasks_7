import java.util.Arrays;

public class Problem2 {
    static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};

        for(int i = 0; i < arr.length - 1; i++) {
            int tmp = arr[i];
            arr[i] = arr[i + 1];
            arr[i + 1] = tmp;
        }
        System.out.println(Arrays.toString(arr));
    }
}
