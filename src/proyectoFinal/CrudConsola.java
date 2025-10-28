package proyectoFinal;

import java.util.ArrayList;
import java.util.Scanner;

public class CrudConsola {
    private CrudProductos crudProductos;
    private CrudCategorias crudCategorias;
    private Scanner scanner = new Scanner(System.in);

    public CrudConsola(ArrayList<Producto> productos, ArrayList<Categoria> categorias) {
        this.crudProductos = new CrudProductos(productos, categorias);
        this.crudCategorias = new CrudCategorias(categorias);
    }

    public void menuPrincipal() {
        int opcion;
        do {
            System.out.println("\n==== MENÚ PRINCIPAL ====");
            System.out.println("1. CRUD Productos (Figuras / Comics)");
            System.out.println("2. CRUD Categorías");
            System.out.println("3. Salir");
            System.out.print("Ingrese una opción: ");
            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1 -> crudProductos.menuProductos();
                case 2 -> crudCategorias.menuCategorias();
                case 3 -> System.out.println("Saliendo del sistema...");
                default -> System.out.println("Opción inválida, intente nuevamente.");
            }
        } while (opcion != 3);
    }
}

