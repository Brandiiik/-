import java.util.ArrayList;
import java.util.List;

public class AdjacencyListGraph {
    private List<List<Integer>> adjLists;
    private int numVertices;

    public AdjacencyListGraph(int numVertices) {
        this.numVertices = numVertices;
        adjLists = new ArrayList<>(numVertices);
        for (int i = 0; i < numVertices; i++) {
            adjLists.add(new ArrayList<>());
        }
    }

    public void addEdge(int i, int j) {
        adjLists.get(i).add(j);
        adjLists.get(j).add(i); // Для неориентированного графа
    }

    public List<Integer> getNeighbors(int i) {
        return adjLists.get(i);
    }

    // Другие методы
}
