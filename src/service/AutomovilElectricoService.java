package service;

import model.AutomovilElectrico;
import observer.Observable;
import observer.Observer;
import java.util.ArrayList;
import java.util.List;

/**
 * SINGLETON: única instancia que gestiona la colección de AutomovilElectrico en memoria.
 * SRP: administra almacenamiento CRUD + notificaciones Observer.
 * OCP: las nuevas funcionalidades se agregan sin modificar este núcleo.
 */
public class AutomovilElectricoService implements Observable {

    private static AutomovilElectricoService instancia;
    private final List<AutomovilElectrico> coleccion;
    private final List<Observer> observers;

    private AutomovilElectricoService() {
        coleccion  = new ArrayList<>();
        observers  = new ArrayList<>();
    }

    /** Singleton */
    public static AutomovilElectricoService getInstancia() {
        if (instancia == null) {
            instancia = new AutomovilElectricoService();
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

    public void agregar(AutomovilElectrico ae) {
        coleccion.add(ae);
        notificarObservers();
    }

    public AutomovilElectrico buscar(String id) {
        return coleccion.stream()
                .filter(a -> a.getId().equalsIgnoreCase(id))
                .findFirst().orElse(null);
    }

    public boolean actualizar(String id, AutomovilElectrico nuevo) {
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

    public List<AutomovilElectrico> listar() {
        return new ArrayList<>(coleccion);
    }
}
