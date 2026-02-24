import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import itmo.st.lab1.task1.Arctg;

public class ArctgTest {

    Arctg arctg = new Arctg();

    @Test
    public void givenZeroValue_whenCalcAngle_thenReturnZeroAngle() {
        Double actualValue = arctg.arctg(0.0);
        Double expectedValue = 0.0;
        assertEquals(expectedValue, actualValue);
    }
}
