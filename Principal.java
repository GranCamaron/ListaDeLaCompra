import java.io.IOException;

/**
 * Clase principal para probar las listas de la compra y su persistencia.
 */
public class Principal {

    public static void main(String[] args) {

        try {
            // Creamos la primera lista con el constructor por defecto y el setter.
            ListaDeLaCompra listaMercadona = new ListaDeLaCompra();
            listaMercadona.setNombreLista("Mercadona");

            listaMercadona.agregarProductoAComprar(
                    new ArticuloAComprar("Paquete de arroz de 1 Kg", 3, "Kg"));
            listaMercadona.agregarProductoAComprar(
                    new ArticuloAComprar("Botella de leche de 1 L", 2, "L"));
            listaMercadona.agregarProductoAComprar(
                    new ArticuloAComprar("Manzanas rojas", 6, "U"));

            // Creamos la segunda lista con el constructor que recibe el nombre.
            ListaDeLaCompra listaCarrefour = new ListaDeLaCompra("Carrefour");

            listaCarrefour.agregarProductoAComprar(
                    new ArticuloAComprar("Barra de pan", 2, "U"));
            listaCarrefour.agregarProductoAComprar(
                    new ArticuloAComprar("Huevos tipo L", 12, "U"));

            // Mostramos las dos listas antes de eliminar ningun articulo.
            System.out.println("========== LISTAS ANTES DE ELIMINAR ==========");
            mostrarLista(listaMercadona);
            mostrarLista(listaCarrefour);

            // Guardamos las dos listas en sus ficheros de texto.
            listaMercadona.guardarEnFichero();
            listaCarrefour.guardarEnFichero();
            System.out.println("\nLas listas se han guardado en sus ficheros .txt.");

            // Creamos otro objeto y recuperamos la lista desde el fichero.
            ListaDeLaCompra listaRecuperada = new ListaDeLaCompra("Mercadona");
            listaRecuperada.cargarDesdeFichero();

            System.out.println("\n========== LISTA RECUPERADA DEL FICHERO ==========");
            mostrarLista(listaRecuperada);

            // Eliminamos un articulo por su descripcion.
            listaRecuperada.eliminarArticulo("Paquete de arroz de 1 Kg");

            System.out.println("\n========== LISTA DESPUES DE ELIMINAR EL ARROZ ==========");
            mostrarLista(listaRecuperada);

            // Guardamos tambien los cambios realizados.
            listaRecuperada.guardarEnFichero();
            System.out.println("\nLos cambios se han guardado correctamente.");

        } catch (IOException e) {
            System.out.println("No se ha podido trabajar con los ficheros: " + e.getMessage());
        }
    }

    public static void mostrarLista(ListaDeLaCompra lista) {
        System.out.println("\nLista: " + lista.getNombreLista());

        if (lista.getArticulos().size() == 0) {
            System.out.println("La lista no contiene articulos.");
        } else {
            for (int i = 0; i < lista.getArticulos().size(); i++) {
                System.out.println("- " + lista.getArticulos().get(i));
            }
        }
    }
}
