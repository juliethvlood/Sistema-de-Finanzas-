import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Transaccion> historial = new ArrayList<>();
        Usuario papa = new Usuario("Carlos", "Padre");
        
        historial.add(new Ingreso(2500, "Salario mensual"));
        historial.add(new Gasto(150, "Mercado semanal"));
        
        System.out.println("Historial de " + papa.getNombre() + ":");
        for (Transaccion t : historial) {
            t.mostrarDetalle();
        }
    }
}
