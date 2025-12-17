package estruturas;

/**
 * Excecao para colecao vazia
 */
public class EmptyCollectionException extends RuntimeException {

    public EmptyCollectionException() {
        super("Colecao vazia");
    }

    public EmptyCollectionException(String collection) {
        super(collection + " esta vazia");
    }
}

