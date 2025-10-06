public class Fila {
    private int[] array;
    private int inicio;
    private int fim;
    private int tamanho;
    private int capacidade;

    
    public Fila(int capacidade) {
        this.capacidade = capacidade;
        this.array = new int[capacidade];
        this.inicio = 0;
        this.fim = -1;
        this.tamanho = 0;
}

public void enqueue(int valor) {
        if (tamanho == capacidade) {
            System.out.println("Fila cheia! Não é possível inserir " + valor);
            return;
        }
        fim = (fim + 1) % capacidade;
        array[fim] = valor;
        tamanho++;
    }

    
    public int dequeue() {
        if (isEmpty()) {
            System.out.println("Fila vazia! Não é possível remover.");
            return -1;
        }
        int valor = array[inicio];
        inicio = (inicio + 1) % capacidade;
        tamanho--;
        return valor;
    }

    
    public int peek() {
        if (isEmpty()) {
            System.out.println("Fila vazia!");
            return -1;
        }
        return array[inicio];
    }

    
    public boolean isEmpty() {
        return tamanho == 0;
    }

}
