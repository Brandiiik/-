#include <iostream>
#include <vector>
#include <list>

int main() {
    // Создаем граф с 5 вершинами (0, 1, 2, 3, 4)
    int numVertices = 5;
    std::vector<std::list<int>> adjList(numVertices);

    // Добавляем рёбра (например, ненаправленный граф)
    // Ребро между вершинами 0 и 1
    adjList[0].push_back(1);
    adjList[1].push_back(0);

    // Ребро между вершинами 0 и 4
    adjList[0].push_back(4);
    adjList[4].push_back(0);

    // ... другие рёбра

    // Выводим список смежности для проверки
    for (int i = 0; i < numVertices; ++i) {
        std::cout << "Вершина " << i << ":";
        for (int neighbor : adjList[i]) {
            std::cout << " -> " << neighbor;
        }
        std::cout << std::endl;
    }

    return 0;
}
