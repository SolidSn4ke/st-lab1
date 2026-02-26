import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.stream.Stream;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import itmo.st.lab1.task1.Arctg;

public class ArctgTest {

    Arctg arctg = new Arctg();

    private static Stream<Arguments> genTestValues() {
        return Stream.of(
                Arguments.of(0.0, 0.0));
    }

    @ParameterizedTest
    @MethodSource("genTestValues")
    public void givenValue_whenCalcAngle_thenReturnAngle(Double input, Double expected) {
        assertEquals(arctg.arctg(input), expected);
    }
}
