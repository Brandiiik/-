public class AdjacencyMatrixGraph {
    private int[][] matrix;
    private int numVertices;

    public AdjacencyMatrixGraph(int numVertices) {
        this.numVertices = numVertices;
        matrix = new int[numVertices][numVertices];
    }

    public void addEdge(int i, int j) {
        matrix[i][j] = 1;
        matrix[j][i] = 1; // Для неориентированного графа
    }

    public boolean hasEdge(int i, int j) {
        return matrix[i][j] == 1;
    }

    // Другие методы (удаление ребра, поиск соседей и т.д.)
}
