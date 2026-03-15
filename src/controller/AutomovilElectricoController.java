package controller;

import model.AutomovilElectrico;
import observer.Observer;
import service.AutomovilElectricoService;
import java.util.List;

/**
 * SRP : solo actúa como intermediario entre la Vista y el Service.
 * DIP : depende de la abstracción (servicio), no de detalles de almacenamiento.
 * No contiene colecciones ni lógica de negocio — eso es responsabilidad del Service (Singleton).
 */
public class AutomovilElectricoController {

    private final AutomovilElectricoService servicio;

    public AutomovilElectricoController() {
        this.servicio = AutomovilElectricoService.getInstancia();
    }

    public void agregarObserver(Observer o)                    { servicio.agregarObserver(o); }
    public void eliminarObserver(Observer o)                   { servicio.eliminarObserver(o); }

    public void agregar(AutomovilElectrico ae)                 { servicio.agregar(ae); }
    public AutomovilElectrico buscar(String id)                { return servicio.buscar(id); }
    public boolean actualizar(String id, AutomovilElectrico n) { return servicio.actualizar(id, n); }
    public boolean eliminar(String id)                         { return servicio.eliminar(id); }
    public List<AutomovilElectrico> listar()                   { return servicio.listar(); }
}
