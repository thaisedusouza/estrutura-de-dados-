public class Sprint04ManualCircularQueue {
    private int[] data;
    private int head;
    private int tail;
    private int size;
    private int capacity;

    public Sprint04ManualCircularQueue(int capacity) {
        this.capacity = capacity;
        this.data = new int[capacity];
        this.head = 0;
        this.tail = 0;
        this.size = 0;
    }

    public void enqueue(int value) {
        if (size == capacity) {
            throw new IllegalStateException("Erro: Overflow da Fila (Capacidade máxima atingida). Degradação elegante ativada.");
        }
        data[tail] = value;
        tail = (tail + 1) % capacity;
        size++;
    }

    public int dequeue() {
        if (isEmpty()) {
            throw new IllegalStateException("Erro: Underflow da Fila (A fila está vazia).");
        }
        int value = data[head];
        head = (head + 1) % capacity;
        size--;
        return value;
    }

    public int peek() {
        if (isEmpty()) {
            throw new IllegalStateException("A fila está vazia.");
        }
        return data[head];
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == capacity;
    }

    public int size() {
        return size;
    }
}