public class Sprint03ManualStack {
    private int[] data;
    private int top;
    private int capacity;

    // Construtor da Pilha
    public Sprint03ManualStack(int capacity) {
        this.capacity = capacity;
        this.data = new int[capacity];
        this.top = -1; // Pilha vazia começa com -1
    }

    // Operação Push (Inserir no Topo)
    public void push(int value) {
        if (top == capacity - 1) {
            throw new IllegalStateException("Erro: Overflow da Pilha (Capacidade máxima atingida).");
        }
        data[++top] = value;
    }

    // Operação Pop (Remover do Topo)
    public int pop() {
        if (isEmpty()) {
            throw new IllegalStateException("Erro: Underflow da Pilha (A pilha está vazia).");
        }
        return data[top--];
    }

    // Operação Peek (Consultar o Topo sem remover)
    public int peek() {
        if (isEmpty()) {
            throw new IllegalStateException("A pilha está vazia.");
        }
        return data[top];
    }

    // Verifica se está vazia
    public boolean isEmpty() {
        return top == -1;
    }
}