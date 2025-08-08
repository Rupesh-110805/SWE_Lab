import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class BinarySearchTest {
    @Test
    void testBinarySearchTargetFound() {
        int[] array = {1, 3, 5, 7, 9, 11};
        int target = 7;
        int result = BinarySearch.binarySearch(array, target);
        assertEquals(3, result);
    }

    @Test
    void testBinarySearchTargetNotFound() {
        int[] array = {1, 3, 5, 7, 9, 11};
        int target = 8;
        int result = BinarySearch.binarySearch(array, target);
        assertEquals(-1, result);
    }

    @Test
    void testBinarySearchEmptyArray() {
        int[] array = {};
        int target = 5;
        int result = BinarySearch.binarySearch(array, target);
        assertEquals(-1, result);
    }

    @Test
    void testBinarySearchSingleElement() {
        int[] array = {5};
        int target = 5;
        int result = BinarySearch.binarySearch(array, target);
        assertEquals(0, result);
    }

    @Test
    void testBinarySearchNegativeNumbers() {
        int[] array = {-10, -5, 0, 5, 10};
        int target = -5;
        int result = BinarySearch.binarySearch(array, target);
        assertEquals(1, result);
    }
}