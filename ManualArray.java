
/**
 * Vetor dinÃ¢mico implementado manualmente.
 *
 * Motivo: demonstrar a mecÃ¢nica de uma estrutura de armazenamento sequencial,
 * detalhando como o acesso por Ã­ndice ocorre em tempo constante O(1) e como o
 * crescimento
 * dinÃ¢mico da estrutura Ã© gerenciado sem depender do java.util.ArrayList.
 */
public final class ManualArray<T> {

    // O array base que armazenarÃ¡ os dados de forma sequencial na memÃ³ria.
    private Object[] data;

    // O nÃºmero exato de elementos que o usuÃ¡rio enxerga dentro do array (pode ser
    // menor que a capacidade real de data[]).
    private int size;

    /**
     * Construtor padrÃ£o. Inicializa o array com uma capacidade inicial de 8.
     * Custo: O(1)
     */
    public ManualArray() {
        this(8);
    }

    /**
     * Construtor que permite definir a capacidade inicial do array.
     * Custo: O(1)
     * 
     * @param capacity A capacidade inicial desejada.
     */
    public ManualArray(int capacity) {
        // Garante pelo menos capacidade 1 para evitar arrays de tamanho 0.
        data = new Object[Math.max(1, capacity)];
        size = 0;
    }

    /**
     * Retorna a quantidade de elementos armazenados logicamente no array.
     * Custo: O(1)
     * 
     * @return O tamanho lÃ³gico do array.
     */
    public int size() {
        return size;
    }

    /**
     * Verifica se o array estÃ¡ vazio.
     * Custo: O(1)
     * 
     * @return true se o array nÃ£o possuir elementos, false caso contrÃ¡rio.
     */
    public boolean isEmpty() {
        return size == 0;
    }

    /**
     * Adiciona um elemento no final do array.
     * Custo MÃ©dio (Amortizado): O(1). No pior caso (quando precisa redimensionar e
     * copiar tudo), Ã© O(n).
     * 
     * @param value O valor a ser adicionado.
     */
    public void add(T value) {
        // A inserÃ§Ã£o no final (append) Ã© o caso mais comum e eficiente.
        insertAt(size, value);
    }

    /**
     * Insere um elemento em uma posiÃ§Ã£o especÃ­fica do array.
     * Custo Dominante (Pior Caso): O(n), pois precisamos "empurrar" todos os
     * elementos
     * seguintes uma posiÃ§Ã£o para a direita (Shift Right) para abrir espaÃ§o no
     * meio do array.
     * 
     * @param index A posiÃ§Ã£o desejada.
     * @param value O valor a ser inserido.
     */
    public void insertAt(int index, T value) {
        checkPosition(index); // Garante que o Ã­ndice nÃ£o cria buracos na estrutura
        ensureCapacity(size + 1); // Garante que hÃ¡ espaÃ§o na memÃ³ria para o novo item

        // Desloca elementos para abrir espaÃ§o na posiÃ§Ã£o solicitada (shift right).
        // Custo O(n)
        for (int i = size; i > index; i--) {
            data[i] = data[i - 1];
        }

        // Insere o elemento na posiÃ§Ã£o que agora estÃ¡ livre
        data[index] = value;
        size++;
    }

    /**
     * Acessa o elemento na posiÃ§Ã£o indicada.
     * Custo: O(1) - Ponto forte do armazenamento sequencial, onde a CPU calcula
     * matematicamente a posiÃ§Ã£o da memÃ³ria e vai direto atÃ© ela.
     * 
     * @param index O Ã­ndice do elemento.
     * @return O valor armazenado na posiÃ§Ã£o.
     */
    @SuppressWarnings("unchecked")
    public T get(int index) {
        checkIndex(index);
        return (T) data[index];
    }

