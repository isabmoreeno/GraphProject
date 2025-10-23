import java.util.ArrayList;

/**
 *
 * @author amaffeis
 */
public class GraphAdjacencyMatrix<T> {

    private boolean matrix[][];
    private ArrayList<T> vertex;
    
    /**
     * CONSTRUTOR: Cria a matriz de adjacência a partir de um Graph<T>
     */
    public GraphAdjacencyMatrix(Graph<T> g) {
        this.vertex = new ArrayList<>();
        
        // 1. Contar os vértices e preencher a lista 'vertex'
        ArrayList<Vertex<T>> graphVertices = g.getVertices();
        int dimension = graphVertices.size();
        
        for (Vertex<T> v : graphVertices) {
            this.vertex.add(v.getData());
        }

        // 2. Inicializar a matriz
        this.matrix = new boolean[dimension][dimension];

        // 3. Preencher a matriz de adjacência
        for (Vertex<T> fromVertex : graphVertices) {
            T fromData = fromVertex.getData();
            // Obtém o índice da linha (índice 'de')
            int fromIndex = this.vertex.indexOf(fromData); 

            // Itera sobre a lista de adjacência do vértice 'fromVertex'
            for (Vertex<T> toVertex : fromVertex.getAdjacencyList()) {
                T toData = toVertex.getData();
                // Obtém o índice da coluna (índice 'para')
                int toIndex = this.vertex.indexOf(toData); 

                // Marca a conexão na matriz
                if (fromIndex != -1 && toIndex != -1) {
                    this.matrix[fromIndex][toIndex] = true;
                }
            }
        }
    }
    
    // ... (restante dos métodos são os mesmos da resposta anterior) ...
    
    /**
     * Método auxiliar para obter índice do vértice.
     */
    private int getFromTo(T data) {
        return vertex.indexOf(data);
    }
    
    // Método original (não usado após o novo construtor, mas mantido)
    public void setVertex(T from, T to) {
        int fromIndex = getFromTo(from);
        int toIndex = getFromTo(to);
        if (fromIndex != -1 && toIndex != -1) {
            matrix[fromIndex][toIndex] = true;
        }
    }
    
    /**
     * Imprime a matriz de adjacência de forma formatada.
     */
    public void printMatrix() {
        // Imprimir cabeçalho (índices das colunas)
        System.out.print("  |");
        for (int i = 0; i < matrix.length; i++) {
            System.out.print("\t" + i);
        }
        System.out.println("\n--|" + "--------".repeat(matrix.length));

        // Imprimir corpo (índices das linhas e valores)
        for (int i = 0; i < matrix.length; i++) {
            System.out.print(i + " |");
            for (int j = 0; j < matrix[i].length; j++) {
                int cellValue = matrix[i][j] ? 1 : 0;
                System.out.print("\t" + cellValue);
            }
            System.out.println();
        }
    }
   
    /**
     * Imprime os índices e os respectivos nomes dos vértices.
     */
    public void printVertex() {
        for (int i = 0; i < vertex.size(); i++) {
            System.out.println(i + " - " + vertex.get(i));
        }
    }
}