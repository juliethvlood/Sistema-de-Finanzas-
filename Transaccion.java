public class Transaccion {
    private double monto;
    private String descripcion;

    public Transaccion(double monto, String descripcion){
        this.monto = monto;
        this.descripcion = descripcion;
    }
    public abstract void mostrarDetalle();
}