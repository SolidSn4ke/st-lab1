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
                Arguments.of(0.0, 0.0),
                Arguments.of(Math.pow(3.0, -0.5), Math.PI / 6.0),
                Arguments.of(1.0, Math.PI / 4.0),
                Arguments.of(Math.pow(3.0, 0.5), Math.PI / 3.0),
                Arguments.of(-Math.pow(3.0, -0.5), -Math.PI / 6.0),
                Arguments.of(-1.0, -Math.PI / 4.0),
                Arguments.of(-Math.pow(3.0, 0.5), -Math.PI / 3.0),
                Arguments.of(Double.POSITIVE_INFINITY, Math.PI / 2.0),
                Arguments.of(Double.NEGATIVE_INFINITY, -Math.PI / 2.0),
                Arguments.of(Double.NaN, Double.NaN),
                Arguments.of(null, null));
    }

    @ParameterizedTest
    @MethodSource("genTestValues")
    public void givenValue_whenCalcAngle_thenReturnAngle(Double input, Double expected) {
        assertEquals(expected, arctg.arctg(input));
    }
}
