public class Sistema {

    private Producto[] productos; // arreglo para guardar máximo 3 productos
    private int cont; // contador de productos registrados

    public Sistema() {
        productos = new Producto[3];
        cont = 0;
    }

    // 🔹 CREAR PRODUCTO
    public String crearProductoDesdeGUI(String nombre, double precio){
        if (cont >= 3){
            return "Máximo 3 productos";
        }

        productos[cont] = new Producto(nombre, precio); // se guarda en el arreglo
        cont++;

        return "Producto agregado";
    }

    //  MOSTRAR PRODUCTOS (para elegir cuál vender)
    public String mostrarProductos(){
        String texto = "Seleccione producto:\n";

        for (int i = 0; i < cont; i++){
            texto += (i+1) + ". " + productos[i].getNombre() + "\n";
        }

        return texto;
    }

    // 🔹 VENDER PRODUCTO
    public String venderDesdeGUI(int index, int cantidad){
        // index → posición del arreglo (empieza desde 0)
        // ejemplo:
        // producto 1 → index 0
        // producto 2 → index 1

        if (index >= 0 && index < cont){
            productos[index].setCantidad(cantidad); // se asigna la cantidad
            return "Venta realizada a: " + productos[index].getNombre();
        }

        return "Producto inválido";
    }

    // 🔹 GENERAR FACTURA
    public String obtenerFacturaTexto(){
        Factura factura = new Factura(productos);

        double sub = factura.calcularSubTotal();
        double iva = factura.calcularIva();
        double total = factura.calcularTotal();

        String texto = "===== FACTURA =====\n";

        for (Producto p : productos){
            if (p != null){
                texto += p.toString() + "\n";
            }
        }

        texto += "Subtotal: " + sub + "\n";
        texto += "IVA: " + iva + "\n";
        texto += "Total: " + total + "\n";

        return texto;
    }
}