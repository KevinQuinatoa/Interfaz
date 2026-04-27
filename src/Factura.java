public class Factura {
    private Producto[] productos;
    private double subtotal;
    private double iva;
    private double total;

    public Factura(Producto[] productos) {
        this.productos = productos;
    }

    public double calcularSubTotal(){
        subtotal = 0; // 🔥 IMPORTANTE

        for (Producto p : productos){
            if (p != null){
                subtotal += p.calcularPrecioTotal();
            }
        }

        return subtotal;
    }

    public double calcularIva(){
        iva = subtotal * 0.15;
        return iva;
    }

    public double calcularTotal(){
        total = subtotal + iva;
        return total;
    }

    public String generarFacturaTexto(){
        String texto = "===== FACTURA =====\n";

        for (Producto p : productos){
            if (p != null){
                texto += p.toString() + "\n";
            }
        }

        texto += "Subtotal: " + subtotal + "\n";
        texto += "IVA: " + iva + "\n";
        texto += "Total: " + total + "\n";

        return texto;
    }
}
