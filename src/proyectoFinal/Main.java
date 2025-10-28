package proyectoFinal;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {
        // Listas principales del sistema
        ArrayList<Categoria> categorias = new ArrayList<>();
        ArrayList<Producto> productos = new ArrayList<>();

        // Categorías iniciales
        categorias.add(new Categoria(1, "Marvel", "Figuras y cómics del universo Marvel"));
        categorias.add(new Categoria(2, "DC Comics", "Productos del universo DC"));
        categorias.add(new Categoria(3, "Anime", "Coleccionables basados en series japonesas"));

        // Iniciar consola principal
        CrudConsola crudConsola = new CrudConsola(productos, categorias);
        crudConsola.menuPrincipal();
    }
}


