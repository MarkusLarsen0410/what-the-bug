import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class StringStatisticsTest {

    @Test
    public void testStringStatistics() {

        StringStatistics checker = new StringStatistics();

        assertEquals(4, checker.countChars("Hej mit mavn mer markus", 'm'));




    }
}
