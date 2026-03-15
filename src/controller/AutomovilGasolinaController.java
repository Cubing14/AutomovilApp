package controller;

import model.AutomovilGasolina;
import observer.Observer;
import service.AutomovilGasolinaService;
import java.util.List;

/**
 * SRP : solo actúa como intermediario entre la Vista y el Service.
 * DIP : depende del Service (Singleton), no gestiona datos directamente.
 */
public class AutomovilGasolinaController {

    private final AutomovilGasolinaService servicio;

    public AutomovilGasolinaController() {
        this.servicio = AutomovilGasolinaService.getInstancia();
    }

    public void agregarObserver(Observer o)                   { servicio.agregarObserver(o); }
    public void eliminarObserver(Observer o)                  { servicio.eliminarObserver(o); }

    public void agregar(AutomovilGasolina ag)                 { servicio.agregar(ag); }
    public AutomovilGasolina buscar(String id)                { return servicio.buscar(id); }
    public boolean actualizar(String id, AutomovilGasolina n) { return servicio.actualizar(id, n); }
    public boolean eliminar(String id)                        { return servicio.eliminar(id); }
    public List<AutomovilGasolina> listar()                   { return servicio.listar(); }
}
