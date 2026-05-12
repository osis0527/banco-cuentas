import java.util.ArrayList;
import java.util.LinkedList;

public class Cuenta {

    // Atributos
    private String numeroCuenta;
    private String titular;
    private double saldo;
    private ArrayList<Movimiento> historial;
    private LinkedList<String> transaccionesPendientes;

    // Constructor
    public Cuenta(String numeroCuenta, String titular, double saldoInicial) {
        this.numeroCuenta = numeroCuenta;
        this.titular = titular;
        this.saldo = saldoInicial;
        this.historial = new ArrayList<>();
        this.transaccionesPendientes = new LinkedList<>();
    }

    // Ingresar dinero
    public void ingresar(double monto, String descripcion) {
        if (monto > 0) {
            saldo += monto;
            Movimiento m = new Movimiento("Ingreso", monto, descripcion);
            historial.add(m);
            System.out.println("✔ Ingreso de " + monto + " € realizado. Saldo actual: " + saldo + " €");
        } else {
            System.out.println("✘ El monto debe ser mayor que 0.");
        }
    }

    // Retirar dinero
    public void retirar(double monto, String descripcion) {
        if (monto > 0 && monto <= saldo) {
            saldo -= monto;
            Movimiento m = new Movimiento("Gasto", monto, descripcion);
            historial.add(m);
            System.out.println("✔ Retiro de " + monto + " € realizado. Saldo actual: " + saldo + " €");
        } else if (monto > saldo) {
            System.out.println("✘ Saldo insuficiente.");
        } else {
            System.out.println("✘ El monto debe ser mayor que 0.");
        }
    }

    // Agregar transacción pendiente
    public void agregarTransaccionPendiente(String transaccion) {
        transaccionesPendientes.add(transaccion);
        System.out.println("✔ Transacción pendiente agregada: " + transaccion);
    }

    // Procesar siguiente transacción pendiente
    public void procesarTransaccionPendiente() {
        if (!transaccionesPendientes.isEmpty()) {
            String transaccion = transaccionesPendientes.poll();
            System.out.println("✔ Transacción procesada: " + transaccion);
        } else {
            System.out.println("✘ No hay transacciones pendientes.");
        }
    }

    // Mostrar historial de movimientos
    public void mostrarHistorial() {
        System.out.println("\n📋 HISTORIAL DE: " + titular);
        System.out.println("Cuenta: " + numeroCuenta);
        if (historial.isEmpty()) {
            System.out.println("Sin movimientos.");
        } else {
            for (Movimiento m : historial) {
                m.mostrarInfo();
            }
        }
        System.out.println("Saldo actual: " + saldo + " €");
    }

    // Mostrar transacciones pendientes
    public void mostrarTransaccionesPendientes() {
        System.out.println("\n⏳ TRANSACCIONES PENDIENTES DE: " + titular);
        if (transaccionesPendientes.isEmpty()) {
            System.out.println("Sin transacciones pendientes.");
        } else {
            for (String t : transaccionesPendientes) {
                System.out.println("→ " + t);
            }
        }
    }

    // Mostrar info básica
    public void mostrarInfo() {
        System.out.println("────────────────────────────");
        System.out.println("Cuenta:   " + numeroCuenta);
        System.out.println("Titular:  " + titular);
        System.out.println("Saldo:    " + saldo + " €");
    }

    // Getters
    public String getNumeroCuenta() { return numeroCuenta; }
    public String getTitular() { return titular; }
    public double getSaldo() { return saldo; }
}