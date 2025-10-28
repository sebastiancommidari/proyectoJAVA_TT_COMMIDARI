package proyectoFinal;

public class Figura extends Producto {
    private String tipoFigura; // "Funko" o "Accion"
    private String estado; // "Nuevo" o "Usado"

    public Figura(int id, String nombre, double precio, int stock, Categoria categoria, String tipoFigura, String estado) {
        super(id, nombre, precio, stock, categoria);
        this.tipoFigura = tipoFigura;
        this.estado = estado;
    }

    @Override
    public double calcularDescuento() {
        // Ejemplo simple: figuras usadas tienen 10% de descuento
        if (estado.equalsIgnoreCase("Usado")) {
            return getPrecio() * 0.10;
        }
        return 0;
    }

    @Override
    public String toString() {
        return super.toString() + " | Figura (" + tipoFigura + ") - Estado: " + estado;
    }
}

