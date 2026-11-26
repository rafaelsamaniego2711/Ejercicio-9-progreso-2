import java.util.ArrayList;

public class ClienteEmpresa {
    private String nombre;
    private ArrayList<Proveedor> proveedores = new ArrayList<>();

    public ClienteEmpresa(String nombre) { this.nombre = nombre; }
    public void asociar(Proveedor p) { proveedores.add(p); }

    public boolean tieneCloud() {
        for (Proveedor p : proveedores) if (p instanceof ProveedorCloud) return true;
        return false;
    }
}
