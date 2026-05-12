import java.util.HashMap;
import java.util.TreeMap;

public class Banco {

    private String nombre;
    private HashMap<String, Cuenta> cuentas;
    private TreeMap<String, Cuenta> cuentasOrdenadas;

    // Constructor
    public Banco(String nombre) {
        this.nombre = nombre;
        this.cuentas = new HashMap<>();
        this.cuentasOrdenadas = new TreeMap<>();
    }

    // Agregar cuenta
    public void agregarCuenta(Cuenta c) {
        cuentas.put(c.getNumeroCuenta(), c);
        cuentasOrdenadas.put(c.getTitular(), c);
        System.out.println("✔ Cuenta de \"" + c.getTitular() + "\" registrada.");
    }

    // Buscar cuenta por número
    public Cuenta buscarCuenta(String numeroCuenta) {
        Cuenta c = cuentas.get(numeroCuenta);
        if (c == null) {
            System.out.println("✘ Cuenta " + numeroCuenta + " no encontrada.");
        }
        return c;
    }

    // Mostrar todas las cuentas en orden de registro
    public void mostrarCuentas() {
        System.out.println("\n=============================");
        System.out.println("  CUENTAS DE: " + nombre);
        System.out.println("=============================");
        for (Cuenta c : cuentas.values()) {
            c.mostrarInfo();
        }
    }

    // Mostrar cuentas ordenadas alfabéticamente por titular
    public void mostrarCuentasOrdenadas() {
        System.out.println("\n=============================");
        System.out.println("  CUENTAS ORDENADAS: " + nombre);
        System.out.println("=============================");
        for (Cuenta c : cuentasOrdenadas.values()) {
            c.mostrarInfo();
        }
    }

    // Mostrar estadísticas
    public void mostrarEstadisticas() {
        double totalSaldos = 0;
        for (Cuenta c : cuentas.values()) {
            totalSaldos += c.getSaldo();
        }
        System.out.println("\n📊 ESTADÍSTICAS DE: " + nombre);
        System.out.println("────────────────────────────");
        System.out.println("Total cuentas:   " + cuentas.size());
        System.out.println("Total saldos:    " + totalSaldos + " €");
        System.out.println("Media de saldo:  " + (totalSaldos / cuentas.size()) + " €");
    }
}