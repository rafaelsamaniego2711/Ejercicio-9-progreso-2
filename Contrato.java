public class Contrato {
    private double precio;
    private int duracionMeses;

    public Contrato(double precio, int duracionMeses) {
        this.precio = precio;
        this.duracionMeses = duracionMeses;
    }

    public String info() { return "$" + precio + " / " + duracionMeses + " meses"; }
}
