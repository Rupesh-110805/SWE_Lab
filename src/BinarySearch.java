public class BinarySearch {
    public static int binarySearch(int[] array, int target) {
        int left = 0, right = array.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (array[mid] == target) return mid;
            if (array[mid] < target) left = mid + 1;
            else right = mid - 1;
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] sortedArray = {2,4,6,8,10,12,14};
        System.out.println("Index of 10: " + binarySearch(sortedArray, 10));
    }
}

