import javax.swing.*;
import java.awt.*;

public class Ventana extends JFrame {
    // Componentes para creación
    public JTextField txtNombre, txtModelo, txtColor, txtMarca;
    public JTextField txtCapacidad, txtVelocidad, txtAnio, txtPrecio;
    public JRadioButton rbAvion, rbBarco, rbCarro;
    public JButton btnCrear, btnBorrar;

    // Componentes para visualización
    public JList<String> listaVehiculos;
    public DefaultListModel<String> modeloLista;
    public JTextArea descripcion;

    // Labels
    public JLabel lblNombre, lblModelo, lblColor, lblMarca;
    public JLabel lblCapacidad, lblVelocidad, lblAnio, lblPrecio;
    public JLabel lblTipo;

    // Colores personalizados
    private final Color VERDE_MUY_CLARO = new Color(220, 255, 220); // RGB para verde muy claro
    private final Color AZUL_MUY_CLARO = new Color(220, 230, 255);   // RGB para azul muy claro
    private final Color BLANCO = new Color(255, 255, 255);           // Blanco puro
    private final Color GRIS_CLARO = new Color(240, 240, 240);       // Gris claro para botones

    public Ventana() {
        super("Registro de Vehículos");
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        getContentPane().setBackground(VERDE_MUY_CLARO);


        JPanel panelCreacion = new JPanel();
        panelCreacion.setLayout(null);
        panelCreacion.setBounds(20, 20, 450, 350);
        panelCreacion.setBorder(BorderFactory.createTitledBorder("Crear Nuevo Vehículo"));
        panelCreacion.setBackground(VERDE_MUY_CLARO); // Mismo verde que el fondo

        lblTipo = new JLabel("Tipo de Vehículo:");
        lblTipo.setBounds(20, 30, 150, 20);

        rbAvion = new JRadioButton("Avión");
        rbAvion.setBounds(20, 55, 80, 25);
        rbAvion.setBackground(VERDE_MUY_CLARO);

        rbBarco = new JRadioButton("Barco");
        rbBarco.setBounds(110, 55, 80, 25);
        rbBarco.setBackground(VERDE_MUY_CLARO);

        rbCarro = new JRadioButton("Carro");
        rbCarro.setBounds(200, 55, 80, 25);
        rbCarro.setBackground(VERDE_MUY_CLARO);

        ButtonGroup grupoTipo = new ButtonGroup();
        grupoTipo.add(rbAvion);
        grupoTipo.add(rbBarco);
        grupoTipo.add(rbCarro);
        rbCarro.setSelected(true);

        // Campos comunes (fila 1)
        lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(20, 90, 100, 20);
        lblNombre.setOpaque(true);
        lblNombre.setBackground(VERDE_MUY_CLARO);

        txtNombre = new JTextField();
        txtNombre.setBounds(20, 110, 180, 25);
        txtNombre.setBackground(BLANCO);

        lblModelo = new JLabel("Modelo:");
        lblModelo.setBounds(220, 90, 100, 20);
        lblModelo.setOpaque(true);
        lblModelo.setBackground(VERDE_MUY_CLARO);

        txtModelo = new JTextField();
        txtModelo.setBounds(220, 110, 180, 25);
        txtModelo.setBackground(BLANCO);

        lblColor = new JLabel("Color:");
        lblColor.setBounds(20, 145, 100, 20);
        lblColor.setOpaque(true);
        lblColor.setBackground(VERDE_MUY_CLARO);

        txtColor = new JTextField();
        txtColor.setBounds(20, 165, 180, 25);
        txtColor.setBackground(BLANCO);

        lblMarca = new JLabel("Marca:");
        lblMarca.setBounds(220, 145, 100, 20);
        lblMarca.setOpaque(true);
        lblMarca.setBackground(VERDE_MUY_CLARO);

        txtMarca = new JTextField();
        txtMarca.setBounds(220, 165, 180, 25);
        txtMarca.setBackground(BLANCO);

        lblCapacidad = new JLabel("Capacidad:");
        lblCapacidad.setBounds(20, 200, 100, 20);
        lblCapacidad.setOpaque(true);
        lblCapacidad.setBackground(VERDE_MUY_CLARO);

        txtCapacidad = new JTextField();
        txtCapacidad.setBounds(20, 220, 180, 25);
        txtCapacidad.setBackground(BLANCO);

        lblVelocidad = new JLabel("Velocidad Max (km/h):");
        lblVelocidad.setBounds(220, 200, 120, 20);
        lblVelocidad.setOpaque(true);
        lblVelocidad.setBackground(VERDE_MUY_CLARO);

        txtVelocidad = new JTextField();
        txtVelocidad.setBounds(220, 220, 180, 25);
        txtVelocidad.setBackground(BLANCO);


        lblAnio = new JLabel("Año:");
        lblAnio.setBounds(20, 255, 100, 20);
        lblAnio.setOpaque(true);
        lblAnio.setBackground(VERDE_MUY_CLARO);

        txtAnio = new JTextField();
        txtAnio.setBounds(20, 275, 180, 25);
        txtAnio.setBackground(BLANCO);

        lblPrecio = new JLabel("Precio ($):");
        lblPrecio.setBounds(220, 255, 100, 20);
        lblPrecio.setOpaque(true);
        lblPrecio.setBackground(VERDE_MUY_CLARO);

        txtPrecio = new JTextField();
        txtPrecio.setBounds(220, 275, 180, 25);
        txtPrecio.setBackground(BLANCO);

        btnCrear = new JButton("Crear Vehículo");
        btnCrear.setBounds(20, 310, 180, 30);
        btnCrear.setBackground(new Color(100, 200, 100)); // Verde medio
        btnCrear.setForeground(Color.BLACK);
        btnCrear.setFocusPainted(false);

        btnBorrar = new JButton("Borrar Seleccionado");
        btnBorrar.setBounds(220, 310, 180, 30);
        btnBorrar.setBackground(new Color(255, 100, 100)); // Rojo claro
        btnBorrar.setForeground(Color.BLACK);
        btnBorrar.setFocusPainted(false);


        panelCreacion.add(lblTipo);
        panelCreacion.add(rbAvion);
        panelCreacion.add(rbBarco);
        panelCreacion.add(rbCarro);
        panelCreacion.add(lblNombre); panelCreacion.add(txtNombre);
        panelCreacion.add(lblModelo); panelCreacion.add(txtModelo);
        panelCreacion.add(lblColor); panelCreacion.add(txtColor);
        panelCreacion.add(lblMarca); panelCreacion.add(txtMarca);
        panelCreacion.add(lblCapacidad); panelCreacion.add(txtCapacidad);
        panelCreacion.add(lblVelocidad); panelCreacion.add(txtVelocidad);
        panelCreacion.add(lblAnio); panelCreacion.add(txtAnio);
        panelCreacion.add(lblPrecio); panelCreacion.add(txtPrecio);
        panelCreacion.add(btnCrear);
        panelCreacion.add(btnBorrar);

        JPanel panelVisualizacion = new JPanel();
        panelVisualizacion.setLayout(null);
        panelVisualizacion.setBounds(480, 20, 450, 350);
        panelVisualizacion.setBorder(BorderFactory.createTitledBorder("Vehículos Registrados"));
        panelVisualizacion.setBackground(AZUL_MUY_CLARO);


        modeloLista = new DefaultListModel<>();
        listaVehiculos = new JList<>(modeloLista);
        listaVehiculos.setBackground(AZUL_MUY_CLARO);
        JScrollPane scrollLista = new JScrollPane(listaVehiculos);
        scrollLista.setBounds(20, 30, 410, 150);
        scrollLista.getViewport().setBackground(AZUL_MUY_CLARO);

        descripcion = new JTextArea();
        descripcion.setEditable(false);
        descripcion.setLineWrap(true);
        descripcion.setWrapStyleWord(true);
        descripcion.setBackground(AZUL_MUY_CLARO);
        JScrollPane scrollDesc = new JScrollPane(descripcion);
        scrollDesc.setBounds(20, 200, 410, 130);
        scrollDesc.setBorder(BorderFactory.createTitledBorder("Descripción del Vehículo"));
        scrollDesc.getViewport().setBackground(AZUL_MUY_CLARO);

        panelVisualizacion.add(scrollLista);
        panelVisualizacion.add(scrollDesc);

        add(panelCreacion);
        add(panelVisualizacion);

        setSize(950, 420);
        setLocationRelativeTo(null);
        setVisible(true);
        setResizable(false);
    }
}