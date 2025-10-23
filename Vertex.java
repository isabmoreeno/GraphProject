import java.util.ArrayList;

/**
 *
 * @author amaffeis
 */
public class Vertex<T> {
    private final T data;
    // Mudança: Usando ArrayList nativo do Java
    private final ArrayList<Vertex<T>> adjacencyList; 

    public Vertex(T data) {
        this.data = data;
        this.adjacencyList = new ArrayList<>();
    }

    public T getData() {
        return data;
    }

    // Mudança: O getter retorna o ArrayList
    public ArrayList<Vertex<T>> getAdjacencyList() {
        return adjacencyList;
    }

    @Override
    public String toString() {
        return String.valueOf(data);
    }
}