package kernelmjr.demo;

public class Sprint05ManualPriorityHeapDemo {

    public static void main(String[] args) {
        System.out.println("=== SPRINT 05 - MANUAL PRIORITY HEAP ===");
        System.out.println("Estrutura: Max-Heap Binário (Extração por Prioridade)\n");

        Sprint05ManualPriorityHeap heap = new Sprint05ManualPriorityHeap(6);

        System.out.println("=== INSERÇÃO (Comportamento Up-Heap O(log n)) ===");
        int[] valores = {20, 15, 30, 40, 10};
        for (int v : valores) {
            heap.insert(v);
            System.out.println("Inserido: " + v + " | Raiz atual (Maior prioridade): " + heap.peekMax());
        }

        System.out.println("\n=== DESAFIO: SIMULAÇÃO DE GARGALO (Overflow / Edge-Case) ===");
        try {
            System.out.println("Tentando inserir em capacidade máxima (6 elementos já ocupados)...");
            heap.insert(50); // Preenche a capacidade (6/6)
            heap.insert(60); // Dispara o overflow (7º elemento)
        } catch (IllegalStateException e) {
            System.out.println("[ALERTA DO SISTEMA] Falha de limite interceptada com sucesso!");
            System.out.println("[LOG DE ERRO] " + e.getMessage());
            System.out.println("[RECUPERAÇÃO] Degradação graciosa aplicada. O heap manteve os dados íntegros.");
        }

        System.out.println("\n=== EXTRAÇÃO DA MAIOR PRIORIDADE (Comportamento Down-Heap O(log n)) ===");
        System.out.println("Ordem decrescente rigorosa (Do maior para o menor):");
        while (!heap.isEmpty()) {
            System.out.println("Extraído (Maior Prioridade): " + heap.extractMax());
        }

        System.out.println("\n[Sistema Estabilizado] Heap esvaziado com sucesso e pronto para novas operações.");
    }
}