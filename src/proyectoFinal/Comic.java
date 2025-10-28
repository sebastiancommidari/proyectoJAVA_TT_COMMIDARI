package proyectoFinal;

public class Comic extends Producto {
    private int numeroEdicion;
    private boolean firmado;

    public Comic(int id, String nombre, double precio, int stock, Categoria categoria, int numeroEdicion, boolean firmado) {
        super(id, nombre, precio, stock, categoria);
        this.numeroEdicion = numeroEdicion;
        this.firmado = firmado;
    }

    @Override
    public double calcularDescuento() {
        // Ejemplo: cómics firmados no tienen descuento, los normales sí
        return firmado ? 0 : getPrecio() * 0.05;
    }

    @Override
    public String toString() {
        return super.toString() + " | Comic - Edición: " + numeroEdicion + (firmado ? " (Firmado)" : "");
    }
}

