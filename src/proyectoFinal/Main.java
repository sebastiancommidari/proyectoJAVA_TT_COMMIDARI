package proyectoFinal;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {
        // Listas principales del sistema
        ArrayList<Categoria> categorias = new ArrayList<>();
        ArrayList<Producto> productos = new ArrayList<>();

        // Iniciar consola principal
        CrudConsola crudConsola = new CrudConsola(productos, categorias);
        crudConsola.menuPrincipal();
    }
}

