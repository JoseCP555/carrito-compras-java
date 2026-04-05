public class Producto {

    private String nombre;
    private double precio;
    private int stock;

    // Constructor
    public Producto(String nombre, double precio, int stock) {
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }

    // Getters
    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public int getStock() {
        return stock;
    }

    // Metodo vender
    public boolean vender(int cantidad) {

        if (cantidad <= 0) {
            System.out.println("Error: cantidad invalida");
            return false;
        }

        if (cantidad > stock) {
            System.out.println("Error: stock insuficiente");
            return false;
        }

        stock -= cantidad;
        return true;
    }

    public String mostrar() {
        return nombre + " | Precio: $" + precio + " | Stock: " + stock;
    }
}