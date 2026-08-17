

public class KernelProcess {
    private final int pid;
    private final String name;
    private final int priority;

    public KernelProcess(int pid, String name, int priority) {
        this.pid = pid;
        this.name = name;
        this.priority = priority;
    }

    public int getPid() {
        return pid;
    }

    public String getName() {
        return name;
    }

    public int getPriority() {
        return priority;
    }

    // O toString facilita na hora de imprimir bonito na tela
    @Override
    public String toString() {
        return String.format("PID: %d | Nome: %-15s | Prioridade: %d", pid, name, priority);
    }
}