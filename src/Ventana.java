import javax.swing.*;

// JFrame → ventana gráfica principal
public class Ventana extends JFrame {

    private Sistema sistema;

    // JTextField → cajas donde el usuario escribe
    private JTextField txtNombre;
    private JTextField txtPrecio;
    private JTextField txtCantidad;
    private JTextField txtOpcion; // aquí se escribe qué producto elegir

    // JTextArea → donde se muestran mensajes y factura
    private JTextArea area;

    public Ventana() {

        sistema = new Sistema();

        setTitle("Sistema de Ventas");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(null); // permite ubicar manualmente
        add(panel);

        // 🔹 CAMPOS

        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(20, 20, 80, 25);
        panel.add(lblNombre);

        txtNombre = new JTextField();
        txtNombre.setBounds(100, 20, 120, 25);
        panel.add(txtNombre);

        JLabel lblPrecio = new JLabel("Precio:");
        lblPrecio.setBounds(20, 60, 80, 25);
        panel.add(lblPrecio);

        txtPrecio = new JTextField();
        txtPrecio.setBounds(100, 60, 120, 25);
        panel.add(txtPrecio);

        JLabel lblCantidad = new JLabel("Cantidad:");
        lblCantidad.setBounds(20, 100, 80, 25);
        panel.add(lblCantidad);

        txtCantidad = new JTextField();
        txtCantidad.setBounds(100, 100, 120, 25);
        panel.add(txtCantidad);

        JLabel lblOpcion = new JLabel("Opción:");
        lblOpcion.setBounds(20, 130, 80, 25);
        panel.add(lblOpcion);

        txtOpcion = new JTextField();
        txtOpcion.setBounds(100, 130, 120, 25);
        panel.add(txtOpcion);

        // 🔹 BOTONES

        JButton btnAgregar = new JButton("Agregar Producto");
        btnAgregar.setBounds(250, 20, 180, 25);
        panel.add(btnAgregar);

        JButton btnVender = new JButton("Vender");
        btnVender.setBounds(250, 60, 180, 25);
        panel.add(btnVender);

        JButton btnFactura = new JButton("Ver Factura");
        btnFactura.setBounds(250, 100, 180, 25);
        panel.add(btnFactura);

        //  AREA DE TEXTO

        area = new JTextArea();
        area.setBounds(20, 170, 440, 160);
        panel.add(area);

        //  EVENTOS

        // AGREGAR PRODUCTO
        btnAgregar.addActionListener(e -> { // Evento: se ejecuta cuando el usuario hace clic en el botón
            try {

                // Obtiene el texto que el usuario escribió en el campo "Nombre"
                String nombre = txtNombre.getText();
                double precio = Double.parseDouble(txtPrecio.getText());
                // Llama al método del sistema para crear el producto con esos datos
                String msg = sistema.crearProductoDesdeGUI(nombre, precio);

                // Muestra el mensaje devuelto
                area.setText(msg);

                // Limpia los campos después de agregar el producto
                txtNombre.setText("");
                txtPrecio.setText("");

            } catch (Exception ex){
                // Si ocurre un error
                // se muestra un mensaje de error en el área de texto
                area.setText("Error en datos");
            }
        });

        // VENDER PRODUCTO
        btnVender.addActionListener(e -> {
            try {
                // muestra lista de productos
                area.setText(sistema.mostrarProductos());

                // index → posición en el arreglo (empieza desde 0)
                // usuario escribe 1 → index será 0
                int index = Integer.parseInt(txtOpcion.getText()) - 1;

                int cantidad = Integer.parseInt(txtCantidad.getText());

                String msg = sistema.venderDesdeGUI(index, cantidad);

                area.setText(msg);

            } catch (Exception ex){
                area.setText("Error al vender");
            }
        });

        // MOSTRAR FACTURA
        btnFactura.addActionListener(e -> {
            String factura = sistema.obtenerFacturaTexto();
            area.setText(factura);
        });
    }
}