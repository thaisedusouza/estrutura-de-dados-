package kernelmjr.demo;

import java.util.NoSuchElementException;

public class Sprint05ManualPriorityHeap {

    private int[] data;
    private int size;
    private int capacity;

    public Sprint05ManualPriorityHeap(int capacity) {
        this.capacity = capacity;
        this.data = new int[capacity];
        this.size = 0;
    }

    public Sprint05ManualPriorityHeap() {
        this(10);
    }

    /**
     * Retorna o elemento de maior prioridade (raiz) sem remover.
     */
    public int peekMax() {
        if (isEmpty()) {
            throw new NoSuchElementException("Erro: Underflow do Heap (O heap está vazio).");
        }
        return this.data[0];
    }

    /**
     * Alias para o método add() para manter compatibilidade com a classe Demo.
     */
    public void insert(int value) {
        this.add(value);
    }

    public void add(int value) {
        if (size == capacity) {
            throw new IllegalStateException("Erro: Overflow do Heap (Capacidade máxima atingida). Degradação elegante ativada.");
        }
        
        data[size] = value;
        int currentIndex = size;
        size++;

        // Up-Heap (Sift-Up)
        while (currentIndex > 0) {
            int parentIndex = (currentIndex - 1) / 2;
            if (data[currentIndex] > data[parentIndex]) {
                int temp = data[currentIndex];
                data[currentIndex] = data[parentIndex];
                data[parentIndex] = temp;
                currentIndex = parentIndex;
            } else {
                break;
            }
        }
    }

    public int extractMax() {
        if (isEmpty()) {
            throw new IllegalStateException("Erro: Underflow do Heap (O heap está vazio).");
        }
        int max = data[0];
        data[0] = data[size - 1];
        size--;
        heapifyDown(0);
        return max;
    }

    public int poll() {
        return extractMax();
    }

    private void heapifyDown(int index) {
        int largest = index;
        int leftChild = 2 * index + 1;
        int rightChild = 2 * index + 2;

        if (leftChild < size && data[leftChild] > data[largest]) {
            largest = leftChild;
        }

        if (rightChild < size && data[rightChild] > data[largest]) {
            largest = rightChild;
        }

        if (largest != index) {
            int swap = data[index];
            data[index] = data[largest];
            data[largest] = swap;
            heapifyDown(largest);
        }
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }
}