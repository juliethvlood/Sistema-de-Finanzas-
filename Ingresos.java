public class Ingreso extends Transaccion {
    public Ingreso(double monto, String descripcion) {
        super(monto, descripcion);
    }
    @Override
    public void mostrarDetalle() {
        System.out.println("[INGRESO] " + descripcion + ": +" + monto);
    }
}