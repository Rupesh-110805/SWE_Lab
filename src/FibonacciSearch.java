public class FibonacciSearch {

    public static int search(int[] arr, int key) {
        int n = arr.length;
        int fibMm2 = 0;
        int fibMm1 = 1;
        int fibM  = fibMm2 + fibMm1;
        while (fibM < n) {
            fibMm2 = fibMm1;
            fibMm1 = fibM;
            fibM   = fibMm1 + fibMm2;
        }

        int offset = -1;

        while (fibM > 1) {
            int i = Math.min(offset + fibMm2, n - 1);

            if (arr[i] < key) {
                fibM  = fibMm1;
                fibMm1 = fibMm2;
                fibMm2 = fibM - fibMm1;
                offset = i;
            } else if (arr[i] > key) {
                fibM  = fibMm2;
                fibMm1 = fibMm1 - fibMm2;
                fibMm2 = fibM - fibMm1;
            } else {
                return i;
            }
        }
        if (fibMm1 == 1 && offset + 1 < n && arr[offset + 1] == key) {
            return offset + 1;
        }
        return -1;
    }
    private FibonacciSearch() {}
}

