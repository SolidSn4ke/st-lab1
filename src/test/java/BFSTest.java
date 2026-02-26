import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import itmo.st.lab1.task2.BFS;
import itmo.st.lab1.task2.Graph;

public class BFSTest {

    BFS bfs = new BFS();

    private static Stream<Arguments> getTestValues() {
        return Stream.of(
                Arguments.of(new HashMap<>(
                        Map.ofEntries(
                                Map.entry(0, new LinkedList<>(List.of(1, 3, 4))),
                                Map.entry(1, new LinkedList<>(List.of(0, 2, 3))),
                                Map.entry(2, new LinkedList<>(List.of(1, 4, 5))),
                                Map.entry(3, new LinkedList<>(List.of(0, 1, 5, 7))),
                                Map.entry(4, new LinkedList<>(List.of(0, 2))),
                                Map.entry(5, new LinkedList<>(List.of(2, 3))),
                                Map.entry(6, new LinkedList<>(List.of())),
                                Map.entry(7, new LinkedList<>(List.of(3))))),
                        new Integer[] { 0, 1, 3, 4, 2, 5, 7, null }, 0),
                Arguments.of(new HashMap<>(
                        Map.ofEntries(
                                Map.entry(0, new LinkedList<>(List.of())),
                                Map.entry(1, new LinkedList<>(List.of(2, 6))),
                                Map.entry(2, new LinkedList<>(List.of(1, 6))),
                                Map.entry(3, new LinkedList<>(List.of())),
                                Map.entry(4, new LinkedList<>(List.of(6))),
                                Map.entry(5, new LinkedList<>(List.of())),
                                Map.entry(6, new LinkedList<>(List.of(1, 2, 4))),
                                Map.entry(7, new LinkedList<>(List.of())))),
                        new Integer[] { 1, 2, 6, 4, null, null, null, null }, 1),
                Arguments.of(new HashMap<>(
                        Map.ofEntries(
                                Map.entry(0, new LinkedList<>(List.of(4))),
                                Map.entry(1, new LinkedList<>(List.of(3))),
                                Map.entry(2, new LinkedList<>(List.of())),
                                Map.entry(3, new LinkedList<>(List.of(1, 7))),
                                Map.entry(4, new LinkedList<>(List.of(0))),
                                Map.entry(5, new LinkedList<>(List.of(6, 7))),
                                Map.entry(6, new LinkedList<>(List.of(5, 7))),
                                Map.entry(7, new LinkedList<>(List.of(3, 5, 6))))),
                        new Integer[] { 5, 6, 7, 3, 1, null, null, null }, 5));
    }

    @ParameterizedTest
    @MethodSource("getTestValues")
    public void givenGraph_whenBFSCalc_thenReturnVisitOrder(HashMap<Integer, LinkedList<Integer>> representation,
            Integer[] expected, Integer startVertex) {
        Graph g = new Graph(representation);
        assertArrayEquals(expected, bfs.bfs(g, startVertex));
    }
}
