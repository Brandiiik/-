#include <iostream>
#include <vector>
#include <queue>

using namespace std;

class Graph {
private:
    int numVertices;
    vector<vector<int>> adjList; // Список смежности

public:
    Graph(int vertices) : numVertices(vertices), adjList(vertices) {}

    // Добавить ребро в граф
    void addEdge(int u, int v) {
        adjList[u].push_back(v);
        adjList[v].push_back(u); // Удалить эту строку, если граф ориентированный
    }

    // Распечатать граф (список смежности)
    void printGraph() {
        for (int v = 0; v < numVertices; ++v) {
            cout << "Vertex " << v << ": ";
            for (int neighbor : adjList[v]) {
                cout << neighbor << " ";
            }
            cout << endl;
        }
    }

    // Обход в ширину (BFS)
    void BFS(int startVertex) {
        vector<bool> visited(numVertices, false);
        queue<int> q;

        visited[startVertex] = true;
        q.push(startVertex);

        cout << "BFS starting from vertex " << startVertex << ": ";

        while (!q.empty()) {
            int currentVertex = q.front();
            q.pop();
            cout << currentVertex << " ";

            for (int neighbor : adjList[currentVertex]) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    q.push(neighbor);
                }
            }
        }
        cout << endl;
    }

    // Обход в глубину (DFS) - вспомогательная функция
    void DFSUtil(int vertex, vector<bool> &visited) {
        visited[vertex] = true;
        cout << vertex << " ";

        for (int neighbor : adjList[vertex]) {
            if (!visited[neighbor]) {
                DFSUtil(neighbor, visited);
            }
        }
    }

    // Обход в глубину (DFS)
    void DFS(int startVertex) {
        vector<bool> visited(numVertices, false);
        cout << "DFS starting from vertex " << startVertex << ": ";
        DFSUtil(startVertex, visited);
        cout << endl;
    }

};

int main() {
    // Создаем граф с 6 вершинами
    Graph g(6);

    // Добавляем ребра
    g.addEdge(0, 1);
    g.addEdge(0, 2);
    g.addEdge(1, 3);
    g.addEdge(2, 4);
    g.addEdge(3, 5);
    g.addEdge(4, 5);

    // Распечатываем граф
    cout << "Graph representation (Adjacency List):" << endl;
    g.printGraph();

    // Обход в ширину
    g.BFS(0);

    // Обход в глубину
    g.DFS(0);

    return 0;
}
