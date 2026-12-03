import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FlipTest {

    @Test
    void theAllSumOfElementsThatAreOddAreFlipped(){
        int [] numbers = {3, 4, 3, 8, 2, 1};
        int [] result = {4, 3, 8, 3, 1, 2};
        assertArrayEquals(result, Flip.flipSumOfOdd(numbers));
    }

    @Test
    void theAllSumOfElementsThatAreEvenAreNotFlipped(){
        int [] numbers = {2, 4, 3, 8, 2, 1, 5, 5};
        int [] result = {2, 4, 8, 3, 1, 2, 5, 5};
        assertArrayEquals(result, Flip.flipSumOfOdd(numbers));
    }
}