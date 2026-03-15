package singleton;

public class EmpresaConfig {
    private static EmpresaConfig instancia;

    private String nombreEmpresa;
    private String nit;
    private String direccion;
    private String telefono;
    private String version;

    private EmpresaConfig() {
        this.nombreEmpresa = "AutoGestión S.A.S";
        this.nit = "900.123.456-7";
        this.direccion = "Calle 46 # 35-22, Ibagué, Tolima";
        this.telefono = "+57 (8) 2611010";
        this.version = "1.0.0";
    }

    public static EmpresaConfig getInstancia() {
        if (instancia == null) {
            instancia = new EmpresaConfig();
        }
        return instancia;
    }

    public String getNombreEmpresa() { return nombreEmpresa; }
    public void setNombreEmpresa(String n) { this.nombreEmpresa = n; }

    public String getNit() { return nit; }
    public void setNit(String nit) { this.nit = nit; }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getVersion() { return version; }
    public void setVersion(String version) { this.version = version; }
}
