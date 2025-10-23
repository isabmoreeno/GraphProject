import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Set;

/**
 *
 * @author amaffeis
 */
public class Graph<T> {
    // Mudança: Usando ArrayList para a lista principal de vértices
    private ArrayList<Vertex<T>> vertices;

    public Graph() {
        this.vertices = new ArrayList<>();
    }

    /*
     * Adiciona um novo vértice ao grafo
     */
    public void addVertex(T data) {
        if (getVertex(data) != null) {
            System.out.println("Vértice " + data + " já existe.");
            return;
        }
        // Mudança: Adiciona diretamente ao ArrayList
        vertices.add(new Vertex<>(data)); 
    }

    /*
     * Adiciona uma aresta (ligação) entre dois vértices
     * O grafo é não direcionado, então adiciona nos dois sentidos.
     */
    public void addEdge(T from, T to) {
        Vertex<T> v1 = getVertex(from);
        Vertex<T> v2 = getVertex(to);

        if (v1 == null || v2 == null) {
            System.out.println("Um dos vértices não existe.");
            return;
        }

        // Adiciona a conexão nos dois lados (não direcionado)
        v1.getAdjacencyList().add(v2);
        v2.getAdjacencyList().add(v1);
    }

    /*
     * Busca um vértice pelo seu valor
     */
    public Vertex<T> getVertex(T data) {
        // Mudança: Itera sobre o ArrayList
        for (Vertex<T> current : vertices) {
            if (current.getData().equals(data)) {
                return current;
            }
        }
        return null;
    }

    /**
     * Retorna a lista de todos os vértices do grafo.
     */
    // Mudança: O getter retorna o ArrayList
    public ArrayList<Vertex<T>> getVertices() {
        return vertices;
    }

    /*
     * Imprime o grafo completo (lista de adjacência)
     */
    public void printGraph() {
        // Mudança: Itera sobre o ArrayList de vértices
        for (Vertex<T> vertex : vertices) {
            System.out.print(vertex.getData() + " -> ");
            
            // Mudança: Itera sobre o ArrayList de adjacência
            for (Vertex<T> adjVertex : vertex.getAdjacencyList()) {
                System.out.print(adjVertex.getData() + " ");
            }

            System.out.println();
        }
    }

    /*
     * Exemplo de busca em largura (BFS)
     */
    public void bfs(T start) {
        Vertex<T> startVertex = getVertex(start);
        if (startVertex == null) {
            System.out.println("Vértice inicial não encontrado.");
            return;
        }

        Set<T> visitados = new HashSet<>();
        Queue<Vertex<T>> fila = new LinkedList<>();

        fila.add(startVertex);
        visitados.add(start);

        System.out.print("BFS a partir de " + start + ": ");

        while (!fila.isEmpty()) {
            Vertex<T> atual = fila.poll();
            System.out.print(atual.getData() + " ");

            // Mudança: Itera sobre o ArrayList de adjacência
            for (Vertex<T> vizinho : atual.getAdjacencyList()) {
                if (!visitados.contains(vizinho.getData())) {
                    fila.add(vizinho);
                    visitados.add(vizinho.getData());
                }
            }
        }
        System.out.println();
    }
}