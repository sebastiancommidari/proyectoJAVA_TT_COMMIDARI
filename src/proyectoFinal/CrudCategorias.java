package proyectoFinal;

import java.util.ArrayList;
import java.util.Scanner;

public class CrudCategorias {
    private ArrayList<Categoria> categorias;
    private Scanner scanner = new Scanner(System.in);
    private static int idCategoria = 1;

    public CrudCategorias(ArrayList<Categoria> categorias) {
        this.categorias = categorias;
    }

    public void menuCategorias() {
        int opcion;
        do {
            System.out.println("\n==== CRUD CATEGORÍAS ====");
            System.out.println("1. Alta de categoría");
            System.out.println("2. Baja de categoría");
            System.out.println("3. Listar categorías");
            System.out.println("4. Volver");
            System.out.print("Ingrese una opción: ");
            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1 -> altaCategoria();
                case 2 -> bajaCategoria();
                case 3 -> listarCategorias();
                case 4 -> System.out.println("Volviendo al menú principal...");
                default -> System.out.println("Opción inválida.");
            }
        } while (opcion != 4);
    }

    private void altaCategoria() {
        System.out.print("Ingrese nombre de la categoría: ");
        String nombre = scanner.nextLine();
        System.out.print("Ingrese descripción: ");
        String descripcion = scanner.nextLine();

        categorias.add(new Categoria(idCategoria++, nombre, descripcion));
        System.out.println("Categoría agregada correctamente.");
    }

    private void bajaCategoria() {
        listarCategorias();
        System.out.print("Ingrese ID de la categoría a eliminar: ");
        int id = scanner.nextInt();

        Categoria categoria = buscarCategoria(id);
        if (categoria != null) {
            categorias.remove(categoria);
            System.out.println("Categoría eliminada.");
        } else {
            System.out.println("No se encontró una categoría con ese ID.");
        }
    }

    private void listarCategorias() {
        if (categorias.isEmpty()) {
            System.out.println("No hay categorías cargadas.");
            return;
        }
        System.out.println("\n=== LISTADO DE CATEGORÍAS ===");
        for (Categoria c : categorias) {
            System.out.println(c);
        }
    }

    private Categoria buscarCategoria(int id) {
        for (Categoria c : categorias) {
            if (c.getId() == id) return c;
        }
        return null;
    }
}

