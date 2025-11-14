import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class LargestNumberFinderTest {

    @Test
    public void testLargestNumberFinder() {

        LargestNumberFinder checker = new LargestNumberFinder();


        assertEquals(18, checker.findLargest(new int[]{14, 16, 2, 10, 18}));


    }
}
