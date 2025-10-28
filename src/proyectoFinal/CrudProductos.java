package proyectoFinal;

import java.util.ArrayList;
import java.util.Scanner;

public class CrudProductos {
    private ArrayList<Producto> productos;
    private ArrayList<Categoria> categorias;
    private Scanner scanner = new Scanner(System.in);
    private static int idProducto = 1;

    public CrudProductos(ArrayList<Producto> productos, ArrayList<Categoria> categorias) {
        this.productos = productos;
        this.categorias = categorias;
    }

    public void menuProductos() {
        int opcion;
        do {
            System.out.println("\n==== CRUD PRODUCTOS ====");
            System.out.println("1. Alta de producto");
            System.out.println("2. Baja de producto");
            System.out.println("3. Modificar producto");
            System.out.println("4. Listar productos");
            System.out.println("5. Volver");
            System.out.print("Ingrese una opción: ");
            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1 -> altaProducto();
                case 2 -> bajaProducto();
                case 3 -> modificarProducto();
                case 4 -> listarProductos();
                case 5 -> System.out.println("Volviendo al menú principal...");
                default -> System.out.println("Opción inválida, intente nuevamente.");
            }
        } while (opcion != 5);
    }

    private void altaProducto() {
        if (categorias.isEmpty()) {
            System.out.println("Debe crear al menos una categoría antes de agregar productos.");
            return;
        }

        System.out.println("\n=== ALTA DE PRODUCTO ===");
        System.out.println("Seleccione tipo de producto:");
        System.out.println("1. Figura");
        System.out.println("2. Comic");
        System.out.print("Opción: ");
        int tipo = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Ingrese nombre: ");
        String nombre = scanner.nextLine();
        System.out.print("Ingrese precio: ");
        double precio = scanner.nextDouble();
        System.out.print("Ingrese stock: ");
        int stock = scanner.nextInt();
        scanner.nextLine();

        // Selección de categoría
        System.out.println("\nSeleccione la categoría:");
        for (int i = 0; i < categorias.size(); i++) {
            System.out.println((i + 1) + ". " + categorias.get(i).getNombre());
        }
        System.out.print("Opción: ");
        int catIndex = scanner.nextInt() - 1;
        scanner.nextLine();

        Categoria categoriaSeleccionada = categorias.get(catIndex);
        Producto nuevoProducto = null;

        if (tipo == 1) {
            System.out.print("Ingrese tipo de figura (Funko / Accion): ");
            String tipoFigura = scanner.nextLine();

            System.out.print("Ingrese estado (Nuevo / Usado): ");
            String estado = scanner.nextLine();

            nuevoProducto = new Figura(idProducto++, nombre, precio, stock, categoriaSeleccionada, tipoFigura, estado);

        } else if (tipo == 2) {
            System.out.print("Ingrese número de edición: ");
            int numeroEdicion = scanner.nextInt();
            System.out.print("¿Está firmado? (true/false): ");
            boolean firmado = scanner.nextBoolean();

            nuevoProducto = new Comic(idProducto++, nombre, precio, stock, categoriaSeleccionada, numeroEdicion, firmado);
        }

        if (nuevoProducto != null) {
            productos.add(nuevoProducto);
            System.out.println("Producto agregado exitosamente.");
        }
    }

    private void bajaProducto() {
        listarProductos();
        System.out.print("Ingrese ID del producto a eliminar: ");
        int id = scanner.nextInt();

        Producto producto = buscarProducto(id);
        if (producto != null) {
            productos.remove(producto);
            System.out.println("Producto eliminado correctamente.");
        } else {
            System.out.println("No se encontró un producto con ese ID.");
        }
    }

    private void modificarProducto() {
        listarProductos();
        System.out.print("Ingrese ID del producto a modificar: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        Producto producto = buscarProducto(id);
        if (producto == null) {
            System.out.println("No se encontró un producto con ese ID.");
            return;
        }

        System.out.print("Nuevo nombre: ");
        producto.setNombre(scanner.nextLine());
        System.out.print("Nuevo precio: ");
        producto.setPrecio(scanner.nextDouble());
        System.out.print("Nuevo stock: ");
        producto.setStock(scanner.nextInt());
        scanner.nextLine();

        System.out.println("Producto modificado correctamente.");
    }

    private void listarProductos() {
        if (productos.isEmpty()) {
            System.out.println("No hay productos cargados.");
            return;
        }
        System.out.println("\n=== LISTADO DE PRODUCTOS ===");
        for (Producto p : productos) {
            System.out.println(p);
        }
    }

    private Producto buscarProducto(int id) {
        for (Producto p : productos) {
            if (p.getId() == id) return p;
        }
        return null;
    }
}
