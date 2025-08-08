import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BinarySearchWhiteBoxTest {

    @Test
    void findsMiddleImmediately() {
        int[] arr = {1, 3, 5};
        assertEquals(1, BinarySearch.binarySearch(arr, 3));
    }


    @Test
    void movesRightThenFinds() {
        int[] arr = {1, 3, 5, 7, 9};
        assertEquals(4, BinarySearch.binarySearch(arr, 9));
    }


    @Test
    void movesLeftThenFinds() {
        int[] arr = {1, 3, 5, 7, 9};
        assertEquals(0, BinarySearch.binarySearch(arr, 1));
    }


    @Test
    void notFoundAfterBothDirections() {
        int[] arr = {1, 3, 5, 7, 9};
        assertEquals(-1, BinarySearch.binarySearch(arr, 4));
    }


    @Test
    void emptyArray() {
        assertEquals(-1, BinarySearch.binarySearch(new int[]{}, 5));
    }


    @Test
    void singleElementHitAndMiss() {
        assertEquals(0, BinarySearch.binarySearch(new int[]{5}, 5));
        assertEquals(-1, BinarySearch.binarySearch(new int[]{5}, 6));
    }


    @Test
    void largeValuesNoOverflow() {
        int[] arr = {Integer.MIN_VALUE, 0, Integer.MAX_VALUE};
        assertEquals(2, BinarySearch.binarySearch(arr, Integer.MAX_VALUE));
    }
}
