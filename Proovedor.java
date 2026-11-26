import java.util.ArrayList;

public abstract class Proveedor {
    protected String nombre, pais;
    protected ArrayList<Contrato> contratos = new ArrayList<>();

    public Proveedor(String nombre, String pais) {
        this.nombre = nombre;
        this.pais = pais;
    }

    public String getNombre() { return nombre; }
    public ArrayList<Contrato> getContratos() { return contratos; }
    public void crearContrato(double precio, int meses) { contratos.add(new Contrato(precio, meses)); }
}
