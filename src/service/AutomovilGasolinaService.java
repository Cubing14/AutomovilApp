package service;

import model.AutomovilGasolina;
import observer.Observable;
import observer.Observer;
import java.util.ArrayList;
import java.util.List;

/**
 * SINGLETON: única instancia que gestiona la colección de AutomovilGasolina en memoria.
 * SRP: administra almacenamiento CRUD + notificaciones Observer.
 */
public class AutomovilGasolinaService implements Observable {

    private static AutomovilGasolinaService instancia;
    private final List<AutomovilGasolina> coleccion;
    private final List<Observer> observers;

    private AutomovilGasolinaService() {
        coleccion = new ArrayList<>();
        observers = new ArrayList<>();
    }

    /** Singleton */
    public static AutomovilGasolinaService getInstancia() {
        if (instancia == null) {
            instancia = new AutomovilGasolinaService();
        }
        return instancia;
    }

    // ── Observer ────────────────────────────────────────────────────────────

    @Override
    public void agregarObserver(Observer o)   { observers.add(o); }

    @Override
    public void eliminarObserver(Observer o)  { observers.remove(o); }

    @Override
    public void notificarObservers()          { observers.forEach(Observer::actualizar); }

    // ── CRUD ────────────────────────────────────────────────────────────────

    public void agregar(AutomovilGasolina ag) {
        coleccion.add(ag);
        notificarObservers();
    }

    public AutomovilGasolina buscar(String id) {
        return coleccion.stream()
                .filter(a -> a.getId().equalsIgnoreCase(id))
                .findFirst().orElse(null);
    }

    public boolean actualizar(String id, AutomovilGasolina nuevo) {
        for (int i = 0; i < coleccion.size(); i++) {
            if (coleccion.get(i).getId().equalsIgnoreCase(id)) {
                coleccion.set(i, nuevo);
                notificarObservers();
                return true;
            }
        }
        return false;
    }

    public boolean eliminar(String id) {
        boolean ok = coleccion.removeIf(a -> a.getId().equalsIgnoreCase(id));
        if (ok) notificarObservers();
        return ok;
    }

    public List<AutomovilGasolina> listar() {
        return new ArrayList<>(coleccion);
    }
}
