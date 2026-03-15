package observer;

public interface Observable {
    void agregarObserver(Observer o);
    void eliminarObserver(Observer o);
    void notificarObservers();
}
