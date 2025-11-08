import java.util.Arrays;

public class Problem3 {
    static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        int n = 3;
        int[] rotatedArray = new int[arr.length];
        System.arraycopy(arr, n % arr.length, rotatedArray, 0, arr.length - (n % arr.length));
        System.arraycopy(arr, 0, rotatedArray, arr.length - (n % arr.length), n % arr.length);
        System.out.println(Arrays.toString(rotatedArray));
    }
}
