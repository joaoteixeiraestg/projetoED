package estruturas;

public class ElementNotFoundException extends RuntimeException {

    public ElementNotFoundException() {
        super("Elemento nao encontrado");
    }

    public ElementNotFoundException(String collection) {
        super("Elemento nao encontrado em " + collection);
    }
}

