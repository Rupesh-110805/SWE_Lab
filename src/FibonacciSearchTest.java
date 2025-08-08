import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FibonacciSearchTest {

    @Test
    void testTargetFound() {
        int[] array  = {2,4,6,8,10,12,14};
        int target   = 10;
        int result   = FibonacciSearch.search(array, target);
        assertEquals(4, result);          // index of 10
    }

    @Test
    void testTargetNotFound() {
        int[] array  = {2,4,6,8,10,12,14};
        int target   = 11;
        int result   = FibonacciSearch.search(array, target);
        assertEquals(-1, result);         // 11 is absent
    }

    @Test
    void testEmptyArray() {
        int[] array  = {};
        int target   = 5;
        int result   = FibonacciSearch.search(array, target);
        assertEquals(-1, result);         // nothing to search
    }

    @Test
    void testSingleElementPresent() {
        int[] array  = {5};
        int target   = 5;
        int result   = FibonacciSearch.search(array, target);
        assertEquals(0, result);          // only element, index 0
    }

    @Test
    void testSingleElementAbsent() {
        int[] array  = {5};
        int target   = 7;
        int result   = FibonacciSearch.search(array, target);
        assertEquals(-1, result);         // 7 not present
    }

    @Test
    void testNegativeNumbers() {
        int[] array  = {-10,-5,0,5,10};
        int target   = -5;
        int result   = FibonacciSearch.search(array, target);
        assertEquals(1, result);          // index of -5
    }

    @Test
    void testFirstElement() {
        int[] array  = {2,4,6,8,10};
        int target   = 2;
        int result   = FibonacciSearch.search(array, target);
        assertEquals(0, result);          // first element
    }

    @Test
    void testLastElement() {
        int[] array  = {2,4,6,8,10};
        int target   = 10;
        int result   = FibonacciSearch.search(array, target);
        assertEquals(4, result);          // last element
    }

    @Test
    void testDuplicatesReturnFirstMatch() {
        int[] array  = {3,3,3,3};
        int target   = 3;
        int result   = FibonacciSearch.search(array, target);
        assertEquals(0, result);          // implementation returns first match
    }

    @Test
    void testLargeArrayMiddle() {
        int[] array  = intRange();   // [1..1000]
        int target   = 500;
        int result   = FibonacciSearch.search(array, target);
        assertEquals(499, result);         // zero-based index
    }

    // --- helper to create contiguous range ---
    private static int[] intRange() {
        int[] arr = new int[1000 - 1 + 1];
        for (int i = 0; i < arr.length; i++) arr[i] = 1 + i;
        return arr;
    }
}
