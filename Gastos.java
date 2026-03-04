public class Gasto extends Transaccion {
    public Gasto(double monto, String descripcion) {
        super(monto, descripcion);
    }
    @Override
    public void mostrarDetalle() {
        System.out.println("[GASTO] " + descripcion + ": -" + monto);
    }
}