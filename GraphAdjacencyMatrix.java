import java.util.ArrayList;

public class GraphAdjacencyMatrix<T> {

    private int[][] matrix;
    private ArrayList<Vertex<T>> vertices;

    // Construtor: cria a matriz a partir do grafo
    public GraphAdjacencyMatrix(Graph<T> g) {
        this.vertices = new ArrayList<>();

        // Copiar vértices do grafo
        Node<Vertex<T>> current = g.getVertices().getHead();
        while (current != null) {
            vertices.add(current.getData());
            current = current.getNext();
        }

        int n = vertices.size();
        matrix = new int[n][n];

        // Preencher a matriz com base nas conexões
        for (int i = 0; i < n; i++) {
            Vertex<T> v = vertices.get(i);
            Node<Vertex<T>> adj = v.getAdjacencyList().getHead();

            while (adj != null) {
                int j = vertices.indexOf(adj.getData());
                matrix[i][j] = 1;
                adj = adj.getNext();
            }
        }
    }

    // Exibir matriz de adjacência
    public void printMatrix() {
        System.out.print("\t");
        for (int i = 0; i < vertices.size(); i++) {
            System.out.print(i + "\t");
        }
        System.out.println();

        for (int i = 0; i < matrix.length; i++) {
            System.out.print(i + "\t");
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + "\t");
            }
            System.out.println();
        }
    }

    // Exibir a lista de índices e nomes
    public void printVertex() {
        for (int i = 0; i < vertices.size(); i++) {
            System.out.println(i + " – " + vertices.get(i).getData());
        }
    }
}
