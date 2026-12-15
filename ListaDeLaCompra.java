package Compra;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Representa una lista de la compra asociada a una tienda.
 * La lista se guarda en un fichero de texto con el mismo nombre.
 */
public class ListaDeLaCompra {

    private String nombreLista;
    private List<ArticuloAComprar> articulos;

    // Constructor por defecto.
    public ListaDeLaCompra() {
        nombreLista = "";
        articulos = new ArrayList<ArticuloAComprar>();
    }

    // Constructor que recibe el nombre de la lista.
    public ListaDeLaCompra(String nombreLista) {
        this.nombreLista = nombreLista;
        articulos = new ArrayList<ArticuloAComprar>();
    }

    public String getNombreLista() {
        return nombreLista;
    }

    public void setNombreLista(String nombreLista) {
        this.nombreLista = nombreLista;
    }

    public void agregarProductoAComprar(ArticuloAComprar articulo) {
        articulos.add(articulo);
    }

    public void eliminarArticulo(String descripcionArticulo) {
        for (int i = 0; i < articulos.size(); i++) {
            if (articulos.get(i).getDescripcion().equalsIgnoreCase(descripcionArticulo)) {
                articulos.remove(i);
                return;
            }
        }
    }

    public List<ArticuloAComprar> getArticulos() {
        return articulos;
    }

    // Guarda los articulos en un fichero de texto llamado nombreLista.txt.
    public void guardarEnFichero() throws IOException {
        if (nombreLista == null || nombreLista.trim().length() == 0) {
            throw new IOException("La lista debe tener un nombre para poder guardarse.");
        }

        try (BufferedWriter salida = new BufferedWriter(new FileWriter(nombreLista + ".txt"))) {
            for (int i = 0; i < articulos.size(); i++) {
                ArticuloAComprar articulo = articulos.get(i);
                salida.write(articulo.getDescripcion() + ";"
                        + articulo.getCantidad() + ";"
                        + articulo.getUnidad());
                salida.newLine();
            }
        }
    }

    // Recupera los articulos guardados en el fichero nombreLista.txt.
    public void cargarDesdeFichero() throws IOException {
        if (nombreLista == null || nombreLista.trim().length() == 0) {
            throw new IOException("La lista debe tener un nombre para poder cargarse.");
        }

        articulos.clear();

        try (BufferedReader entrada = new BufferedReader(new FileReader(nombreLista + ".txt"))) {
            String linea;

            while ((linea = entrada.readLine()) != null) {
                String[] datos = linea.split(";");

                if (datos.length == 3) {
                    String descripcion = datos[0];
                    int cantidad = Integer.parseInt(datos[1]);
                    String unidad = datos[2];

                    ArticuloAComprar articulo = new ArticuloAComprar(descripcion, cantidad, unidad);
                    articulos.add(articulo);
                }
            }
        }
    }
}
