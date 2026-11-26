public class Main {
    public static void main(String[] args) {
        Proveedor p1 = new ProveedorCloud("AWS", "EE.UU.");
        Proveedor p2 = new ProveedorPasarelasPago("PayPhone", "Ecuador");
        p1.crearContrato(250.0, 12);

        ClienteEmpresa c = new ClienteEmpresa("TechEC");
        c.asociar(p1);
        c.asociar(p2);

        System.out.println("¿Tiene Cloud?: " + c.tieneCloud());
        for (Contrato ct : p1.getContratos()) System.out.println(p1.getNombre() + ": " + ct.info());
    }
}
