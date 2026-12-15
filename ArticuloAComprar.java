package Compra;

/**
 * Representa un articulo que se puede incluir en una lista de la compra.
 */
public class ArticuloAComprar {

    private String descripcion;
    private int cantidad;
    private String unidad;

    public ArticuloAComprar(String descripcion, int cantidad, String unidad) {
        this.descripcion = descripcion;
        this.cantidad = cantidad;
        this.unidad = unidad;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public String getUnidad() {
        return unidad;
    }

    public void setUnidad(String unidad) {
        this.unidad = unidad;
    }

    @Override
    public String toString() {
        return descripcion + " - Cantidad: " + cantidad + " " + unidad;
    }
}
