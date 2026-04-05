public class Main {

    public static void main(String[] args) {

        // Crear productos
        Producto p1 = new Producto("Mouse", 50000, 10);
        Producto p2 = new Producto("Teclado", 80000, 5);
        Producto p3 = new Producto("Monitor", 700000, 3);

        // Crear carrito
        Carrito carrito = new Carrito();

        // Agregar productos
        carrito.agregarProducto(p1);
        carrito.agregarProducto(p2);
        carrito.agregarProducto(p3);

        // Mostrar productos
        carrito.listarProductos();

        // Mostrar total
        System.out.println("\nTOTAL A PAGAR: $" + carrito.calcularTotal());
    }
}