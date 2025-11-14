import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class oddEvenCheckerTest {


    @Test
    public void testOddEvenChecker() {


        OddEvenChecker checker = new OddEvenChecker();


        assertTrue(checker.isEven(8));

        assertFalse(checker.isOdd(8));


    }
}
