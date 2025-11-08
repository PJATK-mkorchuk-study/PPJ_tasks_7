public class Problem1 {
    static void main(String[] args) {
        int[] arr = {2, 5, 3, 2, 1, 3, 6, 5, 3};

        boolean printed = false;


        for(int i = 0; i < arr.length - 1; i++) {
            for(int j = 0; j < i; j++) {
                if(arr[i] == arr[j]) {
                    printed = true;
                    break;
                }
            }

            if(printed) {
                System.out.print(arr[i] + " ");
            }
        }

    }
}
