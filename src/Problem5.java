public class Problem5 {
    static void main(String[] args) {
        int[] arr = {1, 5, 8, 2, 6};
        int maxHigh = arr[0];
        for(int i = 0; i < arr.length; i++) {
            if(arr[i] > maxHigh) {
                maxHigh = arr[i];
            }
        }


        for(int i = maxHigh; i > 0; i--) {
            for(int j = 0; j < arr.length; j++) {
                if(arr[j] >= i) {
                    System.out.print("*  ");
                } else {
                    System.out.print("   ");
                }
            }
            System.out.println();


        }
    }
}
