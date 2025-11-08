import java.util.Arrays;

public class Problem7 {
    static void main(String[] args) {
        int[] arra = {3, 5, 8, 9, 11, 13, 14, 14, 19};
        int[] arrb = {15, 11, 2, 2, 0, -1};

        int[] arrc = new int[arra.length + arrb.length];

        for(int i = 0; i < arrc.length; i++) {
            if(i < arra.length) {
                arrc[i] = arra[i];
            } else {
                arrc[i] = arrb[i - arra.length];
            }
        }



        for(int i = 0; i < arrc.length - 1; i++) {
            for(int j = 0; j < arrc.length - 1 - i; j++) {
                if(arrc[j] > arrc[j + 1]) {
                    // Swap elements
                    int tmp = arrc[j];
                    arrc[j] = arrc[j + 1];
                    arrc[j + 1] = tmp;
                }
            }
        }

        System.out.println(Arrays.toString(arrc));
    }
}
