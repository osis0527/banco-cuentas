public class Movimiento {

    // Atributos
    private String tipo;
    private double monto;
    private String descripcion;

    // Constructor
    public Movimiento(String tipo, double monto, String descripcion) {
        this.tipo = tipo;
        this.monto = monto;
        this.descripcion = descripcion;
    }

    // Método para mostrar info
    public void mostrarInfo() {
        System.out.println("────────────────────────────");
        System.out.println("Tipo:        " + tipo);
        System.out.println("Monto:       " + monto + " €");
        System.out.println("Descripción: " + descripcion);
    }

    // Getters
    public String getTipo() { return tipo; }
    public double getMonto() { return monto; }
    public String getDescripcion() { return descripcion; }
}