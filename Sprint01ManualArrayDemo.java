    // Representação simples de um Processo do Kernel
    static class Processo {
        int pid;
        String nome;

        Processo(int pid, String nome) {
            this.pid = pid;
            this.nome = nome;
        }

        @Override
        public String toString() {
            return "PID " + pid + ": " + nome;
        }
    }

    public static void main(String[] args) {
        System.out.println("=== TABELA DE EVIDÊNCIA - MANUAL ARRAY (KERNEL PROCESSES) ===");

        // 1. Instanciamos com capacidade inicial 3
        ManualArray<Processo> tabelaProcessos = new ManualArray<>(3);

        // 2. Inserções normais no final (O(1))
        tabelaProcessos.add(new Processo(101, "systemd"));
        tabelaProcessos.add(new Processo(102, "kthreadd"));
        tabelaProcessos.add(new Processo(103, "syslogd"));

        // 3. Inserção no meio (Shift Right - O(N))
        tabelaProcessos.insertAt(1, new Processo(999, "watchdog"));

        // 4. Inserção que aciona o redimensionamento dinâmico (ensureCapacity)
        tabelaProcessos.add(new Processo(104, "networkd"));

        // Imprimindo a tabela de evidências
        System.out.printf("%-8s | %-25s | %-10s%n", "Índice", "Processo Armazenado", "Custo Acesso");
        System.out.println("---------------------------------------------------------");
        for (int i = 0; i < tabelaProcessos.size(); i++) {
            System.out.printf("[ %d ]    | %-25s | O(1)%n", i, tabelaProcessos.get(i));
        }
        System.out.println("---------------------------------------------------------");

        // 5. Leitura por índice (Demonstração O(1))
        System.out.println("\n--- Leitura Direta por Índice (O(1)) ---");
        System.out.println("Processo no índice 0: " + tabelaProcessos.get(0));
        System.out.println("Processo no índice 2: " + tabelaProcessos.get(2));

        // 6. Remoção e compactação (Shift Left - O(N))
        System.out.println("\n--- Remoção de Processo (Compactação O(N)) ---");
        Processo finalizado = tabelaProcessos.removeAt(1);
        System.out.println("Processo encerrado (removido do índice 1): " + finalizado);
        System.out.println("Novo tamanho da tabela: " + tabelaProcessos.size());

        System.out.println("\nTabela final após reorganização:");
        for (int i = 0; i < tabelaProcessos.size(); i++) {
            System.out.printf("[ %d ]    | %-25s%n", i, tabelaProcessos.get(i));
        }
        System.out.println("=========================================================");
    }