    /**
     * Substitui o elemento em uma posiÃ§Ã£o especÃ­fica.
     * Custo: O(1) - Acesso direto de memÃ³ria.
     * 
     * @param index A posiÃ§Ã£o do elemento a ser substituÃ­do.
     * @param value O novo valor.
     */
    public void set(int index, T value) {
        checkIndex(index);
        data[index] = value;
    }

    /**
     * Remove um elemento de uma posiÃ§Ã£o especÃ­fica do array.
     * Custo Dominante (Pior Caso): O(n), pois apÃ³s a remoÃ§Ã£o, precisamos "puxar"
     * todos os elementos seguintes uma posiÃ§Ã£o para a esquerda para tapar o
     * buraco
     * e manter os dados sequenciais.
     * 
     * @param index A posiÃ§Ã£o do elemento a ser removido.
     * @return O elemento que foi removido.
     */
    @SuppressWarnings("unchecked")
    public T removeAt(int index) {
        checkIndex(index);
        T removed = (T) data[index];

        // Compacta o vetor para manter elementos contÃ­guos apÃ³s remoÃ§Ã£o (shift
        // left).
        // Custo O(n)
        for (int i = index; i < size - 1; i++) {
            data[i] = data[i + 1];
        }

        // Limpa a Ãºltima referÃªncia para evitar vazamento de memÃ³ria (Memory Leak).
        // Se nÃ£o fizermos isso, o objeto antigo continuarÃ¡ referenciado e nÃ£o serÃ¡
        // apagado pelo Garbage Collector.
        data[size - 1] = null;
        size--;
        return removed;
    }

    /**
     * Remove todos os elementos do array.
     * Custo: O(n) para limpar todas as referÃªncias de memÃ³ria.
     */
    public void clear() {
        for (int i = 0; i < size; i++) {
            data[i] = null;
        }
        size = 0;
    }

    /**
     * MÃ©todo interno para garantir que o array tenha a capacidade solicitada.
     * Se a capacidade atual for insuficiente, cria-se um novo array com o dobro do
     * tamanho.
     * Custo: O(n) no momento da realocaÃ§Ã£o, pois precisa copiar todos os N
     * elementos antigos.
     * 
     * @param needed A capacidade mÃ­nima necessÃ¡ria.
     */
    private void ensureCapacity(int needed) {
        // Se a capacidade jÃ¡ suporta a nova inserÃ§Ã£o, nÃ£o fazemos nada (Custo O(1))
        if (needed <= data.length) {
            return;
        }

        // Dobrar a capacidade reduz o custo amortizado de realocaÃ§Ã£o (Trade-off
        // clÃ¡ssico: DesperdiÃ§a MemÃ³ria para ganhar Tempo).
        // Se aumentÃ¡ssemos apenas de 1 em 1 toda vez, o custo seria O(n^2) em
        // mÃºltiplas inserÃ§Ãµes.
        Object[] bigger = new Object[data.length * 2];

        // Copia os elementos antigos para o array novo. Custo O(n)
        for (int i = 0; i < data.length; i++) {
            bigger[i] = data[i];
        }

        // Substitui a referÃªncia para o array novo, o Garbage Collector do Java
        // cuidarÃ¡ de limpar o array antigo
        data = bigger;
    }

    /**
     * Verifica se o Ã­ndice fornecido Ã© vÃ¡lido para leitura ou alteraÃ§Ã£o.
     * LanÃ§a erro caso o Ã­ndice seja menor que zero ou maior que o Ãºltimo Ã­ndice
     * existente.
     * 
     * @param index O Ã­ndice a ser checado.
     */
    private void checkIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("index=" + index + ", size=" + size);
        }
    }

    /**
     * Verifica se o Ã­ndice fornecido Ã© vÃ¡lido para inserÃ§Ã£o.
     * Diferente do checkIndex, ele permite que se tente inserir exatamente no
     * 'size' (no final absoluto da lista).
     * 
     * @param index O Ã­ndice a ser checado.
     */
    private void checkPosition(int index) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("index=" + index + ", size=" + size);
        }
    }
}
