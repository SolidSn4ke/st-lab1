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
                Arguments.of(Math.pow(3d, -0.5), Math.PI / 6d),
                Arguments.of(1d, Math.PI / 4d),
                Arguments.of(Math.pow(3d, 0.5), Math.PI / 3d),
                Arguments.of(-Math.pow(3d, -0.5), -Math.PI / 6d),
                Arguments.of(-1d, -Math.PI / 4d),
                Arguments.of(-Math.pow(3d, 0.5), -Math.PI / 3d),
                Arguments.of(Double.POSITIVE_INFINITY, Math.PI / 2d),
                Arguments.of(Double.NEGATIVE_INFINITY, -Math.PI / 2d),
                Arguments.of(Double.NaN, Double.NaN),
                Arguments.of(null, null));
    }

    @ParameterizedTest
    @MethodSource("genTestValues")
    public void givenValue_whenCalcAngle_thenReturnAngle(Double input, Double expected) {
        assertEquals(arctg.arctg(input), expected);
    }
}
