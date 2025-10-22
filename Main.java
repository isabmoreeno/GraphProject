import java.io.UnsupportedEncodingException;

public class Main {
    public static void main(String[] args) throws UnsupportedEncodingException {
        Graph<String> g = new Graph<>();

        g.addVertex("Joao");
        g.addVertex("Maria");
        g.addVertex("Carlos");
        g.addVertex("Camargo");
        g.addVertex("Josue");
        g.addVertex("Camila");

        g.addEdge("Joao", "Maria");
        g.addEdge("Maria", "Carlos");
        g.addEdge("Carlos", "Camargo");
        g.addEdge("Camargo", "Josue");
        g.addEdge("Josue", "Camila");
        g.addEdge("Camila", "Maria");

        System.setOut(new java.io.PrintStream(System.out, true, "UTF-8"));

        System.out.println("Lista de Adjacencia:");
        g.printGraph();

        System.out.println("\nMatriz de Adjacencia:");
        GraphAdjacencyMatrix<String> matrix = new GraphAdjacencyMatrix<>(g);
        matrix.printMatrix();

        System.out.println();
        matrix.printVertex();

        System.out.println();
        g.bfs("Joao");
    }
}
