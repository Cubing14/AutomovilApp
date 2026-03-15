package controller;

import model.Bateria;
import service.BateriaService;
import java.util.List;

/**
 * SRP : solo intermediario entre la Vista y BateriaService (Singleton).
 * DIP : depende del Service, no gestiona la colección directamente.
 */
public class BateriaController {

    private final BateriaService servicio;

    public BateriaController() {
        this.servicio = BateriaService.getInstancia();
    }

    public void agregar(Bateria b)                  { servicio.agregar(b); }
    public Bateria buscar(String id)                { return servicio.buscar(id); }
    public boolean actualizar(String id, Bateria n) { return servicio.actualizar(id, n); }
    public boolean eliminar(String id)              { return servicio.eliminar(id); }
    public List<Bateria> listar()                   { return servicio.listar(); }
}
