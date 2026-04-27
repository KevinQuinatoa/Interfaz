public class Producto {
    private String nombre;
    private int cantidad;
    private double precio;

    public Producto(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = 0;
    }

    public double calcularPrecioTotal(){
        double total = this.cantidad * this.precio;

        if (this.cantidad >= 6){
            total *= 0.85; // descuento 15%
        }

        return total; // ✅ CORREGIDO
    }

    public String getNombre() {
        return nombre;
    }

    public int getCantidad() {
        return cantidad;
    }

    public double getPrecio() {
        return precio;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    @Override
    public String toString(){
        return "Nombre: " + nombre +
                " | Cantidad: " + cantidad +
                " | Precio: " + precio +
                " | Total: " + calcularPrecioTotal();
    }
}
