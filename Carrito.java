import java.util.ArrayList;

public class Carrito {

    private ArrayList<Producto> items;

    // Constructor
    public Carrito() {
        items = new ArrayList<>();
    }

    // Agregar producto
    public void agregarProducto(Producto producto) {
        items.add(producto);
    }

    // Calcular total
    public double calcularTotal() {
        double total = 0;

        for (Producto p : items) {
            total += p.getPrecio();
        }

        return total;
    }

    // Listar productos
    public void listarProductos() {
        System.out.println("\n--- PRODUCTOS EN EL CARRITO ---");

        for (Producto p : items) {
            System.out.println(p.mostrar());
        }
    }
}