import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Banco banco = new Banco("Banco Central");
        boolean continuar = true;

        while (continuar) {
            System.out.println("\n¿Qué desea hacer?");
            System.out.println("1. Crear cuenta");
            System.out.println("2. Ingresar dinero");
            System.out.println("3. Retirar dinero");
            System.out.println("4. Ver historial de cuenta");
            System.out.println("5. Agregar transacción pendiente");
            System.out.println("6. Procesar transacción pendiente");
            System.out.println("7. Ver transacciones pendientes");
            System.out.println("8. Ver cuentas ordenadas alfabéticamente");
            System.out.println("9. Ver estadísticas y salir");
            System.out.print("Opción: ");
            int opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("Número de cuenta: ");
                    String numeroCuenta = scanner.nextLine();
                    System.out.print("Titular: ");
                    String titular = scanner.nextLine();
                    System.out.print("Saldo inicial: ");
                    double saldoInicial = scanner.nextDouble();
                    scanner.nextLine();
                    banco.agregarCuenta(new Cuenta(numeroCuenta, titular, saldoInicial));
                    break;

                case 2:
                    System.out.print("Número de cuenta: ");
                    String cuentaIngreso = scanner.nextLine();
                    Cuenta cIngreso = banco.buscarCuenta(cuentaIngreso);
                    if (cIngreso != null) {
                        System.out.print("Monto a ingresar: ");
                        double montoIngreso = scanner.nextDouble();
                        scanner.nextLine();
                        System.out.print("Descripción: ");
                        String descIngreso = scanner.nextLine();
                        cIngreso.ingresar(montoIngreso, descIngreso);
                    }
                    break;

                case 3:
                    System.out.print("Número de cuenta: ");
                    String cuentaRetiro = scanner.nextLine();
                    Cuenta cRetiro = banco.buscarCuenta(cuentaRetiro);
                    if (cRetiro != null) {
                        System.out.print("Monto a retirar: ");
                        double montoRetiro = scanner.nextDouble();
                        scanner.nextLine();
                        System.out.print("Descripción: ");
                        String descRetiro = scanner.nextLine();
                        cRetiro.retirar(montoRetiro, descRetiro);
                    }
                    break;

                case 4:
                    System.out.print("Número de cuenta: ");
                    String cuentaHistorial = scanner.nextLine();
                    Cuenta cHistorial = banco.buscarCuenta(cuentaHistorial);
                    if (cHistorial != null) {
                        cHistorial.mostrarHistorial();
                    }
                    break;

                case 5:
                    System.out.print("Número de cuenta: ");
                    String cuentaPendiente = scanner.nextLine();
                    Cuenta cPendiente = banco.buscarCuenta(cuentaPendiente);
                    if (cPendiente != null) {
                        System.out.print("Descripción de la transacción pendiente: ");
                        String transaccion = scanner.nextLine();
                        cPendiente.agregarTransaccionPendiente(transaccion);
                    }
                    break;

                case 6:
                    System.out.print("Número de cuenta: ");
                    String cuentaProcesar = scanner.nextLine();
                    Cuenta cProcesar = banco.buscarCuenta(cuentaProcesar);
                    if (cProcesar != null) {
                        cProcesar.procesarTransaccionPendiente();
                    }
                    break;

                case 7:
                    System.out.print("Número de cuenta: ");
                    String cuentaVerPendientes = scanner.nextLine();
                    Cuenta cVerPendientes = banco.buscarCuenta(cuentaVerPendientes);
                    if (cVerPendientes != null) {
                        cVerPendientes.mostrarTransaccionesPendientes();
                    }
                    break;

                case 8:
                    banco.mostrarCuentasOrdenadas();
                    break;

                case 9:
                    banco.mostrarCuentas();
                    banco.mostrarEstadisticas();
                    continuar = false;
                    break;

                default:
                    System.out.println("✘ Opción no válida.");
            }
        }
        scanner.close();
    }
}