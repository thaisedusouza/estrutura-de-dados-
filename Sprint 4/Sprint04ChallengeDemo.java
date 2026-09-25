public class Sprint04ChallengeDemo {
    public static void main(String[] args) {
        Sprint04ManualCircularQueue fila = new Sprint04ManualCircularQueue(3);

        System.out.println("=== DESAFIO SPRINT 04: STRESS TEST & EDGE-CASE ===");
        System.out.println("Capacidade máxima definida: 3 elementos\n");

        try {
            System.out.println("[Fluxo Normal] Inserindo elemento 100...");
            fila.enqueue(100);
            System.out.println("[Fluxo Normal] Inserindo elemento 200...");
            fila.enqueue(200);
            System.out.println("[Fluxo Normal] Inserindo elemento 300...");
            fila.enqueue(300);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        System.out.println("\n--- GARGALO ATINGIDO: Tentando inserir além da capacidade ---");
        
        try {
            System.out.println("Tentativa de inserir elemento 400 em fila lotada...");
            fila.enqueue(400);
        } catch (IllegalStateException e) {
            System.out.println("[ALERTA DO SISTEMA] Falha de limite interceptada com sucesso!");
            System.out.println("[LOG DE ERRO] " + e.getMessage());
            System.out.println("[RECUPERAÇÃO] Estado do sistema preservado. Nenhum dado anterior foi corrompido.");
        }

        System.out.println("\n--- RECUPERAÇÃO DO SISTEMA (Drain & Wrap-around) ---");
        System.out.println("Limpando a fila para restaurar a operação normal:");
        while (!fila.isEmpty()) {
            System.out.println("Processado e removido: " + fila.dequeue());
        }

        System.out.println("\n[Sistema Estabilizado] A fila está vazia e pronta para novos ciclos de trabalho.");
    }
}