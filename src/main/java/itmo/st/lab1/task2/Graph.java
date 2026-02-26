package itmo.st.lab1.task2;

import java.util.HashMap;
import java.util.LinkedList;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class Graph {
    HashMap<Integer, LinkedList<Integer>> representation;
}
