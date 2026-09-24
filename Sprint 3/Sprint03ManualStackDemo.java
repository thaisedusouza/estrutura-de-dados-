public class Sprint03ManualStackDemo {
    public static void main(String[] args) {
        // Instancia a pilha manual com capacidade 5
        Sprint03ManualStack pilha = new Sprint03ManualStack(5);

        System.out.println("=== SPRINT 03 - MANUAL STACK ===");
        System.out.println("Estrutura: Pilha");
        System.out.println("Comportamento: LIFO");
        System.out.println();

        System.out.println("=== PUSH (Inserindo elementos) ===");
        pilha.push(10);
        System.out.println("Empilhado: 10");
        pilha.push(20);
        System.out.println("Empilhado: 20");
        pilha.push(30);
        System.out.println("Empilhado: 30");
        pilha.push(40);
        System.out.println("Empilhado: 40");

        System.out.println();
        System.out.println("=== PEEK (Consultando o topo) ===");
        System.out.println("Topo atual: " + pilha.peek());

        System.out.println();
        System.out.println("=== POP / DESEMPILHAMENTO (Ordem LIFO rigorosa) ===");
        while (!pilha.isEmpty()) {
            System.out.println("Desempilhado: " + pilha.pop());
        }
        
        System.out.println();
        System.out.println("Pilha vazia com sucesso. Estado seguro restaurado.");
    }
}