package estruturas;

/**
 * Lista nao ordenada usando array
 */
public class ArrayUnorderedList<T> extends ArrayList<T> implements UnorderedListADT<T> {

    public ArrayUnorderedList() {
        super();
    }

    public ArrayUnorderedList(int initialCapacity) {
        super(initialCapacity);
    }

    /**
     * Adiciona no inicio
     */
    @Override
    public void addToFront(T element) {
        if (size() == list.length) {
            expandCapacity();
        }

        // mover tudo para a direita
        for (int i = rear; i > 0; i--) {
            list[i] = list[i - 1];
        }

        list[0] = element;
        rear++;
    }

    /**
     * Adiciona no fim
     */
    @Override
    public void addToRear(T element) {
        if (size() == list.length) {
            expandCapacity();
        }

        list[rear] = element;
        rear++;
    }

    /**
     * Adiciona depois de um elemento
     */
    @Override
    public void addAfter(T element, T target) throws ElementNotFoundException {
        // procurar o target
        int index = -1;
        for (int i = 0; i < rear; i++) {
            if (target.equals(list[i])) {
                index = i;
                break;
            }
        }

        if (index == -1) {
            throw new ElementNotFoundException("List");
        }

        if (size() == list.length) {
            expandCapacity();
        }

        // mover elementos para a direita
        for (int i = rear; i > index + 1; i--) {
            list[i] = list[i - 1];
        }

        list[index + 1] = element;
        rear++;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (int i = 0; i < rear; i++) {
            sb.append(list[i]);
            if (i < rear - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}

