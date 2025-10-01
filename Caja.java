package Reflections.TP2;

public class Caja<T> {
    private T contenido;

    public Caja() {}

    public Caja(T contenido) {
        this.contenido = contenido;
    }

    public void setContenido(T contenido) {
        this.contenido = contenido;
    }

    public T getContenido() {
        return contenido;
    }

    @Override
    public String toString() {
        return "Caja con: " + contenido;
    }
}
