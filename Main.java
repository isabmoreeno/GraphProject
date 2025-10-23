import java.io.UnsupportedEncodingException;

/**
 *
 * @author amaffeis
 */
public class Main {
    public static void main(String[] args) throws UnsupportedEncodingException {
        Graph<String> g = new Graph<>();
        
        // 1. Adicionar Vértices ao grafo
        g.addVertex("Zé");
        g.addVertex("João");
        g.addVertex("Maria");
        g.addVertex("Carlos");
        g.addVertex("Ana");
        g.addVertex("Paula");
        
        // 2. Adicionar Arestas ao grafo
        g.addEdge("Zé", "João");
        g.addEdge("João", "Maria");
        g.addEdge("Maria", "Carlos");
        g.addEdge("Carlos", "Ana");
        g.addEdge("Ana", "Paula");
        g.addEdge("Paula", "João");
        g.addEdge("Ana", "João");
        
        // 3. Criar a Matriz de Adjacência usando o NOVO CONSTRUTOR:
        // Passa o grafo 'g' como parâmetro.
        GraphAdjacencyMatrix<String> matrix = new GraphAdjacencyMatrix<>(g); 
        
        System.setOut(new java.io.PrintStream(System.out, true, "UTF-8"));
        
        System.out.println("Lista de Adjacência:");
        g.printGraph();
        
        System.out.println("\nMatriz de Adjacência");
        matrix.printMatrix();
        System.out.println("\nÍndices dos Vértices:");
        matrix.printVertex();

        System.out.println();
        g.bfs("Zé");
    }
}